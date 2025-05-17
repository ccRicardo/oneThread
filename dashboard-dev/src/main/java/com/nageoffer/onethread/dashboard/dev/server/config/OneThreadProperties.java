package com.nageoffer.onethread.dashboard.dev.server.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * oneThread DashBoard 配置文件
 * <p>
 * 作者：马丁
 * 加项目群：早加入就是优势！500人内部项目群，分享的知识总有你需要的 <a href="https://t.zsxq.com/cw7b9" />
 * 开发时间：2025-05-17
 */
@Data
@Component
@ConfigurationProperties(prefix = "onethread")
public class OneThreadProperties {

    /**
     * 用户集合
     */
    private List<String> users;
}