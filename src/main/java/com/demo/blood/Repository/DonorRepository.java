package com.demo.blood.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.blood.Entity.Donor;

public interface DonorRepository extends JpaRepository<Donor, Integer> {
    List<Donor> findByBloodGroupAndCity(String bloodGroup, String city);
}
