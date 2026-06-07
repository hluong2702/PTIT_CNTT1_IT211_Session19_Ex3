package com.btvn.bai3.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoutRequest {

    @NotBlank(message = "DeviceId không được để trống")
    private String deviceId;

    public LogoutRequest() {
    }

    public LogoutRequest(String deviceId) {
        this.deviceId = deviceId;
    }
}