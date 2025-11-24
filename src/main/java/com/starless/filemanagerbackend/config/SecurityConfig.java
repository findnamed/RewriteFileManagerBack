package com.starless.filemanagerbackend.config;


import com.starless.filemanagerbackend.filter.JWTAuthenticationTokenFilter;
import com.starless.filemanagerbackend.handler.ExceptionHandler;
import com.starless.filemanagerbackend.handler.LoginFailureHandler;
import com.starless.filemanagerbackend.handler.LoginSuccessHandler;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Resource //异常处理器
    private ExceptionHandler exceptionHandler;



    @Resource //登录失败处理器
    private LoginFailureHandler loginFailureHandler;

    @Resource //登录成功处理器
    private LoginSuccessHandler loginSuccessHandler;

    @Resource //jwt授权
    private JWTAuthenticationTokenFilter jwtAuthenticationTokenFilter;


    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Security核心配置
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                //不通过Session获取SecurityContext
             //   .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

        .authorizeHttpRequests(auth ->
                auth.requestMatchers(
                                "/api/login","/api/register",
                                    "/api/file/display/**"
                                ,"/api/file/download",
                                "/images/**","/files/**",
                        "/oauth/github/authorize","/oauth/github/callback",
                        "/api/email/**"
                        ).permitAll()
                        .anyRequest().authenticated());


        // add jwt
        http.addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);



        http.exceptionHandling(exception -> exception.authenticationEntryPoint(exceptionHandler));

        //允许跨域
        http.cors(cors -> cors.configurationSource(corsConfigurationSource()));

        return http.build();
    }

    /**
     * 将 AuthenticationManager 作为 Spring Bean 注入
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * 跨域配置
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        //跨域
        configuration.setAllowedOriginPatterns(List.of("http://localhost:*"));
        configuration.addAllowedMethod("*");
        configuration.addAllowedHeader("*");
        configuration.setAllowCredentials(true); // 允许携带凭证
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
