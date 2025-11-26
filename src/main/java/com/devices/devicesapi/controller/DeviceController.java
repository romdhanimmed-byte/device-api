package com.devices.devicesapi.controller;

import com.devices.devicesapi.domain.DeviceState;
import com.devices.devicesapi.dto.DeviceRequest;
import com.devices.devicesapi.dto.DeviceResponse;
import com.devices.devicesapi.service.DeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/devices")
@Tag(name = "Devices API", description = "Operations related to device management")
public class DeviceController {

    private final DeviceService service;

    public DeviceController(DeviceService service) {
        this.service = service;
    }

    @Operation(summary = "Create a new device", description = "Creates a new device with the provided details")
    @PostMapping("/create")
    public ResponseEntity<DeviceResponse> create(
            @Parameter(description = "Device details to create", required = true)
            @RequestBody DeviceRequest req) {
        DeviceResponse res = service.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @Operation(summary = "Get a device by ID", description = "Retrieve a device by its unique identifier")
    @GetMapping("/by-id/{id}")
    public DeviceResponse get(
            @Parameter(description = "ID of the device to retrieve", required = true)
            @PathVariable("id") Long id) {
        return service.get(id);
    }

    @Operation(summary = "Get all devices", description = "Retrieve a list of all devices")
    @GetMapping("/all")
    public List<DeviceResponse> getAll() {
        return service.getAll();
    }

    @Operation(summary = "Get devices by brand", description = "Retrieve a list of devices filtered by brand")
    @GetMapping("/by-brand/{brand}")
    public List<DeviceResponse> getByBrand(
            @Parameter(description = "Brand name to filter devices", required = true)
            @PathVariable("brand") String brand) {
        return service.getByBrand(brand);
    }

    @Operation(summary = "Get devices by state", description = "Retrieve devices filtered by state (AVAILABLE, IN_USE, etc.)")
    @GetMapping("/by-state/{state}")
    public List<DeviceResponse> getByState(
            @Parameter(description = "State to filter devices", required = true)
            @PathVariable("state") DeviceState state) {
        return service.getByState(state);
    }

    @Operation(summary = "Partially update a device", description = "Update specific fields of a device")
    @PatchMapping("/update-partial/{id}")
    public DeviceResponse patch(
            @Parameter(description = "ID of the device to update", required = true)
            @PathVariable("id") Long id,
            @Parameter(description = "Device fields to update", required = true)
            @RequestBody DeviceRequest req) {
        return service.update(id, req, false);
    }

    @Operation(summary = "Fully update a device", description = "Replace all fields of a device with new values")
    @PutMapping("/update-full/{id}")
    public DeviceResponse put(
            @Parameter(description = "ID of the device to update", required = true)
            @PathVariable("id") Long id,
            @Parameter(description = "New device details", required = true)
            @RequestBody DeviceRequest req) {
        return service.update(id, req, true);
    }

    @Operation(summary = "Delete a device", description = "Delete a device from the system by its ID")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID of the device to delete", required = true)
            @PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
