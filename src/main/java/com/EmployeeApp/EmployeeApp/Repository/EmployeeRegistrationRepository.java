package com.EmployeeApp.EmployeeApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EmployeeApp.EmployeeApp.Models.EmployeeRegistration;


public interface EmployeeRegistrationRepository extends JpaRepository<EmployeeRegistration, Integer>{

}