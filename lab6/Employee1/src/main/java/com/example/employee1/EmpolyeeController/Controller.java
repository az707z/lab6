package com.example.employee1.EmpolyeeController;


import com.example.employee1.Api.ApiResponse;
import com.example.employee1.model.Employee;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class Controller {

    ArrayList<Employee> emp = new ArrayList<>();


    @GetMapping("/get")
    public ResponseEntity<?> getEmployee() {
        return ResponseEntity.status(200).body(emp);

    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid Employee employee, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        emp.add(employee);
        return ResponseEntity.status(200).body(new ApiResponse("The employee added successfully."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable String id, @RequestBody @Valid Employee employee, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        for (int i = 0; i < emp.size(); i++) {

            if (emp.get(i).getId().equals(id)) {

                employee.setId(id);
                employee.setOnLeave(emp.get(i).isOnLeave());
                emp.set(i, employee);

                return ResponseEntity.status(200).body(new ApiResponse("The employee updated successfully."));
            }
        }

        return ResponseEntity.status(400).body("Employee not found");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {

        for (int i = 0; i < emp.size(); i++) {

            if (emp.get(i).getId().equals(id)) {

                emp.remove(i);

                return ResponseEntity.status(200).body(new ApiResponse("The employee deleted successfully."));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }


    @GetMapping("/get/{position}")
    public ResponseEntity<?> searchByPosition(@PathVariable String position) {

        if (!position.equals("supervisor") && !position.equals("coordinator")) {

            return ResponseEntity.status(400).body(new ApiResponse("Invalid position"));
        }

        ArrayList<Employee> result = new ArrayList<>();

        for (Employee employee : emp) {

            if (employee.getPosition().equals(position)) {
                result.add(employee);
            }
        }

        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/get/{min}/{max}")
    public ResponseEntity<?> getByAge(@PathVariable int min, @PathVariable int max) {

        if (min < 25 || min > max) {
            return ResponseEntity.status(400).body(new ApiResponse("Error age range"));
        }

        ArrayList<Employee> res = new ArrayList<>();

        for (Employee empl : emp) {

            if (empl.getAge() >= min) {
                res.add(empl);
            }
        }

        return ResponseEntity.status(200).body(res);
    }

    @PutMapping("/apply/{id}")
    public ResponseEntity<?> applyLeave(@PathVariable String id) {

        for (Employee empl : emp) {

            if (empl.getId().equals(id)) {

                if (empl.isOnLeave()) {
                    return ResponseEntity.status(400).body(new ApiResponse("Employee already on leave"));
                }

                if (empl.getAnnualLeave() == 0) {
                    return ResponseEntity.status(400).body(new ApiResponse("No annual leave remaining"));
                }

                empl.setOnLeave(true);
                empl.setAnnualLeave(empl.getAnnualLeave() - 1);

                return ResponseEntity.status(200).body(new ApiResponse("The Lever approved."));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

        @GetMapping("/get/leave")
    public ResponseEntity<?> getNoLeave() {

        ArrayList<Employee> annual = new ArrayList<>();

        for (Employee employee : emp) {

            if (employee.getAnnualLeave() == 0) {
                annual.add(employee);
            }
        }

        return ResponseEntity.status(200).body(annual);
    }


    @PutMapping("/promote/{id}/{position}")
    public ResponseEntity<?> promoteEmployee(@PathVariable String id, @PathVariable String position) {

        if (!position.equals("supervisor")) {
            return ResponseEntity.status(400).body(new ApiResponse("Requester is not supervisor"));
        }

        for (Employee empl : emp) {

            if (empl.getId().equals(id)) {

                if (empl.getAge() < 30 || empl.isOnLeave()) {
                    return ResponseEntity.status(400).body(new ApiResponse("Employee cannot be promoted"));
                }

                empl.setPosition("supervisor");

                return ResponseEntity.status(200).body(new ApiResponse("Employee promoted"));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }    }

