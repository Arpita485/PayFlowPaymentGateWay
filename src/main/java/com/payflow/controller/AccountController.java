package com.payflow.controller;
import com.payflow.dto.AccountRequestDTO;
import com.payflow.dto.AccountResponseDTO;
import com.payflow.dto.UpdateAccountRequestDTO;
import com.payflow.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService=accountService;
    }

    //createAccount
    @PostMapping("/createAccount")
    public ResponseEntity<AccountResponseDTO> createAccount( @Valid @RequestBody AccountRequestDTO requestDTO){
        AccountResponseDTO responseDTO=  accountService.createAccount(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    //FindByStatus
    @GetMapping("/findAccountByStatus")
    public ResponseEntity<List<AccountResponseDTO>> findByStatus( ){
        List<AccountResponseDTO> response= accountService.getAllActiveAccounts();
        return ResponseEntity.ok(response);
    }

    //findById
    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDTO> findById(@PathVariable Long id){
       AccountResponseDTO response= accountService.getAccountById(id);
        return ResponseEntity.ok(response);
    }

    //findByAccountNumber

    @GetMapping("/number/{accountNumber}")
    public ResponseEntity <AccountResponseDTO> findByAccountNumber(@PathVariable String accountNumber){
        AccountResponseDTO response= accountService.getAccountByNumber(accountNumber);
        return  ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity <AccountResponseDTO> updateAccountDetails(@PathVariable Long id,
            @Valid
            @RequestBody UpdateAccountRequestDTO request){
        AccountResponseDTO response=accountService.updateDetails(id,request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/blockAccount/{id}")
    public ResponseEntity<AccountResponseDTO> blockAccount(@PathVariable Long id){
        AccountResponseDTO response= accountService.blockAccount(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/closeAccount/{id}")
    public ResponseEntity<AccountResponseDTO> closeAccount(@PathVariable Long id){
        AccountResponseDTO response= accountService.closeAccount(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/all")
    public ResponseEntity<List<AccountResponseDTO>> getAllAccounts() {
        List<AccountResponseDTO> response = accountService.getAllAccounts();
        return ResponseEntity.ok(response);
    }

}
