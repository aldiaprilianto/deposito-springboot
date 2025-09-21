package com.deposito.deposito.controller;

import com.deposito.deposito.dto.DepositDTO;
import com.deposito.deposito.dto.ApiResponse;
import com.deposito.deposito.service.DepositService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
// import removed: entity.Deposit not used

import java.util.List;

@RestController
@RequestMapping("/api/deposits")
@CrossOrigin(origins = "*")
public class DepositController {
    
    @Autowired
    private DepositService depositService;
    
    // Create a new deposit
    @PostMapping
    public ResponseEntity<ApiResponse<DepositDTO>> createDeposit(@RequestBody DepositDTO depositDTO) {
        DepositDTO created = depositService.createDeposit(depositDTO);
        ApiResponse<DepositDTO> body = ApiResponse.success(HttpStatus.CREATED.value(), "Permintaan berhasil diproses", created);
        return new ResponseEntity<>(body, HttpStatus.CREATED);
    }
    
    // Get all deposits
    @GetMapping
    public ResponseEntity<ApiResponse<List<DepositDTO>>> getAllDeposits() {
        List<DepositDTO> deposits = depositService.getAllDeposits();
        ApiResponse<List<DepositDTO>> body = ApiResponse.success(HttpStatus.OK.value(), "Permintaan berhasil diproses", deposits);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
    
    // Get deposit by ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepositDTO>> getDepositById(@PathVariable Long id) {
        DepositDTO deposit = depositService.getDepositById(id);
        ApiResponse<DepositDTO> body = ApiResponse.success(HttpStatus.OK.value(), "Permintaan berhasil diproses", deposit);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
    
    // Update deposit
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepositDTO>> updateDeposit(@PathVariable Long id, @RequestBody DepositDTO depositDTO) {
        DepositDTO updatedDeposit = depositService.updateDeposit(id, depositDTO);
        ApiResponse<DepositDTO> body = ApiResponse.success(HttpStatus.OK.value(), "Permintaan berhasil diproses", updatedDeposit);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
    
    // Delete deposit
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDeposit(@PathVariable Long id) {
        depositService.deleteDeposit(id);
        ApiResponse<Void> body = ApiResponse.success(HttpStatus.NO_CONTENT.value(), "Permintaan berhasil diproses", null);
        return new ResponseEntity<>(body, HttpStatus.NO_CONTENT);
    }
    
    // Get deposits by account holder name
    @GetMapping("/account-holder/{name}")
    public ResponseEntity<ApiResponse<List<DepositDTO>>> getDepositsByAccountHolderName(@PathVariable String name) {
        List<DepositDTO> deposits = depositService.getDepositsByAccountHolderName(name);
        ApiResponse<List<DepositDTO>> body = ApiResponse.success(HttpStatus.OK.value(), "Permintaan berhasil diproses", deposits);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
    
    // Get deposits by account number
    @GetMapping("/account-number/{number}")
    public ResponseEntity<ApiResponse<List<DepositDTO>>> getDepositsByAccountNumber(@PathVariable String number) {
        List<DepositDTO> deposits = depositService.getDepositsByAccountNumber(number);
        ApiResponse<List<DepositDTO>> body = ApiResponse.success(HttpStatus.OK.value(), "Permintaan berhasil diproses", deposits);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
    
    // Get deposits by status
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<DepositDTO>>> getDepositsByStatus(@PathVariable String status) {
        List<DepositDTO> deposits = depositService.getDepositsByStatus(status);
        ApiResponse<List<DepositDTO>> body = ApiResponse.success(HttpStatus.OK.value(), "Permintaan berhasil diproses", deposits);
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
}