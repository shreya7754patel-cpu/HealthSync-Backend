package com.hospital.healthsync.systemmodule.Departmentmodule;

import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;


    // Create Department
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<DepartmentEntity> saveDepartment(
            @Valid @RequestBody DepartmentEntity department) {

        DepartmentEntity response =
                departmentService.saveDepartmentEntity(department);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // Get All Departments
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')")
    @GetMapping
    public ResponseEntity<List<DepartmentEntity>> getAllDepartments() {

        List<DepartmentEntity> response =
                departmentService.getAllDepartments();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // Get Department By ID
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')")
    @GetMapping("/{id}")
    public ResponseEntity<DepartmentEntity> getDepartmentById(
            @PathVariable Long id) {

        DepartmentEntity response =
                departmentService.getDepartmentById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // Update Department
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentEntity> updateDepartments(
            @PathVariable Long id,
            @RequestBody DepartmentEntity department) {

        DepartmentEntity response =
                departmentService.updateDepartments(id, department);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }






    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteDepartments(@PathVariable Long id) {

        departmentService.deleteDepartments(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Department deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
