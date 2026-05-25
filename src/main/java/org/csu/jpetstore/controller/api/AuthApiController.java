package org.csu.jpetstore.controller.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.csu.jpetstore.common.ApiResponse;
import org.csu.jpetstore.domain.Admin;
import org.csu.jpetstore.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "Authentication APIs")
public class AuthApiController {
    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    @Operation(summary = "Admin login")
    public ApiResponse<Map<String, Object>> login(@RequestBody LoginRequest request) {
        Admin admin = adminService.getByUsername(request.getUsername());
        if (admin == null) {
            return ApiResponse.fail(401, "Invalid username or password");
        }
        if (!admin.getPassword().equals(request.getPassword())) {
            return ApiResponse.fail(401, "Invalid username or password");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("username", admin.getUsername());
        data.put("name", admin.getName());
        return ApiResponse.ok("Login successful", data);
    }

    @PostMapping("/register")
    @Operation(summary = "Admin registration")
    public ApiResponse<Admin> register(@RequestBody Admin admin) {
        Admin existing = adminService.getByUsername(admin.getUsername());
        if (existing != null) {
            return ApiResponse.fail(400, "Username already exists");
        }
        adminService.insert(admin);
        return ApiResponse.ok("Registration successful", admin);
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout")
    public ApiResponse<String> logout() {
        return ApiResponse.ok("Logout successful");
    }

    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
