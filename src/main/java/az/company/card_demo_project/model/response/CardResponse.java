package az.company.card_demo_project.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CardResponse {
    private Long id;
    private String holderName;
    private String pan;
    private String cvv;
    private LocalDate expiryDate;
    private BigDecimal balance;
    private String status;
}
