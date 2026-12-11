package com.techstack.corebanking.Repository;

import com.techstack.corebanking.model.AccountClass;
import com.techstack.corebanking.model.BranchModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BranchRepository  extends JpaRepository<BranchModel, Long> {

    @Query(value = "select branch_code,branch_name  from sttm_branch where AUTH_STAT = 'A'", nativeQuery = true)
    List<BranchModel> listBranchNative();


}
