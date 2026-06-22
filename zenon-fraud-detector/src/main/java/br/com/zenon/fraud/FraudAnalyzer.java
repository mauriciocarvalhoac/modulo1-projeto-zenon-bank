package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class FraudAnalyzer {
    private final List<Transaction> transactions50k;

    public FraudAnalyzer(List<Transaction> transactions) {
        Objects.requireNonNull(transactions);
        this.transactions50k = transactions;
    }

    public long countFrauds(List<Transaction> lista50k) {
        return lista50k.stream()
                .filter(Transaction::isFraud)
                .count();
    }

    public List<Transaction> get3HighFrauds() {
        return transactions50k.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(3)
                .toList();
    }

    public List<String> get5CustomersFraudulent() {
        return transactions50k.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(t -> t.customerOrig().name())
                .distinct()
                .limit(5)
                .toList();
    }

    public BigDecimal calculateTotalLoss() {
        return transactions50k.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> calculateFraudsByTransactionType() {
        return transactions50k.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(
                        Transaction::type,
                        TreeMap::new,
                        Collectors.counting())
                );
    }
}
