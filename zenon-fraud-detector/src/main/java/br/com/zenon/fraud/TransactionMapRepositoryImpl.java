package br.com.zenon.fraud;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TransactionMapRepositoryImpl implements TransactionRepository {
    private final Map<String, Transaction> lista100k;

    public TransactionMapRepositoryImpl(List<Transaction> lista50k) {
        this.lista100k = lista50k.stream()
                .collect(Collectors.toMap(
                        t -> t.customerOrig().name(),
                        t -> t //Function.identity()
                ));
    }

    @Override
    public Optional<Transaction> findByCustomerName(String name) {
        return Optional.of(lista100k.get(name));
    }
}
