package CacheExample.SpringBootCache.Repository;

import CacheExample.SpringBootCache.Modal.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,Long> {
}
