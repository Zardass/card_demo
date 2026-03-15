package az.company.card_demo_project.mapper;

import az.company.card_demo_project.dao.entity.CardEntity;
import az.company.card_demo_project.model.request.CreateCardRequest;
import az.company.card_demo_project.model.response.CardResponse;
import org.springframework.jdbc.core.RowMapper;

import javax.smartcardio.Card;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public class CardMapper {

    public static final RowMapper<CardEntity> Mapper = ((rs, rowNum) ->
            CardEntity.builder()
                    .id(rs.getLong("id"))
                    .holderName(rs.getString("holder_name"))
                    .pan(rs.getString("pan"))
                    .cvv(rs.getString("cvv"))
                    .balance(rs.getBigDecimal("balance"))
                    .status(rs.getString("status"))
                    .expiryDate(rs.getObject("expired_date", LocalDate.class))
                    .build());

    public static CardEntity mapToEntity(CreateCardRequest createCardRequest) {
       return CardEntity.builder()
               .holderName(createCardRequest.getHolderName())
               .expiryDate(createCardRequest.getExpiryDate())
               .balance(createCardRequest.getBalance())
               .status(createCardRequest.getStatus())
               .cvv(createCardRequest.getCvv())
               .pan(createCardRequest.getPan())
               .build();
    }

    public static CardResponse MapToDto(CardEntity cardEntity) {
        return CardResponse.builder()
                .id(cardEntity.getId())
                .holderName(cardEntity.getHolderName())
                .pan(cardEntity.getPan())
                .cvv(cardEntity.getCvv())
                .status(cardEntity.getStatus())
                .expiryDate(cardEntity.getExpiryDate())
                .balance(cardEntity.getBalance())
                .build();
    }
}
