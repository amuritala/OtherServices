package com.techstack.corebanking.Controllers;

import com.techstack.corebanking.Repository.*;
import com.techstack.corebanking.dto.*;
import com.techstack.corebanking.model.AccountClass;
import com.techstack.corebanking.model.BranchModel;
import com.techstack.corebanking.model.CustomerCategory;
import com.techstack.corebanking.model.Locations;
import com.techstack.corebanking.service.CustomerService;
import com.techstack.corebanking.service.CustomerSignatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/accountclass")
@RequiredArgsConstructor

public class AccountClassConroller {

    @Autowired
    private  AccountClassRepository accountClassRepository;
    @Autowired
    private CustomerCategoryRespository customercategoryrespository;
    @Autowired
    private LocationRespository locationRespository;

    @Autowired
    private NinRespository ninRespository;

    @Autowired
    private BranchRepository branchrepository;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerSignatureRepository customerRespository;



    @Autowired
    private   CustomerSignatureService customerSignatureServicee;


    @GetMapping("/accountClass")
    public ResponseEntity<List<AccountClass>> getAllAccount() {
        List<AccountClass> accountclass = accountClassRepository.listAccountClassNative();
        return ResponseEntity.ok(accountclass);
    }

    @GetMapping("/customercat")
    public ResponseEntity<List<CustomerCategory>> getAllCustCat() {
        List<CustomerCategory> custcatgory = customercategoryrespository.listCustomerCategory();
        return ResponseEntity.ok(custcatgory);
    }


    @GetMapping("/listlocations")
    public ResponseEntity<List<Locations>> getAllLocations() {
        List<Locations> loc = locationRespository.listLocationsNative();
        return ResponseEntity.ok(loc);
    }

    @PostMapping("/check_nin")
    public NinResponse getNin(@RequestBody NinRequest request) {
        return  customerService.checkNin(request);

    }



    @PostMapping("/updateNin")
    public ResponseEntity<String> updateStatus(@RequestBody UpdateNinRequest request) {

        String response = customerService.updateCustomerNin(request);

        return ResponseEntity.ok(response);
    }


    @PostMapping("/updateTelephone")
    public ResponseEntity<String> updatetelephone(@RequestBody TelePhoneRequest request) {

        String response = customerService.updateCustomerTelePhone(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/InsertMandate")
    public ResponseEntity<?> saveCustomerSignature(
            @RequestBody CustomerSignatureRequest request) {

        String cifSigId =
                customerSignatureServicee.saveCustomerSignature(request);

        return ResponseEntity.ok(
                Map.of(
                        "status", "SUCCESS",
                        "message", "Customer signature and passport image saved successfully",
                        "cifId", request.getCifId(),
                        "cifSigId", cifSigId
                )
        );
    }

    @GetMapping("/branches")
    public ResponseEntity<List<BranchModel>> getAllBranches() {
        List<BranchModel>  branches = branchrepository.listBranchNative() ;
        return ResponseEntity.ok(branches);
    }

}
