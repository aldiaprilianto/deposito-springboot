package com.deposito.deposito;

import com.deposito.deposito.entity.Deposit;
import com.deposito.deposito.repository.DepositRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private DepositRepository depositRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Clear existing data
        depositRepository.deleteAll();
        
        // Add sample deposits
        Deposit deposit1 = new Deposit();
        deposit1.setAccountNumber("ACC001");
        deposit1.setAccountHolderName("John Doe");
        deposit1.setAmount(new BigDecimal("10000.00"));
        deposit1.setDepositType("Fixed");
        deposit1.setDepositDate(LocalDateTime.now());
        deposit1.setDescription("Business Fixed Deposit");
        deposit1.setStatus("Active");
        deposit1.setMaturityDate(LocalDateTime.now().plusYears(1));
        deposit1.setInterestRate(new BigDecimal("5.50"));
        
        Deposit deposit2 = new Deposit();
        deposit2.setAccountNumber("ACC002");
        deposit2.setAccountHolderName("Jane Smith");
        deposit2.setAmount(new BigDecimal("25000.00"));
        deposit2.setDepositType("Savings");
        deposit2.setDepositDate(LocalDateTime.now());
        deposit2.setDescription("Business Savings Deposit");
        deposit2.setStatus("Active");
        deposit2.setInterestRate(new BigDecimal("3.25"));
        
        depositRepository.save(deposit1);
        depositRepository.save(deposit2);
        
        System.out.println("Sample deposits loaded successfully!");
    }
}