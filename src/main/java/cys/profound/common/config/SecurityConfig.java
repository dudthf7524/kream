package cys.profound.common.config;


import cys.profound.common.auth.JwtAuthFilter;
import cys.profound.common.oauth.CustomOAuth2SuccessHandler;
import cys.profound.common.oauth.CustomOAuth2UserService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@EnableWebSecurity // 스프링 시큐리티 활성화 이 클래스에서 시큐리티 설정을 하겠다는 의미
@Configuration // 스프링 설정 파일이라는 의미 스프링이 이 클래스를 읽고 Bean을 등록함
@AllArgsConstructor
public class SecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;
    private final CustomOAuth2SuccessHandler customOAuth2SuccessHandler;
    private final CustomOAuth2UserService customOAuth2UserService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/user/join",
                                "/user/login",
                                "/oauth2/**",
                                "/login/oauth2/**"
                        ).permitAll()
                        .anyRequest().authenticated()
                )

                // OAuth2 로그인
                .oauth2Login(oauth2 -> oauth2
                        .userInfoEndpoint(userInfo ->
                                userInfo.userService(customOAuth2UserService)
                        )
                        .successHandler(customOAuth2SuccessHandler)
                )

                // JWT 필터
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000"));
        configuration.setAllowedMethods(Arrays.asList("*")); // 모든 HTTP메서드 허용
        configuration.setAllowedHeaders(Arrays.asList("*")); // 모든 헤더값 허용
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration); // 모든 url에 패턴에 대해 cors 허용 설정
        return source;
    }
//
//    @Autowired
//    private CustomOAuth2SuccessHandler customOAuth2SuccessHandler;
//    @Autowired
//    private CustomOAuth2UserService customOAuth2UserService;
//
//    private  final JwtAuthFilter jwtAuthFilter;
//    @Bean
//    public SecurityFilterChain myFilter(HttpSecurity httpSecurity) throws Exception {
//        return httpSecurity
//                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
//                .csrf(AbstractHttpConfigurer::disable) // crsf 비활성화
//                .httpBasic(AbstractHttpConfigurer::disable) // HTTP Basic 비활성화
//                .authorizeHttpRequests(a -> a.requestMatchers("/user/join", "/user/login").permitAll().anyRequest().authenticated())
//                //특정 url패턴에 대해서는 Authentication객체 요구하지 않음.(인증처리 제외)
//                .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                //세션 방식을 사용하지 않겠다라는 의미
//                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
//                .build();
//    }
//
//    @Bean
//    CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration configuration = new CorsConfiguration();
//        configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000"));
//        configuration.setAllowedMethods(Arrays.asList("*")); // 모든 HTTP메서드 허용
//        configuration.setAllowedHeaders(Arrays.asList("*")); // 모든 헤더값 허용
//        configuration.setAllowCredentials(true);
//
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration); // 모든 url에 패턴에 대해 cors 허용 설정
//        return source;
//    }
//
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf().disable()
//                .oauth2Login(oauth2 -> oauth2
//                        .userInfoEndpoint(userInfo -> userInfo
//                                .userService(customOAuth2UserService) // 여기서 attributes -> CustomUserPrincipal 변환
//                        )
//                        .successHandler(customOAuth2SuccessHandler)
//                );
//        return http.build(); // 필터 체인을 생성해서 스프링에 등록하는 부분
//    }





}