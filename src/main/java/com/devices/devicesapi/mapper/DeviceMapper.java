
package com.devices.devicesapi.mapper;

import com.devices.devicesapi.domain.DeviceState;
import com.devices.devicesapi.domain.Device;
import com.devices.devicesapi.dto.DeviceRequest;
import com.devices.devicesapi.dto.DeviceResponse;

public class DeviceMapper {

    public static Device toEntity(DeviceRequest req) {
        Device d = new Device();
        d.setName(req.getName());
        d.setBrand(req.getBrand());
        d.setState(req.getState() != null ? req.getState() : DeviceState.AVAILABLE);
        return d;
    }

    public static DeviceResponse toResponse(Device d) {
        return new DeviceResponse(d.getId(), d.getName(), d.getBrand(), d.getState(), d.getCreationTime());
    }
}
