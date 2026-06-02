package com.aadarsh.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;


@Schema(
        name = "Customer",
        description = "Schema to hold Customer and Account Information"
)
@Data
public class CustomerDto {

    @Schema(
            description = "Name of the Customer",example = "Ramu"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    @Size(min = 5,max = 30,message = "The length of customer name should be between 5 to 30")
    private String name;

    @Schema(
            description = "Email of the Customer",example = "ramu@gmail.com"
    )
    @NotEmpty(message = "Email address cannot be null or empty")
    @Email(message = "Email address should be valid value")
    private String email;

    @Schema(
            description = "Mobile Number of the Customer",example = "1234567890"
    )
    @NotEmpty(message = "Mobile number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(
            description = "Account Information of the Customer"
    )
    private AccountsDto accountsDto;
}
