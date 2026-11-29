package com.techstack.corebanking.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sttm_customer")

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NinModel {
    @Id
    private String unique_id_value;
    private String customer_no ;
    private String customer_name1;
    private String  address_line1;
    private String address_line2;
   private String telephone;
}
