package com.devices.devicesapi.service;

import com.devices.devicesapi.domain.Device;
import com.devices.devicesapi.domain.DeviceState;
import com.devices.devicesapi.dto.DeviceRequest;
import com.devices.devicesapi.dto.DeviceResponse;
import com.devices.devicesapi.exception.DeviceNotFoundException;
import com.devices.devicesapi.exception.InvalidDeviceStateException;
import com.devices.devicesapi.repository.DeviceRepository;
import com.devices.devicesapi.service.impl.DeviceServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeviceServiceImplTest {

    private DeviceRepository repo;
    private DeviceServiceImpl service;

    @BeforeEach
    void setup() {
        repo = mock(DeviceRepository.class);
        service = new DeviceServiceImpl(repo);
    }

    @Test
    void createDevice_success() {
        var req = DeviceRequest.builder()
                .name("TestDevice")
                .brand("TestBrand")
                .state(DeviceState.AVAILABLE)
                .build();

        var savedDevice = Device.builder()
                .id(1L)
                .name("TestDevice")
                .brand("TestBrand")
                .state(DeviceState.AVAILABLE)
                .build();

        when(repo.save(any(Device.class))).thenReturn(savedDevice);

        DeviceResponse response = service.create(req);

        assertNotNull(response.getId());
        assertEquals("TestDevice", response.getName());
        assertEquals(DeviceState.AVAILABLE, response.getState());
    }

    @Test
    void getDevice_success() {
        var device = Device.builder()
                .id(1L)
                .name("Device1")
                .brand("Brand1")
                .state(DeviceState.AVAILABLE)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(device));

        DeviceResponse response = service.get(1L);
        assertEquals("Device1", response.getName());
    }

    @Test
    void getDevice_notFound_throwsException() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(DeviceNotFoundException.class, () -> service.get(99L));
    }

    @Test
    void getAllDevices_success() {
        when(repo.findAll()).thenReturn(List.of(
                Device.builder().name("D1").brand("B1").state(DeviceState.AVAILABLE).build(),
                Device.builder().name("D2").brand("B2").state(DeviceState.IN_USE).build()
        ));

        List<DeviceResponse> all = service.getAll();
        assertEquals(2, all.size());
    }

    @Test
    void getByBrand_success() {
        when(repo.findByBrandIgnoreCase("Brand1")).thenReturn(List.of(
                Device.builder().id(1L).name("D1").brand("Brand1").state(DeviceState.AVAILABLE).build()
        ));

        var result = service.getByBrand("Brand1");
        assertEquals(1, result.size());
        assertEquals("Brand1", result.get(0).getBrand());
    }

    @Test
    void getByState_success() {
        when(repo.findByState(DeviceState.AVAILABLE)).thenReturn(List.of(
                Device.builder().id(1L).name("D1").brand("B1").state(DeviceState.AVAILABLE).build()
        ));

        var result = service.getByState(DeviceState.AVAILABLE);
        assertEquals(1, result.size());
        assertEquals(DeviceState.AVAILABLE, result.get(0).getState());
    }

    @Test
    void updateDevice_partial_success() {
        var device = Device.builder().id(1L).name("OldName").brand("OldBrand").state(DeviceState.AVAILABLE).build();
        when(repo.findById(1L)).thenReturn(Optional.of(device));
        when(repo.save(any(Device.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var req = DeviceRequest.builder().name("NewName").build();
        var response = service.update(1L, req, false);

        assertEquals("NewName", response.getName());
        assertEquals("OldBrand", response.getBrand());
    }

    @Test
    void updateDevice_inUse_throwsException() {
        var device = Device.builder().id(1L).name("Old").brand("OldBrand").state(DeviceState.IN_USE).build();
        when(repo.findById(1L)).thenReturn(Optional.of(device));

        var req = DeviceRequest.builder().name("NewName").build();
        assertThrows(InvalidDeviceStateException.class, () -> service.update(1L, req, false));
    }

    @Test
    void deleteDevice_success() {
        var device = Device.builder().id(1L).name("D1").brand("B1").state(DeviceState.AVAILABLE).build();
        when(repo.findById(1L)).thenReturn(Optional.of(device));

        service.delete(1L);
        verify(repo, times(1)).delete(device);
    }

    @Test
    void deleteDevice_inUse_throwsException() {
        var device = Device.builder().id(1L).name("D1").brand("B1").state(DeviceState.IN_USE).build();
        when(repo.findById(1L)).thenReturn(Optional.of(device));

        assertThrows(InvalidDeviceStateException.class, () -> service.delete(1L));
    }
}
