package br.com.zenon;

import br.com.zenon.fraud.EficientTransactionIngestor;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionSQLRepository;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InjestionTransactionMain {
    static void main(String[] args) {
        TransactionSQLRepository repository = new TransactionSQLRepository();
        var transactionIngestor = new EficientTransactionIngestor();
        long ini = 0, fim = 0;

        IO.println("Iniciando a inclusao dos dados...");

        try (ExecutorService executors = Executors.newFixedThreadPool(10);) {
            ini = System.currentTimeMillis();
            List<Transaction> listaInclusao = transactionIngestor.readData("data/PS_20174392719_1491204439457_log.csv");

            executors.execute(() ->
                    repository.saveAllWithBatchReWriteBatchedStatement(listaInclusao)
            );
            fim = System.currentTimeMillis();
        }

        IO.println("Tempo total da inclusao com List: " + (fim - ini) + "ms");
//        69ms com Threads com 10 concorrencias
//        1051ms com Files.lines na hora de ler o arquivo
//        3554ms com Batch e rewriteBatchedStatements
//        17206ms fazendo com Batch
//        82108ms Separando os Trys
//        262599ms Com doi trys
    }
}
