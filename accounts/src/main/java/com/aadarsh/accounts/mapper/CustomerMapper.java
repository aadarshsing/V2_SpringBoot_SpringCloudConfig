package com.aadarsh.accounts.mapper;


import com.aadarsh.accounts.dto.CustomerDto;
import com.aadarsh.accounts.entity.Customer;

public class CustomerMapper {

    public static Customer mapToCustomer(CustomerDto customerDto,Customer customer){

         customer.setName(customerDto.getName());
         customer.setEmail(customerDto.getEmail());
         customer.setMobileNumber(customerDto.getMobileNumber());

         return customer;
    }

    public static  CustomerDto mapToCustomerDto(Customer customer,CustomerDto customerDto){


        customerDto.setEmail(customer.getEmail());
        customerDto.setName(customer.getName());
        customerDto.setMobileNumber(customer.getMobileNumber());

        return customerDto;
    }
}
