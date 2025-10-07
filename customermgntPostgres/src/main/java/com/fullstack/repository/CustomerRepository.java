package com.fullstack.repository;

import com.fullstack.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

    Customer findByCustEmailIdAndCustPassword(String custEmailId,String custPassword);

    List<Customer> findByCustName(String custName);




}
