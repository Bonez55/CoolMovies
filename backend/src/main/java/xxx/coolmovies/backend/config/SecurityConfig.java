package xxx.coolmovies.backend.config;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import xxx.coolmovies.backend.entity.Role;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import xxx.coolmovies.backend.security.JwtFilter;

import java.nio.charset.StandardCharsets;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Leidžiame registraciją ir prisijungimą be tokeno
                        .requestMatchers("/api/auth/**", "/error").permitAll()
                        // Filmus ir jų komentarus gali peržiūrėti ir neprisijungę lankytojai
                        .requestMatchers(HttpMethod.GET, "/api/movies", "/api/movies/**", "/api/reviews/movies/*/comments").permitAll()
                        // Nuotraukos rodomos per <img>
                        .requestMatchers("/api/photos/**").permitAll()
                        .requestMatchers("/api/admin/**").hasRole(Role.ADMIN)
                        .requestMatchers("/api/moderator/**").hasAnyRole(Role.MODERATOR, Role.ADMIN)
                        // Visos kitos užklausos turi turėti galiojantį JWT
                        .anyRequest().authenticated()
                )
                // Be galiojančio tokeno grąžiname 401 su žinute naudotojui (vietoj tuščio 403)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, e) ->
                                writeText(response, HttpServletResponse.SC_UNAUTHORIZED, "Prisijunkite iš naujo"))
                        .accessDeniedHandler((request, response, e) ->
                                writeText(response, HttpServletResponse.SC_FORBIDDEN, "Neturite teisės atlikti šio veiksmo")))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    private static void writeText(HttpServletResponse response, int status, String message) throws java.io.IOException {
        response.setStatus(status);
        response.setContentType("text/plain;charset=UTF-8");
        response.getOutputStream().write(message.getBytes(StandardCharsets.UTF_8));
    }
}
