package com.techstack.corebanking.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignatureDetail {

    private Integer specimenSeqNo;

    // String signature;

    // CLOB
    private String sigText;

    // BLOB
   // private byte[] signImg;

    private String fileType;

}
