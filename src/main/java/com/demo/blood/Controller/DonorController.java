package com.demo.blood.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.demo.blood.Entity.Donor;
import com.demo.blood.Service.DonorService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/donors")
public class DonorController {

    @Autowired
    private DonorService service;

    @PostMapping
    public Donor addDonor(@RequestBody Donor donor) {
        return service.saveDonor(donor);
    }

    @GetMapping("/search")
    public List<Donor> searchDonors(
            @RequestParam String bloodGroup,
            @RequestParam String city) {
        return service.searchDonors(bloodGroup, city);
    }
}
