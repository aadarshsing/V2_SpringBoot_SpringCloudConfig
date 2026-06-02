package com.aadarsh.loans.controller;


import com.aadarsh.loans.constants.LoansConstants;
import com.aadarsh.loans.dto.ErrorResponseDto;
import com.aadarsh.loans.dto.LoanDto;
import com.aadarsh.loans.dto.LoansContactInfoDto;
import com.aadarsh.loans.dto.ResponseDto;
import com.aadarsh.loans.service.ILoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api",produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
@Tag(
        name = "CRUD REST APIs for Loans for LaxmiCheatFund",
        description = "CRUD REST APIs in LaxmiCheatFund to CREATE,UPDATE,FETCH and DELETE Loans details"
)
public class LoansController {

    @Value("${build.version}")
    private String  buildVerison;

    @Autowired
    ILoanService loanService;

    @Autowired
    Environment environment;

    @Autowired
    LoansContactInfoDto loansContactInfoDto;

    @Operation(
            summary = "Create Loan REST API",
            description = "REST API to create new LoanAccount in LaxmiCheatFund"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status Created"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema =  @Schema(
                                    implementation = ErrorResponseDto.class
                            )
                    )
            )
    }
    )
    @PostMapping("/loans")
    public ResponseEntity<ResponseDto> createLoan(@RequestParam
                                                         @Pattern(regexp = "(^$|[0-9]{10})",
                                                                 message = "MobileNumber must be 10 digits")
                                                         String mobileNumber){

        loanService.createLoan(mobileNumber);
        return  new ResponseEntity<>(new ResponseDto(
                LoansConstants.STATUS_201,
                LoansConstants.MESSAGE_201
                ),
                HttpStatus.CREATED);
    }

    @Operation(
            summary = "Fetch Loan REST API",
            description = "REST API to fetch loan details from LaxmiCheatFund"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status Ok"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema =  @Schema(
                                    implementation = ErrorResponseDto.class
                            )
                    )
            )
    }
    )
    @GetMapping("/loans")
    public ResponseEntity<LoanDto> fetchLoan(@RequestParam
                                                 @Pattern(regexp = "(^$|[0-9]{10})",
                                                         message = "MobileNumber must be 10 digits")
                                                 String mobileNumber){

        return new ResponseEntity<>(
                loanService.fetchLoan(mobileNumber),
                HttpStatus.OK
        );
    }

    @Operation(
            summary = "Update Loan REST API",
            description = "REST API to update loan details in LaxmiCheatFund"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status Ok"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema =  @Schema(
                                    implementation = ErrorResponseDto.class
                            )
                    )
            )
    }
    )
    @PutMapping("/loans")
    public ResponseEntity<ResponseDto> updateLoan(@Valid @RequestBody LoanDto loanDto){

        boolean isUpdated = loanService.updateLoan(loanDto);
        if(isUpdated){
            return ResponseEntity.ok().body(new ResponseDto(
                    LoansConstants.STATUS_200,
                    LoansConstants.MESSAGE_200
            ));
        }
        else{
            return ResponseEntity.ok().body(new ResponseDto(
                    LoansConstants.STATUS_417,
                    LoansConstants.MESSAGE_417_UPDATE
            ));
        }
    }

    @Operation(
            summary = "Delete Loan REST API",
            description = "REST API to delete  LoanAccount in LaxmiCheatFund"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status Ok"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema =  @Schema(
                                    implementation = ErrorResponseDto.class
                            )
                    )
            )
    }
    )
    @DeleteMapping("/loans")
    public ResponseEntity<ResponseDto> deleteLoan(@RequestParam
                                                      @Pattern(regexp = "(^$|[0-9]{10})",
                                                              message = "MobileNumber must be 10 digits")
                                                      String mobileNumber){

        boolean isdeleted = loanService.deleteLoan(mobileNumber);
        if(isdeleted){
            return ResponseEntity.ok().body(new ResponseDto(
                    LoansConstants.STATUS_200,
                    LoansConstants.MESSAGE_200
            ));
        }
        else{
            return ResponseEntity.ok().body(new ResponseDto(
                    LoansConstants.STATUS_417,
                    LoansConstants.MESSAGE_417_DELETE
            ));
        }
    }
    @Operation(
            summary = "Fetch build information",
            description = "REST build info from Loan MS"

    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema =  @Schema(
                                    implementation = ErrorResponseDto.class
                            )
                    )
            )
    }
    )
    @GetMapping("build-info")
    public ResponseEntity<String> getBuildInfo(){
        return ResponseEntity.status(HttpStatus.OK).body(buildVerison);
    }

    @Operation(
            summary = "Fetch Java version",
            description = "Get java version that is installed in Loan Microservices"

    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema =  @Schema(
                                    implementation = ErrorResponseDto.class
                            )
                    )
            )
    }
    )
    @GetMapping("java-version")
    public ResponseEntity<String> getJavaVersion(){
        return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("JAVA_HOME"));
    }
    @Operation(
            summary = "Fetch contact info",
            description = "Get Contact Information of developer who develop  Loan Microservices"

    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema =  @Schema(
                                    implementation = ErrorResponseDto.class
                            )
                    )
            )
    }
    )
    @GetMapping("contact-info")
    public ResponseEntity<LoansContactInfoDto> getContactInfo(){
        return ResponseEntity.status(HttpStatus.OK).body(
                loansContactInfoDto
        );
    }
}
