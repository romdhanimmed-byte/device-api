package com.devices.devicesapi.dto;

import com.devices.devicesapi.domain.DeviceState;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceRequest {

    @Schema(description = "Name of the device", example = "iPhone 15")
    private String name;

    @Schema(description = "Brand of the device", example = "Apple")
    private String brand;

    @Schema(description = "Current state of the device", example = "AVAILABLE")
    private DeviceState state;
}
