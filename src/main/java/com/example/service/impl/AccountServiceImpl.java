package com.example.service.impl;

import com.example.beans.entity.AccountEntity;
import com.example.beans.response.AccountDAOResponse;
import com.example.beans.response.AccountServiceResponse;
import com.example.builder.response.AccountResponseBuilder;
import com.example.dao.AccountDAO;
import com.example.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements IAccountService {
     @Autowired
     private AccountResponseBuilder responseBuilder;

     @Autowired
     private AccountDAO dao;

     @Override
    public AccountServiceResponse getByAccountNo(String accountNo) {
         System.out.println("AccountServiceImpl.getByAccountNo******************************>"+accountNo);
         AccountServiceResponse serviceResponse = new AccountServiceResponse();
         AccountEntity entity = dao.getByAccountNo(accountNo);

         serviceResponse.setAccountHolderName(entity.getAccountHolderName());
         serviceResponse.setAccountNo(entity.getAccountNo());
         serviceResponse.setPinNo(entity.getPinNo());
         serviceResponse.setBalance(entity.getBalance());
         serviceResponse.setBranch(entity.getBranch());

         System.out.println("AccountServiceImpl.getByAccountNo*************************************>"+serviceResponse);
        return serviceResponse;
    }
}
