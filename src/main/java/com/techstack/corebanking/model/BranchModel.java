package com.techstack.corebanking.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sttm_branch")


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BranchModel {
    @Id
    private String branch_code ;
    private String branch_name;
}
