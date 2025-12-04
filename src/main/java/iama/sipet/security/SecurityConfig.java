package iama.sipet.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Value("#{'${app.cors.allowed-origins}'.split(',')}")
    private List<String> allowedOrigins;

    private final UserDetailsService userDetailsService;
    private final JwtAuthenticationFilter authenticationFilter;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public SecurityConfig(UserDetailsService userDetailsService, 
                         JwtAuthenticationFilter authenticationFilter,
                         PasswordEncoder passwordEncoder) {
        this.userDetailsService = userDetailsService;
        this.authenticationFilter = authenticationFilter;
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                    // Endpoints públicos de autenticación
                    .requestMatchers("/auth/login", "/auth/registro", "/auth/{usuario}", "/auth/token/{token}").permitAll()
                    .requestMatchers("/usuarios/password/{username}/{newPassword}").permitAll()
                    
                    // Swagger y documentación
                    .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**", "/v3/api-docs", "/swagger-resources/**", "/api-docs/**", "/api-docs", "/webjars/**").permitAll()
                    
                    // Archivos estáticos
                    .requestMatchers("/upload/**").permitAll()
                    
                    // Endpoints públicos de lectura
                    .requestMatchers(HttpMethod.GET, "/productos").permitAll()
                    .requestMatchers(HttpMethod.GET, "/productos/{id}").permitAll()
                    .requestMatchers(HttpMethod.GET, "/productos/usuario/{userId}").permitAll()
                    .requestMatchers(HttpMethod.GET, "/lugares-turisticos/activos").permitAll()
                    .requestMatchers(HttpMethod.GET, "/lugares-turisticos/{id}").permitAll()
                    .requestMatchers(HttpMethod.GET, "/lugares-turisticos/{id}/resenas").permitAll()
                    .requestMatchers(HttpMethod.GET, "/lugares-trueque/activos").permitAll()
                    .requestMatchers(HttpMethod.GET, "/lugares-trueque/{id}").permitAll()
                    .requestMatchers(HttpMethod.GET, "/catalogos/categorias/activas").permitAll()
                    .requestMatchers(HttpMethod.GET, "/catalogos/estados-producto/activos").permitAll()
                    .requestMatchers(HttpMethod.GET, "/catalogos/tipos-lugar-trueque/activos").permitAll()
                    .requestMatchers(HttpMethod.GET, "/catalogos/categorias-turisticas/activas").permitAll()
                    
                    // Endpoints de administración (requieren ADMIN)
                    .requestMatchers("/estadisticas/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.POST, "/lugares-turisticos").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/lugares-turisticos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/lugares-turisticos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.POST, "/lugares-trueque").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/lugares-trueque/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/lugares-trueque/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.POST, "/catalogos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/catalogos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/catalogos/**").hasRole("ADMIN")
                    
                    // El resto requiere autenticación
                    .anyRequest().authenticated()
                )
                .addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    private CorsConfigurationSource corsConfigurationSource() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.setAllowedOrigins(allowedOrigins);
        config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "Accept", "X-Requested-With"));
        config.setExposedHeaders(List.of("Authorization"));
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder
                .userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder);
        return authBuilder.build();
    }
}
