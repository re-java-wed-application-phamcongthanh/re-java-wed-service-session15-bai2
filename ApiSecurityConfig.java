import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ApiSecurityConfig {

    @Bean
    public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Tắt CSRF an toàn vì đây là Stateless API (Mobile Client không dùng Cookie tự động)
                .csrf(csrf -> csrf.disable())

                // 2. Cấu hình phân quyền cho API
                .authorizeHttpRequests(authorize -> authorize
                        // Mở cửa cho các API xác thực (Đăng nhập, Đăng ký)
                        .requestMatchers("/api/auth/register", "/api/auth/login").permitAll()

                        // Mọi API khác bắt buộc phải có Token (được xác thực)
                        .requestMatchers("/api/**").authenticated()

                        // Khóa đuôi an toàn
                        .anyRequest().authenticated()
                )

                // 3. Vô hiệu hóa Form Login mặc định vì Mobile App không dùng giao diện HTML để đăng nhập
                .formLogin(form -> form.disable())

                // Vô hiệu hóa cả HttpBasic (Popup đăng nhập mặc định của trình duyệt)
                .httpBasic(basic -> basic.disable())

                // 4. BẮT BUỘC CHO API: Đảm bảo Spring Security không tạo Session
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );

        return http.build();
    }
}