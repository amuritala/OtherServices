package com.techstack.corebanking.Controllers;

import com.techstack.corebanking.Repository.*;
import com.techstack.corebanking.dto.NinRequest;
import com.techstack.corebanking.dto.NinResponse;
import com.techstack.corebanking.dto.TelePhoneRequest;
import com.techstack.corebanking.dto.UpdateNinRequest;
import com.techstack.corebanking.model.AccountClass;
import com.techstack.corebanking.model.CustomerCategory;
import com.techstack.corebanking.model.Locations;
import com.techstack.corebanking.model.NinModel;
import com.techstack.corebanking.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accountclass")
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
    private CustomerService customerService;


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


    @PostMapping("/updateTelehone")
    public ResponseEntity<String> updatetelephone(@RequestBody TelePhoneRequest request) {

        String response = customerService.updateCustomerTelePhone(request);

        return ResponseEntity.ok(response);
    }


}
