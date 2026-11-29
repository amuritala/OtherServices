package com.techstack.corebanking.Repository;

import com.techstack.corebanking.model.AccountClass;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface AccountClassRepository extends JpaRepository<AccountClass, Long> {
    @Query(value = "select account_class,description  from sttm_account_class where AUTH_STAT = 'A'", nativeQuery = true)
    List<AccountClass> listAccountClassNative();

}
