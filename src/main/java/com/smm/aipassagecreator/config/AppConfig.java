package com.smm.aipassagecreator.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// 配置类需包含所有相关包
@Configuration
@ComponentScan({
    "com.smm.aipassagecreator.controller",
    "com.smm.aipassagecreator.service",
    "com.smm.aipassagecreator.dao"
})
public class AppConfig {}