package com.lado.htpProject.repositories;

import com.lado.htpProject.entities.Employee;
import com.lado.htpProject.summary.EmployeeSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // ეს მეთოდი დააბრუნებს მხოლოდ საჭირო ველებს
    List<EmployeeSummary> findAllBy();
}