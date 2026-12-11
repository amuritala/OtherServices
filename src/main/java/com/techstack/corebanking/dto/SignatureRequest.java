package com.techstack.corebanking.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record SignatureRequest(

        @NotBlank
        String cifId,

        @NotBlank
        String sigId,

        @NotBlank
        String brn,

        @NotBlank
        String sigName,

        String replToAcc,


        List<@Valid ImageRequest> images

) {

    public record ImageRequest(

            @NotBlank
            String imgType,

            @NotBlank
            String sigText

    ) {}
}
