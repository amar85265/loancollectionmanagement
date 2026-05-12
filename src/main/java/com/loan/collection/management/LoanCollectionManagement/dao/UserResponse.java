package com.loan.collection.management.LoanCollectionManagement.dao;

import com.loan.collection.management.LoanCollectionManagement.model.UserRole;
import com.loan.collection.management.LoanCollectionManagement.model.UserStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class UserResponse {

    private UUID id;

    private UserRole role;

    private String name;

    private String mobile;

    private String email;

    private UserStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}