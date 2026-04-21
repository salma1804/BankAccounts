package tn.enis.bancAccounts.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.enis.bancAccounts.dto.AccountDto;
import tn.enis.bancAccounts.dto.ClientDto;
import tn.enis.bancAccounts.dto.StatisticsDto;
import tn.enis.bancAccounts.entity.Account;
import tn.enis.bancAccounts.entity.Client;
import tn.enis.bancAccounts.repository.ClientRepository;


import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClientServiceImpl {

    private final ClientRepository clientRepository;

    public ClientServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    private ClientDto toDto(Client c) {
        ClientDto dto = new ClientDto();
        dto.setId(c.getId());
        dto.setFullName(c.getFullName());
        dto.setEmail(c.getEmail());
        if (c.getAccounts() != null) {
            List<AccountDto> accountDtos = c.getAccounts().stream().map(a -> {
                AccountDto adto = new AccountDto();
                adto.setId(a.getId());
                adto.setAccountNumber(a.getAccountNumber());
                adto.setBalance(a.getBalance());
                adto.setType(a.getType());
                adto.setClientId(c.getId());
                return adto;
            }).collect(Collectors.toList());
            dto.setAccounts(accountDtos);
        }
        return dto;
    }

    private Client toEntity(ClientDto dto) {
        Client c = new Client();
        if (dto.getId() != null && dto.getId() != 0) {
            c.setId(dto.getId()); // only set id for updates
        }
        c.setFullName(dto.getFullName());
        c.setEmail(dto.getEmail());
        return c;
    }

    @Transactional(readOnly = true)
    public List<ClientDto> findAll() {
        return clientRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClientDto findById(int id) {
        return clientRepository.findById(id).map(this::toDto).orElseThrow();
    }

    public ClientDto save(ClientDto dto) {
        Client client;

        if (dto.getId() != null && dto.getId() != 0) {
            // UPDATE: load existing client from DB, only update name/email
            client = clientRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Client not found"));
            client.setFullName(dto.getFullName());
            client.setEmail(dto.getEmail());
            // ← do NOT touch accounts, keeps existing accounts intact
        } else {
            // INSERT: create new client
            client = new Client();
            client.setFullName(dto.getFullName());
            client.setEmail(dto.getEmail());
        }

        return toDto(clientRepository.save(client));
    }

    public void delete(int id) {
        clientRepository.deleteById(id);
    }
    public List<StatisticsDto> getStatistics() {
        return clientRepository.findAll().stream().map(client -> {
            List<Account> accounts = client.getAccounts();

            double total = accounts.stream()
                    .mapToDouble(Account::getBalance).sum();

            double highest = accounts.stream()
                    .mapToDouble(Account::getBalance).max().orElse(0);

            double lowest = accounts.stream()
                    .mapToDouble(Account::getBalance).min().orElse(0);

            String richestAccount = accounts.stream()
                    .max(Comparator.comparingDouble(Account::getBalance))
                    .map(Account::getAccountNumber).orElse("-");

            return new StatisticsDto(
                    client.getFullName(),
                    accounts.size(),
                    total,
                    highest,
                    lowest,
                    richestAccount
            );
        }).collect(Collectors.toList());
    }

    public double getTotalBankBalance() {
        return clientRepository.findAll().stream()
                .flatMap(c -> c.getAccounts().stream())
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public StatisticsDto getRichestClient() {
        return getStatistics().stream()
                .max(Comparator.comparingDouble(StatisticsDto::getTotalBalance))
                .orElse(null);
    }
}
