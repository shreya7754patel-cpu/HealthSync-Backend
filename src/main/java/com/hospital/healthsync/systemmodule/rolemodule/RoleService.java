package com.hospital.healthsync.systemmodule.rolemodule;

import com.hospital.healthsync.systemmodule.exception.InvalidRoleException;
import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.rolemodule.dto.request.RoleRequest;
import com.hospital.healthsync.systemmodule.rolemodule.dto.response.RoleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    // CREATE
    public RoleResponse createRole(RoleRequest request) {
        String roleName = request.getRoleName();

        if (!roleName.equalsIgnoreCase("ADMIN") &&
                !roleName.equalsIgnoreCase("DOCTOR") &&
                !roleName.equalsIgnoreCase("PATIENT") &&
                !roleName.equalsIgnoreCase("RECEPTIONIST")) {

            throw new InvalidRoleException(
                    "Only ADMIN, DOCTOR, PATIENT and RECEPTIONIST roles are allowed."
            );
        }

        //request Dto
        RoleEntity role = new RoleEntity();
        role.setRoleName(request.getRoleName());
        role.setDescription(request.getDescription());

        RoleEntity savedRole = roleRepository.save(role);


        //Response dto
        RoleResponse response = new RoleResponse();
        response.setId(savedRole.getId());
        response.setRoleName(savedRole.getRoleName());
        response.setDescription(savedRole.getDescription());

        return response;
    }

    // GET ALL
    public List<RoleResponse> getAllRoles() {

        List<RoleEntity> roles = roleRepository.findAll();

        List<RoleResponse> responseList = new ArrayList<>();

        for (RoleEntity role : roles) {

            RoleResponse response = new RoleResponse();
            response.setId(role.getId());
            response.setRoleName(role.getRoleName());
            response.setDescription(role.getDescription());

            responseList.add(response);
        }

        return responseList;
    }

    // GET BY ID
    public RoleResponse getRoleById(Long id) {

        RoleEntity role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found with id: " + id));

        RoleResponse response = new RoleResponse();
        response.setId(role.getId());
        response.setRoleName(role.getRoleName());
        response.setDescription(role.getDescription());

        return response;
    }

    // UPDATE
    public RoleResponse updateRole(Long id, RoleRequest request) {

        RoleEntity role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found with id: " + id));

        // Request Dto
        role.setRoleName(request.getRoleName());
        role.setDescription(request.getDescription());

        RoleEntity updatedRole = roleRepository.save(role);

        //Response Dto
        RoleResponse response = new RoleResponse();
        response.setId(updatedRole.getId());
        response.setRoleName(updatedRole.getRoleName());
        response.setDescription(updatedRole.getDescription());

        return response;
    }

    // DELETE
    public void deleteRole(Long id) {

        RoleEntity role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Role not found with id: " + id));

        roleRepository.delete(role);
    }
}