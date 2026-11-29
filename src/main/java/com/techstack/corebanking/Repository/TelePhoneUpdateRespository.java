package com.techstack.corebanking.Repository;

import com.techstack.corebanking.dto.TelePhoneRequest;
import com.techstack.corebanking.dto.UpdateNinRequest;
import com.techstack.corebanking.model.TelephoneUpdate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface TelePhoneUpdateRespository extends JpaRepository<TelephoneUpdate,Long> {
    @Modifying
    @Transactional
    @Query(value = "UPDATE sttm_cust_personal SET telephone = :#{#request.telephone}   WHERE customer_no = :#{#request.customer_no}", nativeQuery = true)
    int updateCustomerTelePhoneNative(@Param("request") TelePhoneRequest request);
}
