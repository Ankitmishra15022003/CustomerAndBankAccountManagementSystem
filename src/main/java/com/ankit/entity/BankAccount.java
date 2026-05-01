package com.ankit.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "bank_info51")
public class BankAccount {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bank_seq")
	@SequenceGenerator(name = "bank_seq", sequenceName = "bank_seq", allocationSize = 1)
	private Long accountId;

	private String accountType;
	private Double balance;

	@ManyToMany(mappedBy = "accounts", cascade = CascadeType.ALL)
	private List<Customer> customers = new ArrayList<>();

}
