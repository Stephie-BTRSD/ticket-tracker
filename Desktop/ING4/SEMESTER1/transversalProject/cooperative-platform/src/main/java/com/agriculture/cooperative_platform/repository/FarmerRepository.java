package com.agriculture.cooperative_platform.repository;

import com.agriculture.cooperative_platform.entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    List<Farmer> findByCooperativeId(Long cooperativeId);
    Farmer findByQrCode(String qrCode);
}