package com.techstack.corebanking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignatureDetailRequest {

    private Integer seqNo;
    //private Integer specimenSqNo;

    //private String recordStat;
   // private String fileType;
    private String imgType;

    // Base64 image/signature content
    private String sigText;

//private String status;
}
