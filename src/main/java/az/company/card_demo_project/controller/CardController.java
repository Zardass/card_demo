package az.company.card_demo_project.controller;

import az.company.card_demo_project.dao.entity.CardEntity;
import az.company.card_demo_project.model.request.CreateCardRequest;
import az.company.card_demo_project.model.request.IncreaseCardRequest;
import az.company.card_demo_project.model.request.UpdateCardStatusRequest;
import az.company.card_demo_project.model.request.UpdateExpiryDateRequest;
import az.company.card_demo_project.model.response.CardResponse;
import az.company.card_demo_project.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/card")
@RequiredArgsConstructor
public class CardController {
    private final CardService cardService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createCard(@RequestBody CreateCardRequest createCardRequest) {
        cardService.createCard(createCardRequest);
    }

    @PatchMapping("/block")
    public void blockCard(@RequestBody UpdateCardStatusRequest updateCardStatusRequest) {
        cardService.blockCard(updateCardStatusRequest);
    }

    @PatchMapping("/unblock")
    public void unblockCard(@RequestBody UpdateCardStatusRequest updateCardStatusRequest) {
        cardService.unblockCard(updateCardStatusRequest);
    }

    @PatchMapping("/balance")
    public void increaseBalance(@RequestBody IncreaseCardRequest increaseCardRequest) {
        cardService.increaseBalance(increaseCardRequest);
    }

    @PatchMapping("/expiry")
    public void updateExpiryDate(@RequestBody UpdateExpiryDateRequest updateExpiryDateRequest) {
        cardService.updateExpiryDate(updateExpiryDateRequest);
    }

    @GetMapping
    public List<CardResponse> getCards() {
        return cardService.getAllCards();
    }

    @GetMapping("{id}")
    public CardResponse getCardById(@PathVariable Long id) {
        return cardService.getCardById(id);
    }

    @DeleteMapping("{id}")
    public void deleteCardById(@PathVariable Long id) {
        cardService.deleteCardById(id);
    }
}
