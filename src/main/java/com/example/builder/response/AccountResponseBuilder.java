package com.example.builder.response;

import com.example.beans.response.AccountResourceResponse;
import com.example.beans.response.AccountServiceResponse;
import org.springframework.stereotype.Component;

@Component
public class AccountResponseBuilder {

    public AccountResourceResponse buildResourceResponse(AccountServiceResponse serviceResponse){
        AccountResourceResponse resourceResponse = new AccountResourceResponse();
        resourceResponse.setAccountHolderName(serviceResponse.getAccountHolderName());
        resourceResponse.setAccountNo(serviceResponse.getAccountNo());
        resourceResponse.setPinNo(serviceResponse.getPinNo());
        resourceResponse.setBalance(serviceResponse.getBalance());
        resourceResponse.setBranch(serviceResponse.getBranch());
        return resourceResponse;
    }
}
