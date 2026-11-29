package com.techstack.corebanking.Repository;

import com.techstack.corebanking.dto.NinRequest;
import com.techstack.corebanking.dto.NinResponse;
import com.techstack.corebanking.dto.UpdateNinRequest;
import com.techstack.corebanking.model.Locations;
import com.techstack.corebanking.model.NinModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NinRespository  extends JpaRepository<NinModel, Long> {

    @Query(value = "select a.unique_id_value ,a.customer_no,a.customer_name1,a.address_line1,a.address_line2 , b.telephone from sttm_customer a ,sttm_cust_personal b where   a.customer_no = b.customer_no and unique_id_value = :#{#request.nin}", nativeQuery = true)
  //  NinResponse listNinById(@Param("nin") String nin);
    NinResponse listNinById(@Param("request") NinRequest request);



}
