package tn.enis.bancAccounts.dto;
import lombok.*;
import java.util.List;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
public class ClientDto {
    private Integer id;
    private String fullName;
    private String email;
    private List<AccountDto> accounts;
}
