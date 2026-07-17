package com.swastik.StreamSelectionSystem.repository;

import com.swastik.StreamSelectionSystem.model.ManagementQuota;
import com.swastik.StreamSelectionSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ManagementKotaRepository extends JpaRepository<ManagementQuota, Long> {
    Optional<ManagementQuota> findByStudent(Student student);
    // (almost similar to) select * from managementQuota where board_id=?
}
