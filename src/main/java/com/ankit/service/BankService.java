package com.ankit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ankit.entity.BankAccount;
import com.ankit.entity.Customer;
import com.ankit.repository.BankAccountRepository;
import com.ankit.repository.CustomerRepository;

@Service
public class BankService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private BankAccountRepository bankAccountRepository;
	
	public void createData() {

        Customer c1 = new Customer();
        c1.setCustomerName("Ankit");
        c1.setCity("Hyderabad");

        Customer c2 = new Customer();
        c2.setCustomerName("Rahul");
        c2.setCity("Delhi");

        BankAccount a1 = new BankAccount();
        a1.setAccountType("Savings");
        a1.setBalance(5000.0);

        BankAccount a2 = new BankAccount();
        a2.setAccountType("Current");
        a2.setBalance(10000.0);

      List<BankAccount> listbank = List.of(a1,a2);
      List<Customer> listcust = List.of(c1,c2);
      
      c1.setAccounts(listbank);
      c2.setAccounts(listbank);
      
      a1.setCustomers(listcust);
      a2.setCustomers(listcust);

       
        customerRepository.save(c1);
        customerRepository.save(c2);
    }
}

