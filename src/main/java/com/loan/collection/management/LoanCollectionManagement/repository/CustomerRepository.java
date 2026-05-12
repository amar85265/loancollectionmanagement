package com.loan.collection.management.LoanCollectionManagement.repository;

import com.loan.collection.management.LoanCollectionManagement.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}

