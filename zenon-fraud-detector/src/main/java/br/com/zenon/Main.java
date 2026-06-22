package br.com.zenon;

import br.com.zenon.fraud.TransactionIngestor;

public class Main {
    static void main() {
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        transactionIngestor.readData("data/PS_20174392719_1491204439457_log.csv").stream().limit(10).forEach(IO::println);
    }
}
