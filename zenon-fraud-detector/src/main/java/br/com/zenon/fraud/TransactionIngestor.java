package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TransactionIngestor {

    public List<Transaction> readData(String filename) {
        Path path = Path.of(filename);
        try {
            List<String> list = Files.readAllLines(path);
            return list.stream()
                    .skip(1).limit(1000).map(this::toTransaction).toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Transaction toTransaction(String line) {
        String[] part = line.split(",");
        return new Transaction(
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
                Boolean.valueOf(part[9]),
                Boolean.valueOf(part[10])
        );
    }
}
