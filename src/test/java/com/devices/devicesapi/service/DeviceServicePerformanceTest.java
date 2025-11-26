package com.devices.devicesapi.service;

import com.devices.devicesapi.domain.DeviceState;
import com.devices.devicesapi.dto.DeviceRequest;
import com.devices.devicesapi.service.impl.DeviceServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@SpringBootTest
class DeviceServicePerformanceTest {

    @Autowired
    private DeviceServiceImpl deviceService;

    @Test
    void insert5000DevicesConcurrentlyVirtualThreads() throws InterruptedException {
        int numberOfThreads = 5000;
        var executor = Executors.newVirtualThreadPerTaskExecutor();

        var start = System.nanoTime();

        for (int i = 0; i < numberOfThreads; i++) {
            executor.submit(() -> {
                DeviceRequest req = new DeviceRequest(
                        "Device-" + ThreadLocalRandom.current().nextInt(100000),
                        "Brand-" + ThreadLocalRandom.current().nextInt(100),
                        DeviceState.AVAILABLE
                );
                deviceService.create(req);
            });
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.MINUTES);

        var duration = Duration.ofNanos(System.nanoTime() - start);
        System.out.println("[Virtual Threads] Inserted " + numberOfThreads + " devices in " + duration.toMillis() + " ms");
    }

    @Test
    void insert5000DevicesConcurrentlyFixedThreadPool() throws InterruptedException {
        int numberOfThreads = 5000;
        int poolSize = 50;
        var executor = Executors.newFixedThreadPool(poolSize);

        var start = System.nanoTime();

        for (int i = 0; i < numberOfThreads; i++) {
            executor.submit(() -> {
                DeviceRequest req = new DeviceRequest(
                        "Device-" + ThreadLocalRandom.current().nextInt(100000),
                        "Brand-" + ThreadLocalRandom.current().nextInt(100),
                        DeviceState.AVAILABLE
                );
                deviceService.create(req);
            });
        }

        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.MINUTES);

        var duration = Duration.ofNanos(System.nanoTime() - start);
        System.out.println("[Fixed Thread Pool] Inserted " + numberOfThreads + " devices in " + duration.toMillis() + " ms");
    }
}
