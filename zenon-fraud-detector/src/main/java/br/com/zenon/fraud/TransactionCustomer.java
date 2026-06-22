package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

public record TransactionCustomer(
        String name,
        BigDecimal oldBalance,
        BigDecimal newBalance
) {
    public TransactionCustomer {
        Objects.requireNonNull(name);
        Objects.requireNonNull(oldBalance);
        Objects.requireNonNull(newBalance);

        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("O Valor de (name) não pode ser Vazio");
        }
        if (oldBalance.signum() < 0) {
            throw new IllegalArgumentException("O Valor de (oldBalancer) deve ser positivo ou zero");
        }
        if (newBalance.signum() < 0) {
            throw new IllegalArgumentException("O Valor de (newBalancer) deve ser positivo ou zero");
        }
    }
}
