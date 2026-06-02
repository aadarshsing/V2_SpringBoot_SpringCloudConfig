package com.aadarsh.loans.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
@Schema(
        name = "Loan",
        description = "Schema to hold Loan Information"
)
public class LoanDto {

    @Schema(
            description = "mobileNumber of Customer", example = "2358364859"
    )
    @NotEmpty(message = "mobileNumber cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "MobileNumber must be 10 digits")
    private String mobileNumber;

    @Schema(
            description = "Loan Number of the customer", example = "548732457654"
    )
    @NotEmpty(message = "Loan Number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{12})",message = "LoanNumber must be 12 digits")
    private String loanNumber;

    @Schema(
            description = "Type of the loan", example = "Home Loan"
    )
    @NotEmpty(message = "loanType cannot be null or empty")
    private String loanType;

    @Schema(
            description = "Total loan amount", example = "100000"
    )
    @Positive(message = "total loan amount must be greater than zero")
    private int totalLoan;

    @Schema(
            description = "Total loan amount paid", example = "1000"
    )
    @PositiveOrZero(message = "Total loan amount paid must be equal or greater than zero")
    private int amountPaid;

    @Schema(
            description = "Total outstanding amount against a loan", example = "99000"
    )
    @PositiveOrZero(message = "Total Outstanding amount  must be equal or greater than zero")
    private int outstandingAmount;
}
