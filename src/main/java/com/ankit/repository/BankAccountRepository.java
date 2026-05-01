package com.ankit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ankit.entity.BankAccount;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {

}
