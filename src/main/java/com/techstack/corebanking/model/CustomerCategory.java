package com.techstack.corebanking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "sttm_customer_cat")

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerCategory {

    @Id
    private String cust_cat;
    private String cust_cat_desc ;


}
