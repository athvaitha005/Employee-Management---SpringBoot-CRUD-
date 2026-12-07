package org.example.employeemanagementspringcrud.Repository;
import org.example.employeemanagementspringcrud.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
