package az.company.card_demo_project.dao.entity;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CardEntity {
    private Long id;
    private String holderName;
    private String pan;
    private String cvv;
    private LocalDate expiryDate;
    private BigDecimal balance;
    private String status; // blocked unblocked status
}
