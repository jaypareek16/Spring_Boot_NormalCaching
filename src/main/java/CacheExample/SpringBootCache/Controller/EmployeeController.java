package CacheExample.SpringBootCache.Controller;


import CacheExample.SpringBootCache.Modal.Employee;
import CacheExample.SpringBootCache.Service.EmpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ResourceBundle;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/emp")
public class EmployeeController {

    private final EmpService ser;

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        Employee emp = ser.getEmployeeByID(id);
        return ResponseEntity.ok(emp);
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Employee>> getAllEmployee(){
        return ResponseEntity.ok(ser.getAllEmployee());
    }

    @PostMapping("/addEmp")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee emp){
        ser.saveEmployee(emp);
        return ResponseEntity.ok(emp);
    }

    @PutMapping("/updateEmployee/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,@RequestBody Employee emp){
        System.out.println("updateEmployee method called!!Y@160034" +
                "");
        ser.updateEmployee(id,emp);
        return ResponseEntity.ok(emp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Employee> deleteEmloyee(@PathVariable Long id){
        Employee emp = ser.deleteEmployee(id);
        return ResponseEntity.ok(emp);
    }
}
