package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class EficientTransactionIngestor {

    public static final int MAX_SIZE = 10_000;

    public List<Transaction> readData(String filename) {
        Path path = Path.of(filename);
        try (Stream<String> list = Files.lines(path);) {
            return list
                    .skip(1)
//                    .limit(MAX_SIZE)
                    .map(this::toTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao fazer a leitura do arquivo: " + filename, e);
        }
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
