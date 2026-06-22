package br.com.zenon.fraud;

import java.util.List;
import java.util.Optional;

public class TransactionListRepositoryImpl implements TransactionRepository {
    private final List<Transaction> lista100k;

    public TransactionListRepositoryImpl(List<Transaction> lista100k) {
        this.lista100k = lista100k;
    }

    public Optional<Transaction> findByCustomerName(String name) {
        return lista100k.stream()
                .filter(f -> f.customerOrig().name().equals(name))
                .findFirst();

    }
}
