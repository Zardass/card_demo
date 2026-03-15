package az.company.card_demo_project.service;

import az.company.card_demo_project.dao.entity.CardEntity;
import az.company.card_demo_project.dao.repository.CardRepository;
import az.company.card_demo_project.mapper.CardMapper;
import az.company.card_demo_project.model.request.CreateCardRequest;
import az.company.card_demo_project.model.request.IncreaseCardRequest;
import az.company.card_demo_project.model.request.UpdateCardStatusRequest;
import az.company.card_demo_project.model.request.UpdateExpiryDateRequest;
import az.company.card_demo_project.model.response.CardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {
    private final CardRepository cardRepository;

    public void createCard(CreateCardRequest createCardRequest) {
        CardEntity cardEntity = CardMapper.mapToEntity(createCardRequest);
        cardRepository.save(cardEntity);
    }

    public void blockCard(UpdateCardStatusRequest updateCardStatusRequest) {
        cardRepository.updateStatus(updateCardStatusRequest.getPan(), "BLOCKED");

    }

    public void unblockCard(UpdateCardStatusRequest updateCardStatusRequest) {
        cardRepository.updateStatus(updateCardStatusRequest.getPan(), "ACTIVE");

    }

    public void increaseBalance(IncreaseCardRequest increaseCardRequest) {
        cardRepository.increaseBalance(increaseCardRequest.getPan(), increaseCardRequest.getBalance());
    }

    public void updateExpiryDate(UpdateExpiryDateRequest updateExpiryDateRequest) {
        cardRepository.updateExpiredDate(updateExpiryDateRequest.getPan(),updateExpiryDateRequest.getExpiryDate());
    }

    public List<CardResponse> getAllCards(){
        return cardRepository.findAllCards().stream()
                .map(currentEntity -> CardMapper.MapToDto(currentEntity))
                .toList();
    }

    public CardResponse getCardById(Long id){
        return cardRepository.findCardById(id)
                .map(cardEntity -> CardMapper.MapToDto(cardEntity))
                .orElseThrow(() -> new RuntimeException("Card Not Found"));
    }

    public void deleteCardById(Long id){
        cardRepository.deleteCardById(id);
    }

}
