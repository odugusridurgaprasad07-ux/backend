package org.cj.Indian_Heritage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class SignupController {

    @Autowired
    private DataSource dataSource;

    @PostMapping("/signup")
    public ResponseEntity<Map<String, Object>> signup(@RequestBody SignupRequest request) {
        Map<String, Object> response = new HashMap<>();
        String query = "INSERT INTO users (user_name, email, password, role) VALUES (?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, request.getName());
            ps.setString(2, request.getEmail());
            ps.setString(3, request.getPassword());
            ps.setString(4, request.getRole());

            int result = ps.executeUpdate();

            if (result > 0) {
                response.put("success", true);
                response.put("message", "Signup successful");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Signup failed");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Server error");
            return ResponseEntity.internalServerError().body(response);
        }
    }
}

class SignupRequest {
    private String name;
    private String email;
    private String password;
    private String role;

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}