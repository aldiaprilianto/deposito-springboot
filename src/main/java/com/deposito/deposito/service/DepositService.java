package com.deposito.deposito.service;

import com.deposito.deposito.entity.Deposit;
import com.deposito.deposito.dto.DepositDTO;
import com.deposito.deposito.exception.ResourceNotFoundException;
import com.deposito.deposito.repository.DepositRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepositService {

    @Autowired
    private DepositRepository depositRepository;

    // Create a new deposit
    public DepositDTO createDeposit(DepositDTO depositDTO) {
        Deposit deposit = new Deposit();
        deposit.setAccountNumber(depositDTO.getAccountNumber());
        deposit.setAccountHolderName(depositDTO.getAccountHolderName());
        deposit.setAmount(depositDTO.getAmount());
        deposit.setDepositType(depositDTO.getDepositType());
        deposit.setDepositDate(depositDTO.getDepositDate());
        deposit.setDescription(depositDTO.getDescription());
        deposit.setStatus(depositDTO.getStatus());
        deposit.setMaturityDate(depositDTO.getMaturityDate());
        deposit.setInterestRate(depositDTO.getInterestRate());

        Deposit saved = depositRepository.save(deposit);
        return convertToDTO(saved);
    }

    // Get all deposits
    public List<DepositDTO> getAllDeposits() {
        List<Deposit> deposits = depositRepository.findAll();
        return deposits.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Get deposit by ID
    public DepositDTO getDepositById(Long id) {
        Deposit deposit = depositRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deposit not found with id: " + id));
        return convertToDTO(deposit);
    }

    // Update deposit
    public DepositDTO updateDeposit(Long id, DepositDTO depositDTO) {
        Deposit deposit = depositRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deposit not found with id: " + id));

        deposit.setAccountNumber(depositDTO.getAccountNumber());
        deposit.setAccountHolderName(depositDTO.getAccountHolderName());
        deposit.setAmount(depositDTO.getAmount());
        deposit.setDepositType(depositDTO.getDepositType());
        deposit.setDepositDate(depositDTO.getDepositDate());
        deposit.setDescription(depositDTO.getDescription());
        deposit.setStatus(depositDTO.getStatus());
        deposit.setMaturityDate(depositDTO.getMaturityDate());
        deposit.setInterestRate(depositDTO.getInterestRate());

        Deposit updatedDeposit = depositRepository.save(deposit);
        return convertToDTO(updatedDeposit);
    }

    // Delete deposit
    public void deleteDeposit(Long id) {
        Deposit deposit = depositRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deposit not found with id: " + id));

        depositRepository.delete(deposit);
    }

    // Get deposits by account holder name
    public List<DepositDTO> getDepositsByAccountHolderName(String accountHolderName) {
        List<Deposit> deposits = depositRepository.findByAccountHolderName(accountHolderName);
        return deposits.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Get deposits by account number
    public List<DepositDTO> getDepositsByAccountNumber(String accountNumber) {
        List<Deposit> deposits = depositRepository.findByAccountNumber(accountNumber);
        return deposits.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Get deposits by status
    public List<DepositDTO> getDepositsByStatus(String status) {
        List<Deposit> deposits = depositRepository.findByStatus(status);
        return deposits.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Convert entity to DTO
    private DepositDTO convertToDTO(Deposit deposit) {
        DepositDTO dto = new DepositDTO();
        dto.setId(deposit.getId());
        dto.setAccountNumber(deposit.getAccountNumber());
        dto.setAccountHolderName(deposit.getAccountHolderName());
        dto.setAmount(deposit.getAmount());
        dto.setDepositType(deposit.getDepositType());
        dto.setDepositDate(deposit.getDepositDate());
        dto.setDescription(deposit.getDescription());
        dto.setStatus(deposit.getStatus());
        dto.setMaturityDate(deposit.getMaturityDate());
        dto.setInterestRate(deposit.getInterestRate());
        return dto;
    }
}