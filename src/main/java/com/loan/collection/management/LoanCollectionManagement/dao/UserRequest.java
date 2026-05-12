package com.loan.collection.management.LoanCollectionManagement.dao;

import com.loan.collection.management.LoanCollectionManagement.model.UserRole;
import com.loan.collection.management.LoanCollectionManagement.model.UserStatus;
import lombok.Data;

@Data
public class UserRequest {

    private UserRole role;

    private String name;

    private String mobile;

    private String email;

    private String passwordHash;

    private UserStatus status;
}