package br.com.zenon;

import br.com.zenon.fraud.EficientTransactionIngestorConsumer;
import br.com.zenon.fraud.TransactionSQLRepository;

public class InjestionTransactionConsumerMain {
    static void main(String[] args) {
        IO.println("Iniciando a inclusao dos dados...");

        var repository = new TransactionSQLRepository();
        var transactionIngestor = new EficientTransactionIngestorConsumer();
        long ini = 0, fim = 0;

        ini = System.currentTimeMillis();
        transactionIngestor.readData("data/PS_20174392719_1491204439457_log.csv", repository::saveAllWithBatch);
        fim = System.currentTimeMillis();

        IO.println("Tempo total da inclusao com List: " + (fim - ini) + "ms");
//        45105ms Todos os 6 milhoes
//        69ms com Threads com 10 concorrencias
//        1051ms com Files.lines na hora de ler o arquivo
//        3554ms com Batch e rewriteBatchedStatements
//        17206ms fazendo com Batch
//        82108ms Separando os Trys
//        262599ms Com doi trys
    }
}
