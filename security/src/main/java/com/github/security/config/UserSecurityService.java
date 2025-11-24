package com.github.security.config;

import org.springframework.web.cors.CorsConfiguration;

public abstract class UserSecurityService {
    public abstract CorsConfiguration applyCors();


}
