package tn.enis.bancAccounts.dto;


import lombok.*;
import tn.enis.bancAccounts.entity.AccountType;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
public class AccountDto {
    private Integer id;
    private String accountNumber;
    private double balance;
    private AccountType type;
    private Integer clientId;
}
