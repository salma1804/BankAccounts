package tn.enis.bancAccounts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.enis.bancAccounts.entity.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    // All transactions involving a specific account (sent or received)
    List<Transaction> findByFromAccountIdOrToAccountIdOrderByDateDesc(
            Integer fromId, Integer toId
    );
}