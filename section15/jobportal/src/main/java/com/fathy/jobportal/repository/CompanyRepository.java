package com.fathy.jobportal.repository;

import com.fathy.jobportal.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository  // Optional
public interface CompanyRepository  extends JpaRepository<Company, Long> {
    // Status which send to param will replace status of query
    @Query("SELECT DISTINCT c FROM Company c  JOIN FETCH c.jobs j WHERE j.status = :status")
    List<Company> findAllWithJobsByStatus(@Param("status") String status);

    // That is for NamedQueries in entity class
    List<Company> fetchCompaniesWithJobsByStatus(@Param("status") String status);


    @Query(value = "SELECT DISTINCT c.* FROM companies c  JOIN jobs j on c.id = j.company_id WHERE j.status = ?1",
    nativeQuery = true)
    List<Company> findAllWithJobsByStatusNative(String status);

    // That is for NamedNativeQueries in entity class
    List<Company> fetchCompaniesWithJobsByStatusNative(String status);

}
