package com.agriculture.cooperative_platform.service;


import com.agriculture.cooperative_platform.dto.FarmerDto;
import com.agriculture.cooperative_platform.entity.Cooperative;
import com.agriculture.cooperative_platform.entity.Farmer;
import com.agriculture.cooperative_platform.entity.User;
import com.agriculture.cooperative_platform.entity.UserRole;
import com.agriculture.cooperative_platform.repository.CooperativeRepository;
import com.agriculture.cooperative_platform.repository.FarmerRepository;
import com.agriculture.cooperative_platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FarmerService {

    @Autowired
    private FarmerRepository farmerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CooperativeRepository cooperativeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Farmer> getAllFarmers() {
        return farmerRepository.findAll();
    }

    public Farmer getFarmerById(Long id) {
        return farmerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Farmer not found"));
    }

    public Farmer createFarmer(FarmerDto dto) {
        // Create user account
        User user = new User();
        user.setUsername(dto.getPhoneNumber()); // Using phone as username
        user.setPassword(passwordEncoder.encode("default123")); // Default password
        user.setEmail(dto.getPhoneNumber() + "@farmer.local");
        user.setRole(UserRole.FARMER);
        user = userRepository.save(user);

        // Create farmer
        Farmer farmer = new Farmer();
        farmer.setUser(user);
        farmer.setFullName(dto.getFullName());
        farmer.setPhoneNumber(dto.getPhoneNumber());
        farmer.setQrCode(UUID.randomUUID().toString());
        farmer.setLocation(dto.getLocation());
        farmer.setLanguage(dto.getLanguage());

        if (dto.getCooperativeId() != null) {
            Cooperative cooperative = cooperativeRepository.findById(dto.getCooperativeId())
                    .orElseThrow(() -> new RuntimeException("Cooperative not found"));
            farmer.setCooperative(cooperative);
        }

        return farmerRepository.save(farmer);
    }

    public Farmer updateFarmer(Long id, FarmerDto dto) {
        Farmer farmer = getFarmerById(id);
        farmer.setFullName(dto.getFullName());
        farmer.setPhoneNumber(dto.getPhoneNumber());
        farmer.setLocation(dto.getLocation());
        farmer.setLanguage(dto.getLanguage());

        if (dto.getCooperativeId() != null) {
            Cooperative cooperative = cooperativeRepository.findById(dto.getCooperativeId())
                    .orElseThrow(() -> new RuntimeException("Cooperative not found"));
            farmer.setCooperative(cooperative);
        }

        return farmerRepository.save(farmer);
    }

    public void deleteFarmer(Long id) {
        Farmer farmer = getFarmerById(id);
        // Also delete associated user
        userRepository.delete(farmer.getUser());
        farmerRepository.delete(farmer);
    }
}
