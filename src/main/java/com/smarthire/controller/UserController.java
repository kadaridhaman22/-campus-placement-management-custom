package com.smarthire.controller;
import com.smarthire.dto.ApiResponse;
import com.smarthire.entity.User;
import com.smarthire.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<User>> getProfile(
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.getProfile(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Profile fetched", user));
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<User>> updateProfile(
            @RequestBody User updatedUser,
            @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.updateProfile(userDetails.getUsername(), updatedUser);
        return ResponseEntity.ok(ApiResponse.success("Profile updated successfully!", user));
    }
}
