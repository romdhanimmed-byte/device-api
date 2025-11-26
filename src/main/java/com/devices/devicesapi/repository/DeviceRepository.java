
package com.devices.devicesapi.repository;

import com.devices.devicesapi.domain.Device;
import com.devices.devicesapi.domain.DeviceState;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    List<Device> findByBrandIgnoreCase(String brand);
    List<Device> findByState(DeviceState state);
}
