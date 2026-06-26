package br.com.zenon;

import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;
import br.com.zenon.fraud.TransactionSQLRepository;

import java.util.List;
import java.util.Optional;

public class TransactionMain {
    static void main(String[] args) {
        TransactionSQLRepository repo = new TransactionSQLRepository();
        TransactionIngestor transactionIngestor = new TransactionIngestor();
        Optional<Transaction> t = repo.findByCustomerName("C1000001");

        long ini, fim;

        ini = System.currentTimeMillis();
        List<Transaction> listaInclusao = transactionIngestor.readData("data/PS_20174392719_1491204439457_log.csv");
        IO.println("Iniciando a inclusao dos dados");
        listaInclusao.forEach(repo::insert);
        fim = System.currentTimeMillis();

        IO.println("Tempo total da inclusao com List: " + (fim - ini) + "ms");
        IO.println("Finalizando a inclusao dos dados");
        IO.println(t.get());
    }
}
