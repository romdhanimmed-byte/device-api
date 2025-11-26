
package com.devices.devicesapi.exception;

public class DeviceNotFoundException extends RuntimeException {
    public DeviceNotFoundException(Long id) {
        super("Device not found: " + id);
    }
}
