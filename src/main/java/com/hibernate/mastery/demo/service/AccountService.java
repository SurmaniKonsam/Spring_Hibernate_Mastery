package com.hibernate.mastery.demo.service;


import jakarta.transaction.Transactional;
import com.hibernate.mastery.demo.model.Account;
import org.springframework.beans.factory.annotation.Autowired;
import com.hibernate.mastery.demo.repository.AccountRepository;
import org.springframework.stereotype.Service;


@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    public void createAccount() {
        Account account = new Account();
        account.setAccountHolderName("Tony");
        account.setBalance(50000.0);
        accountRepository.save(account);
    }
}
