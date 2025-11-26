package com.devices.devicesapi.service.impl;

import com.devices.devicesapi.domain.Device;
import com.devices.devicesapi.domain.DeviceState;
import com.devices.devicesapi.dto.DeviceRequest;
import com.devices.devicesapi.dto.DeviceResponse;
import com.devices.devicesapi.exception.DeviceNotFoundException;
import com.devices.devicesapi.exception.InvalidDeviceStateException;
import com.devices.devicesapi.mapper.DeviceMapper;
import com.devices.devicesapi.repository.DeviceRepository;
import com.devices.devicesapi.service.DeviceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository repo;

    public DeviceServiceImpl(final DeviceRepository repo) {
        this.repo = Objects.requireNonNull(repo, "DeviceRepository must not be null");
    }

    @Override
    public DeviceResponse create(final DeviceRequest req) {
        Objects.requireNonNull(req, "DeviceRequest must not be null");
        var device = DeviceMapper.toEntity(req);
        var saved = repo.save(device);
        return DeviceMapper.toResponse(saved);
    }

    @Override
    public DeviceResponse get(final Long id) {
        var device = findByIdOrThrow(id);
        return DeviceMapper.toResponse(device);
    }

    @Override
    public List<DeviceResponse> getAll() {
        return repo.findAll().stream()
                .map(DeviceMapper::toResponse)
                .toList();
    }

    @Override
    public List<DeviceResponse> getByBrand(final String brand) {
        Objects.requireNonNull(brand, "Brand must not be null");
        return repo.findByBrandIgnoreCase(brand).stream()
                .map(DeviceMapper::toResponse)
                .toList();
    }

    @Override
    public List<DeviceResponse> getByState(final DeviceState state) {
        Objects.requireNonNull(state, "DeviceState must not be null");
        return repo.findByState(state).stream()
                .map(DeviceMapper::toResponse)
                .toList();
    }

    @Override
    public DeviceResponse update(final Long id, final DeviceRequest req, final boolean full) {
        Objects.requireNonNull(id, "Device id must not be null");
        Objects.requireNonNull(req, "DeviceRequest must not be null");

        var device = findByIdOrThrow(id);
        validateUpdate(device, req);

        if (full || req.getName() != null) device.setName(req.getName());
        if (full || req.getBrand() != null) device.setBrand(req.getBrand());
        if (req.getState() != null) device.setState(req.getState());

        var updated = repo.save(device);
        return DeviceMapper.toResponse(updated);
    }

    @Override
    public void delete(final Long id) {
        Objects.requireNonNull(id, "Device id must not be null");
        var device = findByIdOrThrow(id);
        if (device.getState() == DeviceState.IN_USE)
            throw new InvalidDeviceStateException("In-use devices cannot be deleted");
        repo.delete(device);
    }

    private Device findByIdOrThrow(final Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException(id));
    }

    private void validateUpdate(final Device device, final DeviceRequest req) {
        if (device.getState() == DeviceState.IN_USE &&
                (req.getName() != null || req.getBrand() != null)) {
            throw new InvalidDeviceStateException("Name and brand cannot be updated while device is IN_USE");
        }
    }
}
