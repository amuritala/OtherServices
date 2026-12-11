package com.techstack.corebanking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerSignatureRequest {

    private String cifId;

    private String branch;

    private String cifSigName;

    // Multiple customer signatures
    private List<SignatureDetail> signatures;

    // Already Base64 encoded passport image (CLOB)
   // private String passportImage;

    // Passport image extension
//private String passportFileType;

    // Customer account details
    private List<AccountSignature> accounts;

}
