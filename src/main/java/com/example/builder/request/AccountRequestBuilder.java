package com.example.builder.request;

import com.example.beans.request.AccountResourceRequest;
import com.example.beans.request.AccountServiceRequest;
import org.springframework.stereotype.Component;

@Component
public class AccountRequestBuilder {
    public AccountServiceRequest buildServiceRequest(AccountResourceRequest resourceRequest){
         AccountServiceRequest serviceRequest = new AccountServiceRequest();
         serviceRequest.setAccountHolderName(resourceRequest.getAccountHolderName());
         serviceRequest.setAccountNo(resourceRequest.getAccountNo());
         serviceRequest.setPinNo(resourceRequest.getPinNo());
         serviceRequest.setBalance(resourceRequest.getBalance());
         serviceRequest.setBranch(resourceRequest.getBranch());

         return serviceRequest;
    }
}
