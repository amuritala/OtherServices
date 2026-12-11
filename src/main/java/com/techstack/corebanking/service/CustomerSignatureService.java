package com.techstack.corebanking.service;


import com.techstack.corebanking.dto.AccountSignature;
import com.techstack.corebanking.Repository.CustomerSignatureRepository;
import com.techstack.corebanking.dto.CustomerSignatureRequest;
import com.techstack.corebanking.dto.SignatureDetail;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class CustomerSignatureService {

    private final CustomerSignatureRepository repository;

    public CustomerSignatureService(
            CustomerSignatureRepository repository) {

        this.repository = repository;
    }

    @Transactional(rollbackFor = Exception.class)
    public String saveCustomerSignature(
            CustomerSignatureRequest request) {

        String cifId = request.getCifId();

        // 1. Generate CIF_SIG_ID
      //  String cifSigId = repository.generateCifSigId();

        // 2. Generate CIF_SIG_TITLE
        String name = request.getCifSigName()
                .trim()
                .toUpperCase(Locale.ROOT);

        String firstFourLetters =
                name.substring(0, Math.min(4, name.length()));

        String cifSigTitle = cifId + firstFourLetters;

        // 3. Generate FILE_TYPE
        // Format: CIF_SIG_TITLE_CIF_ID.jpg
        String fileType =
                cifSigTitle + "_" + cifId + ".jpg";

        // 4. Insert master record
        repository.insertMaster(
                cifId,
                cifId,
                request.getBranch(),
                request.getCifSigName(),
                cifSigTitle
        );

        // 5. Get next SPECIMEN_NO
        int specimenNo =
                repository.getNextSpecimenNo();

        // 6. Insert multiple signature details
        if (request.getSignatures() != null) {

            for (int i = 0;
                 i < request.getSignatures().size();
                 i++) {

                SignatureDetail detail =
                        request.getSignatures().get(i);

                int specimenSeqNo =
                        detail.getSpecimenSeqNo() != null
                                ? detail.getSpecimenSeqNo()
                                : i + 1;

                repository.insertSignatureDetail(
                        cifId,
                        cifId,
                        specimenNo + i,
                        specimenSeqNo,
                       // detail.getSignature(),
                        detail.getSigText(),
                      //  detail.getSignImg(),
                        fileType
                );
            }
        }

        // 7. Insert passport photograph
        // IMAGE_TEXT is a CLOB String.
        // Base64 is already encoded, so no conversion is required.
       // if (request.getPassportImage() != null
             //   && !request.getPassportImage().isBlank()) {

            int imageSeqNo =
                    repository.getNextImageSeqNo();

            repository.insertCustomerImage(
                    cifId,
                    imageSeqNo,
                    cifId,
                    1,
                    fileType,
                    request.getSignatures().get(0).getSigText()
            );
     //   }

        // 8. Insert account signature records
        if (request.getAccounts() != null) {

            for (AccountSignature account :
                    request.getAccounts()) {

                repository.insertAccountSignature(
                        account.getBranch(),
                        account.getAccNo(),
                        cifId,
                        account.getSigMsg(),
                        account.getSigType(),
                        //account.getApprovalLimit(),
                        account.getSoloSufficient(),
                       // account.getRecordStat(),
                        request.getCifSigName()
                );
            }
        }

        return cifId;
    }
}