package com.example.resource;

import com.example.beans.response.AccountResourceResponse;

public interface IAccountResource {

    public AccountResourceResponse getByAccountNo(String accountNo);
}
