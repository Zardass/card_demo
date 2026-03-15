package az.company.card_demo_project.model.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IncreaseCardRequest {
    private String pan;
    private BigDecimal balance;
}
