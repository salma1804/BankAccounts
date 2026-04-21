package tn.enis.bancAccounts.dto;

import lombok.*;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
public class StatisticsDto {
    private String clientName;
    private int accountCount;
    private double totalBalance;
    private double highestBalance;
    private double lowestBalance;
    private String richestAccountNumber;
}