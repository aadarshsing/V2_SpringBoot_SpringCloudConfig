package com.aadarsh.loans.service;


import com.aadarsh.loans.dto.LoanDto;

public interface ILoanService {

    /**
     *
     * @param mobileNumber - mobile number of the customer
     */
    void createLoan(String mobileNumber);

    /**
     *
     * @param mobileNumber - mobile number of the customer
     * @return - the loan details based on given mobile Number
     */
    LoanDto fetchLoan(String mobileNumber);

    /**
     *
     * @param loanDto - LoansDto object
     * @return boolean indicating whether the card details is updated successfully or not
     */
    boolean updateLoan(LoanDto loanDto);

    /**
     *
     * @param mobileNumber - mobile number of the customer
     * @return boolean indicating whether the loan details is deleted successfully or not
     */
    boolean deleteLoan(String mobileNumber);
}
