package com.techstack.corebanking.Repository;

import com.techstack.corebanking.dto.UpdateNinRequest;
import com.techstack.corebanking.model.NinModel;
import com.techstack.corebanking.model.NinUpdateModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

public interface NinUpdateRespository  extends JpaRepository<NinUpdateModel, Long> {

     @Modifying
     @Transactional
     @Query(value = "UPDATE sttm_customer SET unique_id_value = :#{#request.unique_id_value}   WHERE customer_no = :#{#request.customer_no}", nativeQuery = true)
    // int updateCustomerNinNative(@RequestBody UpdateNinRequest request);
     int updateCustomerNinNative(@Param("request") UpdateNinRequest request);


}
