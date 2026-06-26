package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.sql.*;
import java.util.List;
import java.util.Optional;

public class TransactionSQLRepository implements TransactionRepository {
    public void saveAllWithBatchReWriteBatchedStatement(List<Transaction> transactions) {
        String sqlInsert = """
                insert into transactions
                (step, `type`, amount, name_orig, old_balance_origin, new_balance_origin, name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud)
                values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/frauds?rewriteBatchedStatements=true", "root", "root")) {
            conn.setAutoCommit(false);
            int count = 0;
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                for (Transaction t : transactions) {
                    ps.setInt(1, t.step());
                    ps.setString(2, t.type().name());
                    ps.setBigDecimal(3, t.amount());

                    ps.setString(4, t.customerOrig().name());
                    ps.setBigDecimal(5, t.customerOrig().oldBalance());
                    ps.setBigDecimal(6, t.customerOrig().newBalance());

                    ps.setString(7, t.customerDest().name());
                    ps.setBigDecimal(8, t.customerDest().oldBalance());
                    ps.setBigDecimal(9, t.customerDest().newBalance());

                    ps.setBoolean(10, t.isFraud());
                    ps.setBoolean(11, t.isFlaggedFraud());

//                    ps.execute();
                    IO.println("Adicionando a transação no Batch");
                    ps.addBatch();
                    count++;
                    if (count % 1_000 == 0) {
                        IO.println("Executando o Batch...");
                        ps.executeBatch();
                        conn.commit();
                    }
                }

                IO.println("Executando o Batch com o restante das Transações...");
                ps.executeBatch();
                conn.commit();
                conn.setAutoCommit(true);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveAllWithBatch(List<Transaction> transactions) {
        String sqlInsert = """
                insert into transactions
                (step, `type`, amount, name_orig, old_balance_origin, new_balance_origin, name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud)
                values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/frauds?rewriteBatchedStatements=true", "root", "root")) {
            conn.setAutoCommit(false);
            int count = 0;
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                for (Transaction t : transactions) {
                    ps.setInt(1, t.step());
                    ps.setString(2, t.type().name());
                    ps.setBigDecimal(3, t.amount());

                    ps.setString(4, t.customerOrig().name());
                    ps.setBigDecimal(5, t.customerOrig().oldBalance());
                    ps.setBigDecimal(6, t.customerOrig().newBalance());

                    ps.setString(7, t.customerDest().name());
                    ps.setBigDecimal(8, t.customerDest().oldBalance());
                    ps.setBigDecimal(9, t.customerDest().newBalance());

                    ps.setBoolean(10, t.isFraud());
                    ps.setBoolean(11, t.isFlaggedFraud());

//                    ps.execute();
//                    IO.println("Adicionando a transação no Batch");
                    ps.addBatch();
                    count++;
                    if (count % 1_000 == 0) {
                        IO.println("Executando o Batch...");
                        ps.executeBatch();
                        conn.commit();
                    }
                }

                IO.println("Executando o Batch com o restante das Transações...");
                ps.executeBatch();
                conn.commit();
                conn.setAutoCommit(true);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void saveAll(List<Transaction> transactions) {
        String sqlInsert = """
                insert into transactions
                (step, `type`, amount, name_orig, old_balance_origin, new_balance_origin, name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud)
                values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/frauds", "root", "root")) {
            for (Transaction t : transactions) {
                try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
                    ps.setInt(1, t.step());
                    ps.setString(2, t.type().name());
                    ps.setBigDecimal(3, t.amount());

                    ps.setString(4, t.customerOrig().name());
                    ps.setBigDecimal(5, t.customerOrig().oldBalance());
                    ps.setBigDecimal(6, t.customerOrig().newBalance());

                    ps.setString(7, t.customerDest().name());
                    ps.setBigDecimal(8, t.customerDest().oldBalance());
                    ps.setBigDecimal(9, t.customerDest().newBalance());

                    ps.setBoolean(10, t.isFraud());
                    ps.setBoolean(11, t.isFlaggedFraud());
                    ps.execute();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void insert(Transaction t) {
        String sqlInsert = """
                insert into transactions
                (step, `type`, amount, name_orig, old_balance_origin, new_balance_origin, name_recipient, old_balance_recipient, new_balance_recipient, is_fraud, is_flagged_fraud)
                values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/frauds", "root", "root");
             PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
            ps.setInt(1, t.step());
            ps.setString(2, t.type().name());
            ps.setBigDecimal(3, t.amount());

            ps.setString(4, t.customerOrig().name());
            ps.setBigDecimal(5, t.customerOrig().oldBalance());
            ps.setBigDecimal(6, t.customerOrig().newBalance());

            ps.setString(7, t.customerDest().name());
            ps.setBigDecimal(8, t.customerDest().oldBalance());
            ps.setBigDecimal(9, t.customerDest().newBalance());

            ps.setBoolean(10, t.isFraud());
            ps.setBoolean(11, t.isFlaggedFraud());
            ps.execute();
            IO.println("Salvando Transação");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Transaction> findByCustomerName(String name) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/frauds", "root", "root");
             PreparedStatement ps = conn.prepareStatement(
                     """
                             select
                                 step, type, amount, 
                                 name_orig, old_balance_origin, new_balance_origin,
                                 name_recipient, old_balance_recipient, new_balance_recipient,
                                 is_fraud, is_flagged_fraud
                             from transactions where name_orig = ? LIMIT 1
                             """
             );
        ) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int step = rs.getInt("step");
                String type = rs.getString("type");
                BigDecimal amount = rs.getBigDecimal("amount");

                String name_orig = rs.getString("name_orig");
                BigDecimal old_balance_origin = rs.getBigDecimal("old_balance_origin");
                BigDecimal new_balance_origin = rs.getBigDecimal("new_balance_origin");

                String name_recipient = rs.getString("name_recipient");
                BigDecimal old_balance_recipient = rs.getBigDecimal("old_balance_recipient");
                BigDecimal new_balance_recipient = rs.getBigDecimal("new_balance_recipient");

                boolean is_fraud = rs.getBoolean("is_fraud");
                boolean is_flagged_fraud = rs.getBoolean("is_flagged_fraud");

                return Optional.of(
                        new Transaction(step, TransactionType.valueOf(type), amount,
                                new TransactionCustomer(name_orig, old_balance_origin, new_balance_origin),
                                new TransactionCustomer(name_recipient, old_balance_recipient, new_balance_recipient),
                                is_fraud, is_flagged_fraud)
                );
            } else {
                IO.println("Não encontrado");
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
