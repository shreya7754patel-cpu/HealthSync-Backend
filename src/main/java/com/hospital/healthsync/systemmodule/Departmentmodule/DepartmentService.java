package com.hospital.healthsync.systemmodule.Departmentmodule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;


    //save data
    public DepartmentEntity saveDepartmentEntity(DepartmentEntity department) {
        return departmentRepository.save(department);
    }

    //get all data
    public List<DepartmentEntity> getAllDepartments() {
        return departmentRepository.findAll();

    }
    //get by id
    public DepartmentEntity getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }


    //update
    public DepartmentEntity updateDepartments(Long id ,DepartmentEntity department){

        DepartmentEntity existing = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        existing.setDepartmentName(department.getDepartmentName());
        existing.setDescription(department.getDescription());
        return  departmentRepository.save(existing);
}


    //Delete
    public String deleteDepartments(Long id) {
        departmentRepository.deleteById(id);
        return "Department Deleted Successfully";
    }

}
