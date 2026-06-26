package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class EficientTransactionIngestorConsumer {

    public static final int MAX_SIZE = 10_000;

    public void readData(String filename, Consumer<List<Transaction>> consumerBatch) {
        Path path = Path.of(filename);
        try (Stream<String> list = Files.lines(path).skip(1);
             ExecutorService executor = Executors.newFixedThreadPool(10)) { //newVirtualThreadPerTaskExecutor
            Iterator<String> iterator = list.iterator();

            List<String> lineBatch = new ArrayList<>(5_000);

            while (iterator.hasNext()) {
                String line = iterator.next();
                lineBatch.add(line);

                if (lineBatch.size() >= 5_000) {
                    IO.println("Executando o Batch Ingestor...");
                    final List<String> copyLineBatch = List.copyOf(lineBatch);
                    executor.submit(() -> executeBatch(copyLineBatch, consumerBatch));
                    lineBatch.clear();
                }
            }

            if (!lineBatch.isEmpty()) {
                IO.println("Executando o Batch Final");
                final List<String> copyLineBatch = List.copyOf(lineBatch);
                executor.submit(() -> executeBatch(copyLineBatch, consumerBatch));
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao fazer a leitura do arquivo: " + filename, e);
        }
    }

    private void executeBatch(List<String> lineBatch, Consumer<List<Transaction>> consumerBatch) {
        List<Transaction> transactionBatch = lineBatch.stream()
                .map(this::toTransaction)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .toList();
        consumerBatch.accept(transactionBatch);
    }

    private Optional<Transaction> toTransaction(String line) {
        try {
            String[] part = line.split(",");

            if (part[2] == null || part[2].isEmpty()) {
                throw new IllegalAccessException("O valor de (amount) não pode ser nulo ou vazio");
            }
            return Optional.of(new Transaction(
                    Integer.parseInt(part[0]),
                    TransactionType.valueOf(part[1]),
                    new BigDecimal(part[2]),
                    new TransactionCustomer(part[3],
                            new BigDecimal(part[4]),
                            new BigDecimal(part[5])
                    ),
                    new TransactionCustomer(part[6],
                            new BigDecimal(part[7]),
                            new BigDecimal(part[8])
                    ),
                    Objects.equals(part[9], "1"),
                    Objects.equals(part[10], "1")
            ));
        } catch (Exception e) {
            System.err.println("Erro ao fazer o parse: " + line + " | " + e);
            return Optional.empty();
        }
    }

}
