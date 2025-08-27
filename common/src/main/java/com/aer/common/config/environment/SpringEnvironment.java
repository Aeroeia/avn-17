package com.aer.common.config.environment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;

public class SpringEnvironment implements EnvironmentPostProcessor {
    /*真实业务里 allowBeanDefinitionOverriding(true) 的主要用途是：

        覆盖掉 Spring Boot 的自动配置 Bean。

        解决多模块、多环境 Bean 名冲突。

        支持业务扩展点（默认实现 → 业务方自定义实现）。

        测试场景下用 Mock Bean 替换真实 Bean。

        插件化、可插拔架构中允许扩展覆盖
     */
    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        application.setAllowBeanDefinitionOverriding(true);
    }
}