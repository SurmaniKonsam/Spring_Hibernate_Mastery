package com.hibernate.mastery.demo.repository;

import com.hibernate.mastery.demo.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {
    //We will try to derive our query today

}
