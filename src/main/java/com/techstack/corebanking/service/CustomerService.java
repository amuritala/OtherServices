package com.techstack.corebanking.service;

import com.techstack.corebanking.Repository.NinRespository;
import com.techstack.corebanking.Repository.NinUpdateRespository;
import com.techstack.corebanking.Repository.TelePhoneUpdateRespository;
import com.techstack.corebanking.dto.NinRequest;
import com.techstack.corebanking.dto.NinResponse;
import com.techstack.corebanking.dto.TelePhoneRequest;
import com.techstack.corebanking.dto.UpdateNinRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CustomerService {
    @Autowired
    private  NinUpdateRespository ninupdateRespository;


    @Autowired
    private NinRespository ninRespository;


    @Autowired
    private TelePhoneUpdateRespository telephonerespository;

    public String updateCustomerNin(@RequestBody UpdateNinRequest request) {

        int updatedRows = ninupdateRespository.updateCustomerNinNative(request);

        if (updatedRows > 0) {
            return "Nin status updated successfully";
        }

        return "Nin record not found";
    }


    public NinResponse checkNin (@RequestBody NinRequest request) {

        return ninRespository.listNinById(request);

    }


    public String updateCustomerTelePhone(@RequestBody TelePhoneRequest request) {

        int updatedRows = telephonerespository.updateCustomerTelePhoneNative(request);

        if (updatedRows > 0) {
            return "Telephone Number  updated successfully";
        }

        return "Telephone record not found";
    }





}
