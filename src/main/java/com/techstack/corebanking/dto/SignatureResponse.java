package com.techstack.corebanking.dto;

public record SignatureResponse(

        String responseCode,

        String responseMessage,

        String cifId,

        String sigId,

        Long sigTitle,

        String fileType,

        int recordsInserted

) {}

