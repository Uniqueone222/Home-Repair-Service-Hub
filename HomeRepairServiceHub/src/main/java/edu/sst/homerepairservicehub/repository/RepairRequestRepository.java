package edu.sst.homerepairservicehub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.sst.homerepairservicehub.model.RepairRequest;

import java.util.List;

public interface RepairRequestRepository extends JpaRepository<RepairRequest, Long> {
    @Query("select distinct rr from RepairRequest rr join rr.tags tag where lower(tag) = lower(:tag)")
    List<RepairRequest> findDistinctByTag(@Param("tag") String tag);

    List<RepairRequest> findByOwner_Id(Long ownerId);
}
