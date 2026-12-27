package com.payflow.dto;
import jakarta.validation.constraints.NotBlank;

public class UpdateAccountRequestDTO {

    @NotBlank(message = "Account Name cannot be null")
    private String accountHolderU;

    public String getAccountHolderU(){
        return accountHolderU;
    }

    public void setAccountHolderU(String accountHolderU){
        this.accountHolderU=accountHolderU;
    }
}
