package com.kshrd.springdatajpahomework.repository;

import com.kshrd.springdatajpahomework.model.CustomerAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerAccountRepository extends JpaRepository<CustomerAccount, Long> {
    boolean existsByUsername(String username);
}
