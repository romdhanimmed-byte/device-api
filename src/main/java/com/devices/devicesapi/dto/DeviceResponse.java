package com.devices.devicesapi.dto;

import com.devices.devicesapi.domain.DeviceState;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceResponse {

    @Schema(description = "Unique identifier of the device", example = "1")
    private Long id;

    @Schema(description = "Name of the device", example = "iPhone 15")
    private String name;

    @Schema(description = "Brand of the device", example = "Apple")
    private String brand;

    @Schema(description = "Current state of the device", example = "ACTIVE")
    private DeviceState state;

    @Schema(description = "Timestamp when the device was created", example = "2025-11-25T16:00:00")
    private LocalDateTime creationTime;
}
