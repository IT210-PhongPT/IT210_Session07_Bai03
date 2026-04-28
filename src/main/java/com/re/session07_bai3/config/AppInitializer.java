package com.re.session07_bai3.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{ AppConfig.class };
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{ "/" };
    }

    /**
     * Cấu hình MultipartConfigElement thay cho application.properties.
     * - fileSizeThreshold : 0      → không giữ trong RAM, ghi ngay ra disk tạm
     * - maxFileSize       : 5MB    → giới hạn từng file upload
     * - maxRequestSize    : 10MB   → giới hạn toàn bộ request (gồm nhiều file + fields)
     */
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        long maxFileSize    = 5  * 1024 * 1024L;  // 5 MB
        long maxRequestSize = 10 * 1024 * 1024L;  // 10 MB
        int  fileSizeThreshold = 0;

        registration.setMultipartConfig(
                new MultipartConfigElement("", maxFileSize, maxRequestSize, fileSizeThreshold)
        );
    }
}