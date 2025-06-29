package com.eazybytes.cards.mapper;


import com.eazybytes.cards.dto.CardDto;
import com.eazybytes.cards.entity.Card;

public class CardMapper {

    public static Card mapToCard(CardDto cardDto, Card card){
        card.setCardNumber(cardDto.getCardNumber());
        card.setCardType(cardDto.getCardType());
        card.setMobileNumber(cardDto.getMobileNumber());
        card.setTotalLimit(cardDto.getTotalLimit());
        card.setAmountUsed((cardDto.getAmountUsed()));
        card.setAvailableAmount(cardDto.getAvailableAmount());
        return card;
    }

    public static CardDto mapToCardDto(Card card, CardDto cardDto){
        cardDto.setCardNumber(card.getCardNumber());
        cardDto.setCardType(card.getCardType());
        cardDto.setMobileNumber(card.getMobileNumber());
        cardDto.setTotalLimit(card.getTotalLimit());
        cardDto.setAmountUsed((card.getAmountUsed()));
        cardDto.setAvailableAmount(card.getAvailableAmount());
        return cardDto;
    }
}
