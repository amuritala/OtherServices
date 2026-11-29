package com.techstack.corebanking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sttm_account_class")

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountClass {
    @Id
    private String account_class;
    private String description;
}
