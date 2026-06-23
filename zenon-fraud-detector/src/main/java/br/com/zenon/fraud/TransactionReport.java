package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.stream.Stream;

public class TransactionReport {
    private record ReportTransaction(BigDecimal amount, boolean isFraud) {
    }

    public record Statistcs(long totalTransactions, long totalFrauds, BigDecimal totalAmount) {
        private final static Statistcs ZERO = new Statistcs(0, 0, BigDecimal.ZERO);

        private Statistcs addReportTra(ReportTransaction rt) {
            return new Statistcs(
                    totalTransactions + 1,
                    totalFrauds + ((rt.isFraud) ? 1 : 0),
                    totalAmount.add(rt.amount));
        }

        private Statistcs add(Statistcs s2) {
            return new Statistcs(
                    totalTransactions + s2.totalTransactions,
                    totalFrauds + s2.totalTransactions,
                    totalAmount.add(s2.totalAmount));
        }
    }

    public Statistcs generateReports() {
        Path path = Path.of("data/PS_20174392719_1491204439457_log.csv");
        try (Stream<String> file = Files.lines(path)) {
            return Files.lines(path)
                    .skip(1)
                    .map(this::toReportTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get).reduce(
                            Statistcs.ZERO,
                            Statistcs::addReportTra,
                            Statistcs::add
                    );

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private Optional<ReportTransaction> toReportTransaction(String line) {
        String[] split = line.split(",");
        return Optional.of(new ReportTransaction(new BigDecimal(split[2]), "1".equals(split[9])));
    }
}
