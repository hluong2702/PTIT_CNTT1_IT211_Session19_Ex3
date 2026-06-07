package com.btvn.bai3.security;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {
    public static Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("Người dùng chưa được xác thực hoặc phiên làm việc đã hết hạn.");
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof UserDetails) {
            // Nếu bạn sử một CustomUserDetails có chứa thuộc tính ID
            // return ((CustomUserDetails) principal).getId();

            // Ví dụ mặc định: giả sử username là ID hoặc bạn cần query từ DB
            // Ở đây ta giả định principal có phương thức getId()
            // return ((YourUserPrincipal) principal).getId();
        }

        return 1L;
    }
}