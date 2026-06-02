package com.aadarsh.accounts.service.impl;

import com.aadarsh.accounts.constants.AccountConstants;
import com.aadarsh.accounts.dto.AccountsDto;
import com.aadarsh.accounts.dto.CustomerDto;
import com.aadarsh.accounts.entity.Accounts;
import com.aadarsh.accounts.entity.Customer;
import com.aadarsh.accounts.exception.CustomerAlreadyExistsException;
import com.aadarsh.accounts.exception.ResourceNotFoundException;
import com.aadarsh.accounts.mapper.AccountsMapper;
import com.aadarsh.accounts.mapper.CustomerMapper;
import com.aadarsh.accounts.repository.AccountsRepository;
import com.aadarsh.accounts.repository.CustomerRepository;
import com.aadarsh.accounts.service.IAccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;


@Service
@AllArgsConstructor
@Slf4j
public class AccountsServiceImpl implements IAccountService {

    CustomerRepository customerRepository;
    AccountsRepository accountsRepository;

    /**
     *
     * @param customerDto - CustomerDto object
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        log.info("Creating account");
        Optional<Customer> checkCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(checkCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer Already registered with given mobile number "
             + customerDto.getMobileNumber());
        }
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());
        Customer savedCustomer = customerRepository.save(customer);

        Accounts newAccount = createNewAccount(savedCustomer);
        accountsRepository.save(newAccount);
    }

    /**
     *
     * @param customer - Customer object
     * @return the new account details
     */
    private Accounts createNewAccount(Customer customer){
        Accounts newAccounts = new Accounts();
        newAccounts.setCustomerId(customer.getCustomerId());
        newAccounts.setAccountType(AccountConstants.SAVINGS);
        newAccounts.setBranchAddress(AccountConstants.ADDRESS);

        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);
        newAccounts.setAccountNumber(randomAccNumber);

        return newAccounts;
    }

    /**
     *
     * @param mobileNumber : mobileNumber field of Customer
     * @return account details based on mobile number
     */

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        Optional<Customer> customer = customerRepository.findByMobileNumber(mobileNumber);

        if(customer.isEmpty()){
            throw new ResourceNotFoundException("Customer","mobileNumber",mobileNumber);
        }
        Accounts accounts = accountsRepository.findByCustomerId(customer.get().getCustomerId()).orElseThrow(
                ()-> new ResourceNotFoundException("Account","customerId",customer.get().getCustomerId().toString())
        );

        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer.get(),new CustomerDto());
        customerDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts,new AccountsDto()));

        return  customerDto;

    }

    /**
     *
     * @param customerDto : contains information about customer and account to be updated
     * @return boolean indicating if accounts is updated successfully or not
     */
    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();

        if(accountsDto!=null){
            Accounts accounts = accountsRepository.findById(accountsDto.getAccountNumber()).orElseThrow(
                    ()-> new ResourceNotFoundException("Account","AccountNumber",accountsDto.getAccountNumber().toString())
            );

            AccountsMapper.mapToAccounts(accountsDto,accounts);
            accounts = accountsRepository.save(accounts);

            Long customerId = accounts.getCustomerId();
            Customer customer = customerRepository.findById(customerId).orElseThrow(
                    ()-> new ResourceNotFoundException("Customer","CustomerID",customerId.toString())
            );

            CustomerMapper.mapToCustomer(customerDto,customer);
            customerRepository.save(customer);

            isUpdated = true;
        }
        return isUpdated;
    }

    /**
     *
     * @param mobileNumber
     * @return boolean indicating if account is deleted successfully or not
     */
    @Transactional
    @Override
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(

                ()-> new ResourceNotFoundException("Customer","MobileNumber",mobileNumber)
        );
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                ()-> new ResourceNotFoundException("Account","CustomerID",customer.getCustomerId().toString())
        );
        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }
}
