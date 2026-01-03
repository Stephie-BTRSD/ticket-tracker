package com.agriculture.cooperative_platform.repository;

import com.agriculture.cooperative_platform.entity.Cooperative;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CooperativeRepository extends JpaRepository<Cooperative, Long> {
    Cooperative findByUserId(Long userId);
}
