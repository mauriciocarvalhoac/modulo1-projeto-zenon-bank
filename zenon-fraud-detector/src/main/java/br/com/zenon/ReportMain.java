package br.com.zenon;

import br.com.zenon.fraud.TransactionReport;
import br.com.zenon.fraud.TransactionReport.Statistcs;

public class ReportMain {
    static void main() {
        System.out.println("-------------------------tarefa/07-nio-------------------------");
        TransactionReport report = new TransactionReport();
        Statistcs statistcs = report.generateReports();

        IO.println("Total de linhas: " + statistcs.totalTransactions());
        IO.println("Total de fraudes: " + statistcs.totalFrauds());
        IO.println("Valor total transacionado: " + statistcs.totalAmount());
    }
}
