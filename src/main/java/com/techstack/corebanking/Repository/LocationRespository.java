package com.techstack.corebanking.Repository;



import com.techstack.corebanking.model.Locations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LocationRespository  extends JpaRepository<Locations, Long> {

    @Query(value = "select loc_code , description from sttm_location where auth_stat='A'", nativeQuery = true)
    List<Locations> listLocationsNative();

}
