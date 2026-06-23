package br.com.zenon;

import br.com.zenon.fraud.TransactionReport;
import br.com.zenon.fraud.TransactionReport.Statistcs;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {
    static void main(String[] args) {
        Locale locale = Locale.of(args.length > 0 && "en".equals(args[0]) ? "en" : "pt");
        NumberFormat integerFormatter = NumberFormat.getIntegerInstance(locale);
        NumberFormat currencyFormatter = DecimalFormat.getCurrencyInstance(locale);
        currencyFormatter.setCurrency(Currency.getInstance("USD"));

        ResourceBundle resource = ResourceBundle.getBundle("report", locale);

        System.out.println("-------------------------tarefa/07-nio-------------------------");
        TransactionReport report = new TransactionReport();
        Statistcs statistcs = report.generateReports();

        IO.println(resource.getString("label.total.transactions") + integerFormatter.format(statistcs.totalTransactions()));
        IO.println(resource.getString("label.total.frauds") + integerFormatter.format(statistcs.totalFrauds()));
        IO.println(resource.getString("label.total.amounts") + currencyFormatter.format(statistcs.totalAmount()));
    }
}
