package br.com.zenon;

import br.com.zenon.fraud.*;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    static void main() throws InterruptedException {
        System.out.println("------------------------- tarefa/02-records-------------------------");
        Transaction transaction = new Transaction(
                1, TransactionType.PAYMENT, new BigDecimal("9839.64"),
                new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")),
                new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")),
                Boolean.FALSE, Boolean.FALSE
        );

        Transaction transaction1 = new Transaction(
                743, TransactionType.CASH_OUT, new BigDecimal("850002.52"),
                new TransactionCustomer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0")),
                new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")),
                Boolean.TRUE, Boolean.FALSE
        );
        IO.println(transaction);
        IO.println(transaction1);

        System.out.println("-------------------------tarefa/03-ingestao-dados-------------------------");
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        List<Transaction> lista50k = transactionIngestor.readData("data/PS_20174392719_1491204439457_log.csv");
        lista50k.stream().limit(10).forEach(IO::println);

        System.out.println("-------------------------tarefa/04-tratamento-erros-------------------------");
        List<Transaction> transactionBadData = transactionIngestor.readData("data/paysim_with_bad_data.csv");
        IO.println(transactionBadData.size());
//        IO.println(transactionBadData);
        Thread.sleep(1000);
        System.out.println("-------------------------tarefa/05-streams-------------------------");

        FraudAnalyzer analyzer = new FraudAnalyzer(lista50k);
        IO.println("1. Total de Fraudes:: " + analyzer.countFrauds(lista50k));
        IO.println("2. Top 3 Fraudes de Maior Valor: ");
        analyzer.get3HighFrauds().stream().map(Transaction::amount).forEach(System.out::println);
        IO.println("3. Clientes Suspeitos: ");
        analyzer.get5CustomersFraudulent().forEach(System.out::println);
        IO.println("4. Prejuízo Total: " + analyzer.calculateTotalLoss());
        IO.println("5. Fraudes por Tipo:");
        analyzer.calculateFraudsByTransactionType().forEach((a, b) -> System.out.println(a + " " + b));

        System.out.println("-------------------------tarefa/06-benchmark-------------------------");
        TransactionRepository t;
        long ini, fim;
        
        t = new TransactionListRepositoryImpl(lista50k);
        ini = System.nanoTime();
        t.findByCustomerName("C1868032458").ifPresentOrElse(IO::println, () -> IO.println("Customer não encontrado"));
        fim = System.nanoTime();
        IO.println("Tempo total da busca com List: " + (fim - ini) + "ms");

        t = new TransactionMapRepositoryImpl(lista50k);
        ini = System.nanoTime();
        t.findByCustomerName("C1868032458").ifPresentOrElse(IO::println, () -> IO.println("Customer não encontrado"));
        fim = System.nanoTime();
        IO.println("Tempo total da busca com Map: " + (fim - ini) + "ms");

    }

}
