package com.aer.common;

import com.aer.common.config.environment.SpringEnvironment;
import com.aer.common.config.filter.BaseParameterFilter;
import com.aer.common.config.filter.RequestWrapperFilter;
import com.aer.common.config.json.JsonConfig;
import com.aer.common.config.mybatis.MyBatisConfig;
import com.aer.common.config.swagger.SwaggerConfig;
import com.aer.common.utils.SpringUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.OncePerRequestFilter;

@Configuration
@Import({MyBatisConfig.class, SwaggerConfig.class, JsonConfig.class})
public class Config {
    @Bean
    @Order(-10)  // 确保RequestWrapperFilter在BaseParameterFilter之前执行
    public RequestWrapperFilter requestWrapperFilter(){
        return new RequestWrapperFilter();
    }
    
    @Bean
    @Order(1)   // BaseParameterFilter在RequestWrapperFilter之后执行
    public BaseParameterFilter baseParameterFilter(){
        return new BaseParameterFilter();
    }

}
