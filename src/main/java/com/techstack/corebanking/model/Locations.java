package com.techstack.corebanking.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sttm_location")

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Locations {
    @Id
   private String loc_code ;
   private String  description;
}
