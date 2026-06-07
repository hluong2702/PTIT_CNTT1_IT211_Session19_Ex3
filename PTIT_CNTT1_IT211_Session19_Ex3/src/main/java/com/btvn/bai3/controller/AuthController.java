package com.btvn.bai3.controller;

import com.btvn.bai3.dto.LogoutRequest;
import com.btvn.bai3.entity.User;
import com.btvn.bai3.repository.RefreshTokenRepository;
import com.btvn.bai3.security.SecurityUtils;
import com.btvn.bai3.service.RefreshTokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private RefreshTokenService refreshTokenService;
    
    @PostMapping("/logout")
    public ResponseEntity<?> logoutUser(@Valid @RequestBody LogoutRequest request) {
        Long currentUserId = SecurityUtils.getCurrentUserId();
        refreshTokenService.deleteByUserIdAndDeviceId(currentUserId, request.getDeviceId());
        return ResponseEntity.ok("Đã đăng xuất khỏi thiết bị.");
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<?> logoutAllDevices() {
        Long currentUserId = SecurityUtils.getCurrentUserId();
        refreshTokenService.deleteAllByUserId(currentUserId);
        return ResponseEntity.ok("Đã đăng xuất khỏi toàn bộ các thiết bị đang hoạt động.");
    }
}