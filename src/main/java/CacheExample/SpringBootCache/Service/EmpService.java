package CacheExample.SpringBootCache.Service;

import CacheExample.SpringBootCache.Modal.Employee;
import CacheExample.SpringBootCache.Repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpService {

    private final EmployeeRepo repo;

    @Cacheable(cacheNames = "employee",key = "#Id")
    public Employee getEmployeeByID(Long Id){
        Employee emp = repo.findById(Id).orElse(null);
        if (emp==null){
            throw new RuntimeException("Employee with given id does not exist");
        }
        return emp;
    }

    public List<Employee> getAllEmployee(){
        return repo.findAll();
    }


    public Employee saveEmployee(Employee emp){
        System.out.println("Saving employee with emp id : " + emp.getEmp_id());
        return repo.save(emp);
    }


    @CachePut(cacheNames = "employee",key = "#id")
    public Employee updateEmployee(Long id,Employee emp){
        Employee emp1 = repo.findById(id).orElse(null);
        if (emp1==null){
            throw new RuntimeException("Employee does not exists");
        }
        emp1.setName(emp.getName());
        emp1.setEmail(emp.getEmail());
        return repo.save(emp1);
    }

    @CacheEvict(cacheNames = "employee",key="#id")
    public Employee deleteEmployee(Long id){
        Employee emp = repo.findById(id).orElse(null);
        if (emp==null){
            throw new RuntimeException("Employee with given id does not exist");
        }
        repo.delete(emp);
        return emp;
    }

}
