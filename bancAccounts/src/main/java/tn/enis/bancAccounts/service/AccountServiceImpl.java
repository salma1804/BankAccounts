package tn.enis.bancAccounts.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.enis.bancAccounts.dto.AccountDto;
import tn.enis.bancAccounts.entity.Account;
import tn.enis.bancAccounts.entity.Client;
import tn.enis.bancAccounts.entity.Transaction;
import tn.enis.bancAccounts.repository.AccountRepository;
import tn.enis.bancAccounts.repository.ClientRepository;
import tn.enis.bancAccounts.repository.TransactionRepository;


import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AccountServiceImpl {

    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;
    private final TransactionRepository transactionRepository;
    public AccountServiceImpl(AccountRepository accountRepository,
                              ClientRepository clientRepository,
                              TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
        this.transactionRepository = transactionRepository;
    }

    private AccountDto toDto(Account a) {
        AccountDto dto = new AccountDto();
        dto.setId(a.getId());
        dto.setAccountNumber(a.getAccountNumber());
        dto.setBalance(a.getBalance());
        dto.setType(a.getType());
        dto.setClientId(a.getClient().getId());
        return dto;
    }

    public List<AccountDto> findByClient(int clientId) {
        return accountRepository.findByClientId(clientId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public AccountDto save(AccountDto dto) {
        Account a = new Account();
        // ← do NOT set id, let the DB auto-generate it
        a.setAccountNumber(dto.getAccountNumber());
        a.setBalance(dto.getBalance());
        a.setType(dto.getType());
        Client client = clientRepository.findById(dto.getClientId()).orElseThrow();
        a.setClient(client);
        return toDto(accountRepository.save(a));
    }

    public void delete(Integer id) {
        Account account = accountRepository.findById(id).orElseThrow();

        // Delete all transactions linked to this account first
        List<Transaction> transactions = transactionRepository
                .findByFromAccountIdOrToAccountIdOrderByDateDesc(id, id);
        transactionRepository.deleteAll(transactions);

        // Now safe to delete the account
        accountRepository.delete(account);
    }
}
