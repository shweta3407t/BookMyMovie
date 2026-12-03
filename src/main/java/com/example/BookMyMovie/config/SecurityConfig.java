package com.example.BookMyMovie.config;

import org.springframework.context.annotation.Configuration;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

   // @Bean
   // public PasswordEncoder passwordEncoder() {
   // return new BCryptPasswordEncoder();
   // }

   // @Bean
   // public UserDetailsService userDetailsService() {
   // return new CustomUserDetailService();
   // }

   //// defaultbanta hai
   // @Bean
   // public DaoAuthenticationProvider daoAuthenticationProvider(PasswordEncoder
   // passwordEncoder,
   // CustomUserDetailService customUserDetailService) {
   // DaoAuthenticationProvider provider = new
   // DaoAuthenticationProvider(customUserDetailService);
   // return provider;
   // }

   /// for statefull refistration
   // @Bean
   // public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity ,
   // DaoAuthenticationProvider provider ) {
   // httpSecurity.csrf(csrf -> csrf.disable())
   // .authenticationProvider(provider)//default ho jata hai
   // .formLogin(Customizer.withDefaults())
   // .httpBasic(Customizer.withDefaults())
   // .authorizeHttpRequests(auth ->
   // auth.requestMatchers("/api/movie/user/register", "/api/movie/role/**")
   // .permitAll()
   // .anyRequest().authenticated());

   // return httpSecurity.build();
   // }

   // @Bean
   // public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity,
   // JwtAuthenticationConverter jwtAuthenticationConverter ,
   // DaoAuthenticationProvider provider) {
   // httpSecurity.csrf(csrf -> csrf.disable())
   // .authenticationProvider(provider)// default ho jata hai
   // .authorizeHttpRequests(auth -> auth
   // .requestMatchers(
   // "/api/movie/user/register",
   // "/api/movie/role/**" ,
   // "/api/movie/user/login")
   // .permitAll()
   // .anyRequest().authenticated())
   // .sessionManagement(session ->
   // session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   // .oauth2ResourceServer((oauth2 ->
   // oauth2.jwt(jwt ->
   // jwt.jwtAuthenticationConverter(jwtAuthenticationConverter))
   // ));

   // return httpSecurity.build();
   // }

   // @Bean
   // public SecretKey jwtSecretKey(@Value("${jwt.secret}") String secret) {

   // byte[] decodedKey = Base64.getDecoder().decode(secret);
   // return new SecretKeySpec(decodedKey, "HmacSHA256");
   // }

   // @Bean
   // public AuthenticationManager authenticationManager(
   // DaoAuthenticationProvider authenticationProvider) {
   // return new ProviderManager(authenticationProvider);
   // }

   // @Bean
   // public JwtAuthenticationConverter jwtAuthenticationConverter() {
   // JwtGrantedAuthoritiesConverter authoritiesConverter = new
   // JwtGrantedAuthoritiesConverter();
   // authoritiesConverter.setAuthoritiesClaimName("authorities");
   // authoritiesConverter.setAuthorityPrefix("");
   // JwtAuthenticationConverter authenticationConverter = new
   // JwtAuthenticationConverter();
   // authenticationConverter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

   // return authenticationConverter;
   // }

   // @Bean
   // public JwtEncoder jwtEncoder(SecretKey secretKey) {
   // return NimbusJwtEncoder.withSecretKey(secretKey)
   // .algorithm(MacAlgorithm.HS256)
   // .build();
   // }

   // @Bean
   // public JwtDecoder jwtDecoder(SecretKey secretKey, @Value("&{jwt.issuer}")
   // String issuse) {
   // NimbusJwtDecoder decoder = NimbusJwtDecoder
   // .withSecretKey(secretKey)
   // .macAlgorithm(MacAlgorithm.HS256)
   // .build();

   // decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(issuse));
   // return decoder;
   // }

}
