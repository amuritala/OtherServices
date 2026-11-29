package com.techstack.corebanking.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sttm_cust_personal")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TelephoneUpdate {

    @Id
    private String customer_no;
    private String telephone;
}
