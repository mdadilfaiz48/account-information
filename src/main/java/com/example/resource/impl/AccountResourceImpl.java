package com.example.resource.impl;

import com.example.beans.response.AccountResourceResponse;
import com.example.beans.response.AccountServiceResponse;
import com.example.builder.request.AccountRequestBuilder;
import com.example.builder.response.AccountResponseBuilder;
import com.example.resource.IAccountResource;
import com.example.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController

public class AccountResourceImpl implements IAccountResource {

    @Autowired
    private IAccountService service;

//    @Autowired
//    private AccountRequestBuilder requestBuilder;

    @Autowired
    private AccountResponseBuilder responseBuilder;

    @Override
    @RequestMapping(path = "/account/{accountNo}",method = RequestMethod.GET,produces = MediaType.APPLICATION_JSON_VALUE)
    public AccountResourceResponse getByAccountNo(@PathVariable String accountNo) {
        System.out.println("AccountResourceImpl.getByAccountNo@@@@@@@@@@@@@@@@@@@@@@@@>"+accountNo);

        AccountServiceResponse serviceResponse = service.getByAccountNo(accountNo);

        AccountResourceResponse resourceResponse = responseBuilder.buildResourceResponse(serviceResponse);

        System.out.println("AccountResourceImpl.getByAccountNo@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@>"+resourceResponse);
        return resourceResponse;
    }
}
