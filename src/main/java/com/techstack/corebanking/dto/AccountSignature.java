package com.techstack.corebanking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountSignature {
    private String branch;

    private String accNo;

    private String sigMsg;

    private String sigType;

    private BigDecimal approvalLimit;

    private String soloSufficient;

    private String recordStat;
}
