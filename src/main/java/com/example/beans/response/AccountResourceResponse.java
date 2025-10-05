package com.example.beans.response;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class AccountResourceResponse {
    private String accountHolderName;
    private String accountNo;
    @JsonIgnore
    private int pinNo;
    private int balance;
    private String branch;

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public int getPinNo() {
        return pinNo;
    }

    public void setPinNo(int pinNo) {
        this.pinNo = pinNo;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "AccountResourceResponse{" +
                "accountHolderName='" + accountHolderName + '\'' +
                ", accountNo='" + accountNo + '\'' +
                ", pinNo=" + pinNo +
                ", balance=" + balance +
                ", branch='" + branch + '\'' +
                '}';
    }
}
