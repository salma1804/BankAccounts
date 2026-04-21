package tn.enis.bancAccounts.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import tn.enis.bancAccounts.entity.Account;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    List<Account> findByClientId(int clientId);
}
