package com.ankit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ankit.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
