package com.example.service;

import com.example.beans.response.AccountServiceResponse;

public interface IAccountService {

    public AccountServiceResponse getByAccountNo(String accountNo);

}
