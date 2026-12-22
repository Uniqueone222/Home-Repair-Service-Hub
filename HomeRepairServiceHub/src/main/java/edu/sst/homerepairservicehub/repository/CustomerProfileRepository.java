package edu.sst.homerepairservicehub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import edu.sst.homerepairservicehub.model.CustomerProfile;

import java.util.List;
import java.util.Optional;

public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Long> {
    Optional<CustomerProfile> findByEmailIgnoreCase(String email);

    @Query("select distinct cp from CustomerProfile cp join cp.tags tag where lower(tag) = lower(:tag)")
    List<CustomerProfile> findDistinctByTag(@Param("tag") String tag);
}
