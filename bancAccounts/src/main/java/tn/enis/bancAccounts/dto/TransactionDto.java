package tn.enis.bancAccounts.dto;

import lombok.*;
import tn.enis.bancAccounts.entity.TransactionType;
import java.time.LocalDateTime;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
public class TransactionDto {
    private Integer id;
    private double amount;
    private TransactionType type;
    private LocalDateTime date;
    private String description;
    private Integer fromAccountId;
    private Integer toAccountId;
    private String fromAccountNumber; // for display
    private String toAccountNumber;   // for display
}