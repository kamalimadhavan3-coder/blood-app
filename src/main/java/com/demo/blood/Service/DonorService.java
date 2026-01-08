package com.demo.blood.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.demo.blood.Entity.Donor;
import com.demo.blood.Repository.DonorRepository;

@Service
public class DonorService {

    @Autowired
    private DonorRepository repo;

    public Donor saveDonor(Donor donor) {
        return repo.save(donor);
    }

    public List<Donor> searchDonors(String bloodGroup, String city) {
        return repo.findByBloodGroupAndCity(bloodGroup, city);
    }
}
