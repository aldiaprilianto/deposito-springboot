package com.deposito.deposito.repository;

import com.deposito.deposito.entity.Deposit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepositRepository extends JpaRepository<Deposit, Long> {
    List<Deposit> findByAccountHolderName(String accountHolderName);
    List<Deposit> findByAccountNumber(String accountNumber);
    List<Deposit> findByStatus(String status);
}