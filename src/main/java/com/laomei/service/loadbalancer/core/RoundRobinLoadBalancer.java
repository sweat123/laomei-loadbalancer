package com.laomei.service.loadbalancer.core;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.DefaultResponse;
import org.springframework.cloud.client.loadbalancer.EmptyResponse;
import org.springframework.cloud.client.loadbalancer.Response;
import org.springframework.http.server.reactive.ServerHttpRequest;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author luobo on 2025/09/08 16:31
 */
public class RoundRobinLoadBalancer {

    private final AtomicInteger index = new AtomicInteger(0);

    private final String serviceId;

    private final ReactiveDiscoveryClient discoveryClient;

    public RoundRobinLoadBalancer(String serviceId, ReactiveDiscoveryClient discoveryClient) {
        this.serviceId = serviceId;
        this.discoveryClient = discoveryClient;
    }

    public Mono<Response<ServiceInstance>> choose(ServerHttpRequest request) {
        return discoveryClient.getInstances(serviceId).collectList()
                .map(this::choose);
    }

    private Response<ServiceInstance> choose(List<ServiceInstance> serviceInstances) {
        if (serviceInstances.isEmpty()) {
            return new EmptyResponse();
        }
        int size = serviceInstances.size();
        final ServiceInstance instance;
        if (size == 1) {
            instance = serviceInstances.get(0);
        } else {
            int pos = index.incrementAndGet() & Integer.MAX_VALUE;
            instance = serviceInstances.get(pos % size);
        }
        return new DefaultResponse(instance);
    }
}
