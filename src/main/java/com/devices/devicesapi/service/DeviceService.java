
package com.devices.devicesapi.service;

import com.devices.devicesapi.dto.DeviceRequest;
import com.devices.devicesapi.dto.DeviceResponse;
import com.devices.devicesapi.domain.DeviceState;

import java.util.List;

public interface DeviceService {
    DeviceResponse create(DeviceRequest req);
    DeviceResponse get(Long id);
    List<DeviceResponse> getAll();
    List<DeviceResponse> getByBrand(String brand);
    List<DeviceResponse> getByState(DeviceState state);
    DeviceResponse update(Long id, DeviceRequest req, boolean full);
    void delete(Long id);
}
