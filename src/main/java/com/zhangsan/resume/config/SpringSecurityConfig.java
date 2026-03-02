package com.zhangsan.resume.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig {

    // 密码加密器
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 👇 核心新增：手动配置 admin 用户（替代 application.yml 的配置）
    @Bean
    public UserDetailsService userDetailsService() {
        // 配置 admin 用户，密码是 BCrypt 加密后的 admin123
        UserDetails admin = User.withUsername("admin")
                .password(passwordEncoder().encode("admin123")) // 自动加密 admin123
                .roles("ADMIN") // 配置角色
                .build();

        // 把用户存入内存（不用数据库，适合测试）
        return new InMemoryUserDetailsManager(admin);
    }

    // 安全过滤链
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .authorizeRequests()
                .antMatchers("/front/**", "/static/**", "/back/login").permitAll()
                .anyRequest().authenticated()
                .and()
                .formLogin()
                .loginPage("/back/login")
                .loginProcessingUrl("/back/login/do")
                .defaultSuccessUrl("/back/basic-edit", true)
                .failureUrl("/back/login?error=true")
                .permitAll()
                .and()
                .logout()
                .logoutUrl("/back/logout")
                .logoutSuccessUrl("/front/resume")
                .permitAll();

        return http.build();
    }
}