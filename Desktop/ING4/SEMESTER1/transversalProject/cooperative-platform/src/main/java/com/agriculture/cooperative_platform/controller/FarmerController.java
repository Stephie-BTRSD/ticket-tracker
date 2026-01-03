package com.agriculture.cooperative_platform.controller;

import com.agriculture.cooperative_platform.dto.FarmerDto;
import com.agriculture.cooperative_platform.entity.Farmer;
import com.agriculture.cooperative_platform.service.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cooperative/farmers")
@CrossOrigin(origins = "http://localhost:4200")
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    @GetMapping
    public ResponseEntity<List<Farmer>> getAllFarmers() {
        return ResponseEntity.ok(farmerService.getAllFarmers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Farmer> getFarmerById(@PathVariable Long id) {
        return ResponseEntity.ok(farmerService.getFarmerById(id));
    }

    @PostMapping
    public ResponseEntity<Farmer> createFarmer(@RequestBody FarmerDto farmerDto) {
        return ResponseEntity.ok(farmerService.createFarmer(farmerDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Farmer> updateFarmer(@PathVariable Long id,
                                               @RequestBody FarmerDto farmerDto) {
        return ResponseEntity.ok(farmerService.updateFarmer(id, farmerDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFarmer(@PathVariable Long id) {
        farmerService.deleteFarmer(id);
        return ResponseEntity.noContent().build();
    }
}
