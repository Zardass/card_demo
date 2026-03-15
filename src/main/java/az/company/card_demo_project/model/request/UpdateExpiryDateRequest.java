package az.company.card_demo_project.model.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateExpiryDateRequest {
    private String pan;
    private LocalDate expiryDate;
}
