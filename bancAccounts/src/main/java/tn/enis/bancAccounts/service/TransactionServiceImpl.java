package tn.enis.bancAccounts.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.enis.bancAccounts.dto.TransactionDto;
import tn.enis.bancAccounts.entity.*;
import tn.enis.bancAccounts.repository.AccountRepository;
import tn.enis.bancAccounts.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TransactionServiceImpl {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    // ── Transfer between two accounts ──────────────────────────────────
    public TransactionDto transfer(Integer fromId, Integer toId, double amount, String description) {
        Account from = accountRepository.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Source account not found"));
        Account to = accountRepository.findById(toId)
                .orElseThrow(() -> new RuntimeException("Target account not found"));

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        accountRepository.save(from);
        accountRepository.save(to);

        Transaction t = new Transaction();
        t.setAmount(amount);
        t.setType(TransactionType.TRANSFER);
        t.setDate(LocalDateTime.now());
        t.setDescription(description);
        t.setFromAccount(from);
        t.setToAccount(to);

        return toDto(transactionRepository.save(t));
    }

    // ── Get history for one account ─────────────────────────────────────
    @Transactional(readOnly = true)
    public List<TransactionDto> getHistory(Integer accountId) {
        return transactionRepository
                .findByFromAccountIdOrToAccountIdOrderByDateDesc(accountId, accountId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    // ── Get ALL transactions ────────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<TransactionDto> findAll() {
        return transactionRepository.findAll()
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    private TransactionDto toDto(Transaction t) {
        TransactionDto dto = new TransactionDto();
        dto.setId(t.getId());
        dto.setAmount(t.getAmount());
        dto.setType(t.getType());
        dto.setDate(t.getDate());
        dto.setDescription(t.getDescription());
        if (t.getFromAccount() != null) {
            dto.setFromAccountId(t.getFromAccount().getId());
            dto.setFromAccountNumber(t.getFromAccount().getAccountNumber());
        }
        if (t.getToAccount() != null) {
            dto.setToAccountId(t.getToAccount().getId());
            dto.setToAccountNumber(t.getToAccount().getAccountNumber());
        }
        return dto;
    }
}