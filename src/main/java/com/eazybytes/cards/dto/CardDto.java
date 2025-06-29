package com.eazybytes.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Schema(
        name = "Cards",
        description = "Schema to hold Card information"
)
@Data
public class CardDto {

    @NotEmpty(message = "MobileNumber cannot be null or empty")
    @Pattern(regexp = "^$|[0-9]{10}", message = "Mobile number should be 10 digits")
    @Schema(
            description = "Mobile number of customer",
            example = "4354437687"
    )
    private String mobileNumber;

    @NotEmpty(message = "CardNumber cannot be null or empty")
    @Pattern(regexp = "^$|[0-9]{12}", message = "Card number should be 12 digits")
    @Schema(
            description = "Card number of customer",
            example = "100646930341"
    )
    private String cardNumber;

    @NotEmpty(message = "CardType cannot be null or empty")
    @Schema(
            description = "Type of card",
            example = "Credit Card"
    )
    private String cardType;

    @Positive(message = "Total card limit should be more than 0")
    @Schema(
            description = "Total amount limit available for a card",
            example = "100000"
    )
    private int totalLimit;

    @PositiveOrZero(message = "Amount used should equal or greater than 0")
    @Schema(
            description = "Total amount used by Customer",
            example = "1000"
    )
    private int AmountUsed;

    @PositiveOrZero(message = "Total amount available should be equal or greater than 0")
    @Schema(
            description = "Total amount available left in a card",
            example = "90000"
    )
    private int AvailableAmount;

}
