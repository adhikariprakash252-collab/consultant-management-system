package com.prakash.consultant_management_system.repository;

import com.prakash.consultant_management_system.entity.Consultant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsultantRepository extends JpaRepository<Consultant, Long> {

    Optional<Consultant> findByEmail(String email);

    List<Consultant> findByNameIgnoreCase(String name);

    List<Consultant> findByTechnologyIgnoreCase(String technology);

    Page<Consultant> findByNameIgnoreCase(String name, Pageable pageable);

    Page<Consultant> findByTechnologyIgnoreCase(String technology, Pageable pageable);

    @Query("SELECT c FROM Consultant c WHERE " +
            "LOWER(c.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(c.technology) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Consultant> searchByNameOrTechnologyOrEmail(@Param("searchTerm") String searchTerm, Pageable pageable);

    Page<Consultant> findAll(Pageable pageable);

    long count();
}
