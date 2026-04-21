package tn.enis.bancAccounts.entity;



import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type; // TRANSFER, DEPOSIT, WITHDRAWAL

    private LocalDateTime date;

    private String description;

    @ManyToOne
    @JoinColumn(name = "from_account_id")
    private Account fromAccount; // null if DEPOSIT

    @ManyToOne
    @JoinColumn(name = "to_account_id")
    private Account toAccount; // null if WITHDRAWAL
}
