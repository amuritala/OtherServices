package com.techstack.corebanking.Repository;


import com.techstack.corebanking.model.CustomerCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CustomerCategoryRespository   extends JpaRepository<CustomerCategory, Long> {
    @Query(value = "SELECT CUST_CAT,CUST_CAT_DESC from sttm_customer_cat  where auth_stat='A'", nativeQuery = true)
    List<CustomerCategory> listCustomerCategory();

}
