package com.btvn.bai3.service;

import com.btvn.bai3.entity.RefreshToken;
import com.btvn.bai3.entity.User;
import com.btvn.bai3.repository.RefreshTokenRepository;
import com.btvn.bai3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService {
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Value("${jwt.refreshExpirationMs}")
    private Long refreshTokenDurationMs;

    public RefreshToken createRefreshToken(Long userId, String deviceId) {
        String finalDeviceId = (deviceId != null && !deviceId.isEmpty())
                ? deviceId : UUID.randomUUID().toString();

        refreshTokenRepository.deleteByUserIdAndDeviceId(userId, finalDeviceId);

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(userRepository.findById(userId).get());
        refreshToken.setExpiryDate(Instant.now().plusMillis(refreshTokenDurationMs));
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setDeviceId(finalDeviceId);

        return refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public void deleteByUserIdAndDeviceId(Long userId, String deviceId) {
        refreshTokenRepository.deleteByUserIdAndDeviceId(userId, deviceId);
    }

    @Transactional
    public void deleteAllByUserId(Long userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }

    public void purgeExpiredTokens() {
        refreshTokenRepository.deleteExpiredTokens(Instant.now());
    }
}