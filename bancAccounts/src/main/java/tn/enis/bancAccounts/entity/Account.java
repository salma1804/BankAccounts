package tn.enis.bancAccounts.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "accounts")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String accountNumber;

    private double balance;

    @Enumerated(EnumType.STRING)
    private AccountType type; // SAVINGS or CURRENT

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
}
