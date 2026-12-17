package kh.edu.istad.restapim2.repository;


import kh.edu.istad.restapim2.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository
        extends JpaRepository<Customer, UUID> {
}
