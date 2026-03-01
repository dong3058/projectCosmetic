package com.projectCosmetic.testType.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.projectCosmetic.testType.member.repository.MemberRepositoryAdvance;
import com.projectCosmetic.testType.redis.service.RedisUserInfoService;
import com.projectCosmetic.testType.security.filter.JwtAuthFilter;
import com.projectCosmetic.testType.security.filter.LoginFilter;
import com.projectCosmetic.testType.security.handler.CustomLogOutHandler;
import com.projectCosmetic.testType.security.handler.CustomOAuth2LoginFailer;
import com.projectCosmetic.testType.security.handler.CustomOauth2LoginSuccessor;
import com.projectCosmetic.testType.security.service.CustomOAuth2Service;
import com.projectCosmetic.testType.security.service.CustomUserDetailService;
import com.projectCosmetic.testType.util.Master;
import com.projectCosmetic.testType.util.jwt.JwtUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final MemberRepositoryAdvance memberRepository;
    private final ObjectMapper objectMapper;
    private final RedisUserInfoService redisUserInfoService;
    private final JwtUtility jwtUtility;
    private final WebConfig webConfig;

    private final static String[] freePath = {
            "/member/request/signIn", "/member/request/signUp", "/member/logout", "/mail/**"
    };
    private final static String[] adminPath = {
            "/ingredient", "/ingredient/**", "/product", "/product/**", "/cosmetic", "/cosmetic/**"
    };

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity security) throws Exception{

        security.formLogin(login->login.disable());
        security.httpBasic(httpBasic->httpBasic.disable());
        security.csrf(csrf->csrf.disable());
        security.cors(cors->cors.configurationSource(webConfig.corsConfigurationSource()));

        security.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        security.addFilterBefore(new LoginFilter(authenticationManager(),objectMapper,
                jwtUtility,redisUserInfoService), UsernamePasswordAuthenticationFilter.class);

        security.addFilterAfter(new JwtAuthFilter(redisUserInfoService,jwtUtility,memberRepository,objectMapper)
                , UsernamePasswordAuthenticationFilter.class);

        security.logout(logout->logout.logoutUrl("/member/logout")
                .invalidateHttpSession(true)
                .logoutSuccessHandler(new CustomLogOutHandler(jwtUtility,redisUserInfoService)));

        security.oauth2Login(oauth2->oauth2.userInfoEndpoint(userinfo->userinfo.userService(
                        new CustomOAuth2Service(memberRepository)))
                .successHandler(new CustomOauth2LoginSuccessor(jwtUtility,redisUserInfoService,objectMapper))
                .failureHandler(new CustomOAuth2LoginFailer())
        );

        security.authorizeHttpRequests(auth ->
                auth.requestMatchers(freePath).permitAll()
                        .requestMatchers(adminPath).hasAuthority(Master.MASTER.name())
                        .anyRequest().authenticated());


        return security.build();
    }


    @Bean
    public AuthenticationManager authenticationManager(){
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(new CustomUserDetailService(memberRepository));
        provider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(provider);
    }
}
