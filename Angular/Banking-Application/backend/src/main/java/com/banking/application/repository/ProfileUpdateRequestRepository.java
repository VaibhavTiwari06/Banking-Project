package com.banking.application.repository;

import com.banking.application.entity.ProfileUpdateRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProfileUpdateRequestRepository extends JpaRepository<ProfileUpdateRequest, Long> {
    List<ProfileUpdateRequest> findByStatus(String status);
    List<ProfileUpdateRequest> findByUserId(Long userId);
}
