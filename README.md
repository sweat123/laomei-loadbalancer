# Overview
This project aims to provide a custom LoadBalancer implementation for Spring Cloud Gateway. Currently, it supports the RoundRobin load balancing strategy.

**Motivation**

Although Spring Cloud LoadBalancer offers load balancing capabilities, Spring Cloud Gateway requires all upstream services to be pre-configured explicitly in an Ahead-of-Time (AOT) compilation context. In a real-world microservices gateway scenario, however, the services that need to be routed to are often dynamic and unknown in advance, making it impossible to declare them all statically. Consequently, the current mechanism of Spring Cloud LoadBalancer cannot meet our need for dynamic service discovery and routing.

To address this limitation, we developed this custom load balancer. The initial implementation includes the RoundRobin algorithm to support basic request distribution in dynamic service environments.

# Usage

Add the Mavendependency
```xml
<dependency>
    <groupId>com.laomei.service</groupId>
    <artifactId>loadbalancer</artifactId>
    <version>${lb-version}</version>
</dependency>
```

Exclude the load balancer `auto-configuration` in the main application class:

`@SpringBootApplication(exclude = GatewayReactiveLoadBalancerClientAutoConfiguration.class)`

Configure the LoadBalancerin your project:
```java
@Configuration
public class LoadBalancerConfig {

    @Bean
    public RoundRobinLoadBalancerFilter roundRobinLoadBalancerFilter() {
        return new RoundRobinLoadBalancerFilter();
    }
}
```

***

# 背景
本项目旨在实现一个自定义的 Spring Cloud Gateway LoadBalancer 负载均衡器，目前已支持轮询（RoundRobin）策略。

**开发背景**：尽管 Spring Cloud LoadBalancer 已提供相关负载均衡能力，但在 AOT（Ahead-of-Time）编译场景下，Spring Cloud Gateway 要求将所有待访问的服务预先配置完整。然而，在真实的微服务网关应用中，需要动态路由的服务往往是未知或变化的，无法全部提前静态声明。因此，Spring Cloud LoadBalancer 在当前机制下无法满足我们的动态服务发现与路由需求。

基于以上原因，我们自主开发了本项目。现阶段已实现 RoundRobin 负载均衡算法，以支持动态服务场景下的基本路由分发。

# 使用方式

添加`Maven`依赖
```xml
<dependency>
    <groupId>com.laomei.service</groupId>
    <artifactId>loadbalancer</artifactId>
    <version>${lb-version}</version>
</dependency>
```

在启动类移除`lb`的自动配置

`@SpringBootApplication(exclude = GatewayReactiveLoadBalancerClientAutoConfiguration.class)`

在项目里引入`LoadBalancer`

```java
@Configuration
public class LoadBalancerConfig {

    @Bean
    public RoundRobinLoadBalancerFilter roundRobinLoadBalancerFilter() {
        return new RoundRobinLoadBalancerFilter();
    }
}
```
