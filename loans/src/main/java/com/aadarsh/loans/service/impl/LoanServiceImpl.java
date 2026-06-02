package com.aadarsh.loans.service.impl;

import com.aadarsh.loans.constants.LoansConstants;
import com.aadarsh.loans.dto.LoanDto;
import com.aadarsh.loans.entity.Loans;
import com.aadarsh.loans.exception.LoansAlreadyExistException;
import com.aadarsh.loans.exception.ResourceNotFoundException;
import com.aadarsh.loans.mapper.LoansMapper;
import com.aadarsh.loans.repository.LoansRepository;
import com.aadarsh.loans.service.ILoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class LoanServiceImpl implements ILoanService {

    @Autowired
    private LoansRepository loansRepository;

    /**
     *
     * @param mobileNumber - mobile number of the customer
     */
    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loans> loansOptional = loansRepository.findByMobileNumber(mobileNumber);
        if(loansOptional.isPresent()){
            throw  new LoansAlreadyExistException("Loans already registered with given mobile Number "+mobileNumber);
        }
        Loans loans = createNewLoan(mobileNumber);
        loansRepository.save(loans);

    }

    private Loans createNewLoan(String mobileNumber) {

        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        Loans newLoans  = new Loans();
        newLoans.setMobileNumber(mobileNumber);
        newLoans.setLoanNumber(Long.toString(randomLoanNumber));
        newLoans.setLoanType(LoansConstants.HOME_LOAN);
        newLoans.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoans.setAmountPaid(0);
        newLoans.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        return  newLoans;
    }

    /**
     *
     * @param mobileNumber - mobile number of the customer
     * @return loanDto containing information about loan
     */
    @Override
    public LoanDto fetchLoan(String mobileNumber) {
        Loans loansOptional = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException(
                        "Loans",
                        "mobileNumber",
                        mobileNumber

                )
        );
        return LoansMapper.mapToLoanDto(loansOptional,new LoanDto());
    }

    /**
     *
     * @param loanDto - LoansDto object
     * @return boolean indicating whether loan details is updated successfully or not
     */

    @Override
    public boolean updateLoan(LoanDto loanDto) {
        Loans loans = loansRepository.findByLoanNumber(loanDto.getLoanNumber()).orElseThrow(
                ()-> new ResourceNotFoundException(
                        "Loans",
                        "LoanNumber",
                        loanDto.getLoanNumber()

                )
        );
        LoansMapper.mapToLoans(loanDto, loans);
        loansRepository.save(loans);
        return true;

    }

    /**
     *
     * @param mobileNumber - mobile number of the customer
     * @return boolean indicating whether loan is deleted successfully or not
     */
    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loans loansOptional = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException(
                        "Loans",
                        "mobileNumber",
                        mobileNumber

                )
        );
        loansRepository.deleteById(loansOptional.getLoanId());
        return true;
    }
}
