package com.hospital.healthsync.systemmodule.rolemodule;

import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import com.hospital.healthsync.systemmodule.rolemodule.dto.request.RoleRequest;
import com.hospital.healthsync.systemmodule.rolemodule.dto.response.RoleResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
@PreAuthorize("hasRole('ADMIN')")
public class RoleController {

    @Autowired
    private RoleService roleService;

    // CREATE
    @PostMapping
    public RoleResponse createRole(@Valid @RequestBody RoleRequest request) {
        return roleService.createRole(request);
    }

    // GET ALL
    @GetMapping
    public List<RoleResponse> getAllRoles() {

        return roleService.getAllRoles();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public RoleResponse getRoleById(@PathVariable Long id) {

        return roleService.getRoleById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public RoleResponse updateRole(@PathVariable Long id,
                                   @Valid @RequestBody RoleRequest request) {
        return roleService.updateRole(id, request);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteRole(@PathVariable Long id) {

        roleService.deleteRole(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Role deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}