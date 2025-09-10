package shop.mtconding.bank.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import shop.mtconding.bank.domain.user.UserEnum;

@Configuration
public class SecurityConfig {
  private final Logger log = LoggerFactory.getLogger(getClass());

  @Bean // Ioc 컨테이너에 BCryptPasswordEncoder 객체가 등록됨.
  // @Configuration이 붙어있는 클래스의 @Bean만 작동함. 다른데서 @Bean 붙였다고 작동하는건 아님?
  public BCryptPasswordEncoder passwordEncoder() {
    log.debug("Debug: BCryptPasswordEncoder 빈 등록 됨");
    return new BCryptPasswordEncoder();
  }

  // TODO: JWT 필터 등록이 필요 함.

  // JWT 서버를 만들 예정. Session 사용 안함.
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.headers(headers -> headers.frameOptions(frame -> frame.disable())); // iframe 허용 안함
    http.csrf(AbstractHttpConfigurer::disable); // enable이면 postman 작동 안함
    http.cors(cors -> cors.configurationSource(configurationSource())); // 자바스크립트 요청 거부

    // jSessionId를 서버쪽에서 관리안하겠다는 뜻!
    http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); 

    // react, 앱을 이용하여 로그인, spring boot security에서 기본적으로 제공하는 ID/PW 치는 창 이용 안함.
    http.formLogin(AbstractHttpConfigurer::disable);
    // httpBasic은 브라우저가 팝업창을 이용해서 사용자 인증을 진행하는 것 해제
    http.httpBasic(AbstractHttpConfigurer::disable);

    http.authorizeHttpRequests(auth -> auth
                                .requestMatchers("/api/s/**").authenticated() // 인증
                                .requestMatchers("api/admin/**").hasRole(UserEnum.ADMIN.name()) // 권한 확인
                                .anyRequest().permitAll()
                                );
    
    return http.build();
  } 

  public CorsConfigurationSource configurationSource() {
    CorsConfiguration configuration = new CorsConfiguration();
    configuration.addAllowedHeader("*"); 
    configuration.addAllowedMethod("*"); // GET, POST, PUT, DELETE (Javascript 요청 허용)
    configuration.addAllowedOriginPattern("*"); // 모든 IP 주소 허용 (프론트 앤드 IP만 허용 react)
    configuration.setAllowCredentials(true); // 클라이언트에서 쿠키 요청 허용

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", configuration);

    return source;
  }
}
