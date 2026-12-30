package com.payflow.service;
import com.payflow.dto.AccountRequestDTO;
import com.payflow.dto.AccountResponseDTO;
import com.payflow.dto.UpdateAccountRequestDTO;
import com.payflow.entity.Account;
import com.payflow.entity.AccountStatus;
import com.payflow.exception.ResourceNotFoundException;
import com.payflow.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    //createAccount
    public AccountResponseDTO createAccount(AccountRequestDTO requestDTO) {
        if (accountRepository.existsByAccountNumber(requestDTO.getAccountNumber())) {
            throw new IllegalArgumentException("Account already exists ");
        }

        Account account = new Account(requestDTO.getAccountNumber(), requestDTO.getAccountHolder(), requestDTO.getBalance());
        Account savedAccount = accountRepository.save(account);
        AccountResponseDTO responseDTO = new AccountResponseDTO(savedAccount.getId(),savedAccount.getAccountNumber(), savedAccount.getAccountHolder(), savedAccount.getBalance(), savedAccount.getStatus());
        return responseDTO;
    }

    //findByStatus
    public List<AccountResponseDTO> getAllActiveAccounts(){
        List<Account>  accounts =accountRepository.findByStatus(AccountStatus.ACTIVE);

        List<AccountResponseDTO> responseDTO= accounts.stream().map(account -> new AccountResponseDTO(
                     account.getId(),
                     account.getAccountNumber(),
                     account.getAccountHolder(),
                     account.getBalance(),
                     account.getStatus()
             )).toList();
             return responseDTO;
    }
    //findById

    public AccountResponseDTO getAccountById(Long id){
        Account accounts= accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id" + id));
        AccountResponseDTO responseDTO= new AccountResponseDTO(
                accounts.getId(),
                accounts.getAccountNumber(),
                accounts.getAccountHolder(),
                accounts.getBalance(),
                accounts.getStatus());
        return  responseDTO;
    }

    //findByAccountNumber
    public AccountResponseDTO getAccountByNumber(String accountNumber){
        Account account=accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()-> new ResourceNotFoundException("Account not found with account number " + accountNumber));
        AccountResponseDTO response=new AccountResponseDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountHolder(),
                account.getBalance(),
                account.getStatus());

        return response;
    }

    //updateHolderName

    public AccountResponseDTO updateDetails(Long id, UpdateAccountRequestDTO requestDTO) {

        //find existing account
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id" + id));

        //update holder name
          account.updateAccountHolder(requestDTO.getAccountHolderU());

        //save throw Repository
        Account saved=accountRepository.save(account);

        //convert account obj-> responeDTO obj
        AccountResponseDTO response= new AccountResponseDTO(
                saved.getId(),
                saved.getAccountNumber(),
                saved.getAccountHolder(),
                saved.getBalance(),
                saved.getStatus());
        return response;
    }

    //Status Updated to block
    @Transactional
    public AccountResponseDTO blockAccount(Long id){
     Account account= accountRepository.findById(id)
             .orElseThrow( () -> new ResourceNotFoundException("Account not found with id" + id));
     account.blockAccount();
     AccountResponseDTO response=new AccountResponseDTO(
             account.getId(),
             account.getAccountNumber(),
             account.getAccountHolder(),
             account.getBalance(),
             account.getStatus()
     );
     return response;
    }

    //Closed account
    @Transactional
    public AccountResponseDTO closeAccount(Long id){
        Account account= accountRepository.findById(id)
                .orElseThrow( () -> new ResourceNotFoundException("Account not found with id" + id));
        account.closeAccount();
        AccountResponseDTO response=new AccountResponseDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountHolder(),
                account.getBalance(),
                account.getStatus()
        );
        return response;
    }

    public List<AccountResponseDTO> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();

        return accounts.stream()
                .map(account -> new AccountResponseDTO(
                        account.getId(),
                        account.getAccountNumber(),
                        account.getAccountHolder(),
                        account.getBalance(),
                        account.getStatus()
                ))
                .toList();
    }


}
