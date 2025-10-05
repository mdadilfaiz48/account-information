package com.example.dao;

import com.example.beans.entity.AccountEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountDAO extends MongoRepository<AccountEntity, String> {
    AccountEntity getByAccountNo(String accountNo);

}
