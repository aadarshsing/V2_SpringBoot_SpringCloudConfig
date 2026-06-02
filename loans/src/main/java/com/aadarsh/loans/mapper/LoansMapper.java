package com.aadarsh.loans.mapper;

import com.aadarsh.loans.dto.LoanDto;
import com.aadarsh.loans.entity.Loans;

public class LoansMapper {

    public static LoanDto mapToLoanDto(Loans loans,LoanDto loanDto){

        loanDto.setLoanNumber(loans.getLoanNumber());
        loanDto.setLoanType(loans.getLoanType());
        loanDto.setMobileNumber(loans.getMobileNumber());
        loanDto.setTotalLoan(loans.getTotalLoan());
        loanDto.setAmountPaid(loans.getAmountPaid());
        loanDto.setOutstandingAmount(loans.getOutstandingAmount());

        return loanDto;
    }
    public static Loans mapToLoans(LoanDto loanDto, Loans loans){

        loans.setLoanNumber(loanDto.getLoanNumber());
        loans.setLoanType(loanDto.getLoanType());
        loans.setMobileNumber(loanDto.getMobileNumber());
        loans.setOutstandingAmount(loanDto.getOutstandingAmount());
        loans.setTotalLoan(loans.getTotalLoan());
        loans.setAmountPaid(loanDto.getAmountPaid());
        return  loans;
    }
}
