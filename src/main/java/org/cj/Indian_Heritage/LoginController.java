package org.cj.Indian_Heritage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // Adjust for your React dev server
public class LoginController {

    @Autowired
    private DataSource dataSource;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        Map<String, Object> response = new HashMap<>();
        String query = "SELECT * FROM users WHERE (user_name=? OR email=?) AND password=?";

        try (Connection connect = dataSource.getConnection();
             PreparedStatement ps = connect.prepareStatement(query)) {

            ps.setString(1, request.getUsername());
            ps.setString(2, request.getUsername()); // Assuming username can be email or name
            ps.setString(3, request.getPassword());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    response.put("success", true);
                    response.put("message", "Login successful");
                    response.put("user", Map.of(
                        "id", rs.getInt("id"),
                        "username", rs.getString("user_name"),
                        "email", rs.getString("email")
                    ));
                    return ResponseEntity.ok(response);
                } else {
                    response.put("success", false);
                    response.put("message", "Invalid credentials");
                    return ResponseEntity.badRequest().body(response);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Server error");
            return ResponseEntity.internalServerError().body(response);
        }
    }
}

class LoginRequest {
    private String username;
    private String password;

    // Getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}