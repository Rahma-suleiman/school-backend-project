// // package com.example.school.security;

// // import org.springframework.context.annotation.Configuration;
// // import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// // import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;

// // @Configuration
// // @EnableWebSecurity
// // // public class AppSecurityConfig extends WebSecurityConfigurerAdapter{
// // public class AppSecurityConfig extends WebSecurityConfiguration{
// //     @Override
// //     protected void configure(HttpSecurity http) throws Exception{
// //     //  will use the http up there
// //         http
// //             // i want to authorize request, any request , must b authenticated(i.e the client must specify the 
// //             // username n psswrd n the mechanisism we want to enforce the authenticity of a client is 
// //             // by using basic authenticatin(httpBasic)), and i want to use basic authentication.
// //             .authorizeRequests()
// //             .antMatchers("/","index","/css/*","/js/*")
// //             .permitAll()
// //             .anyRequest()
// //             .authenticated()
// //             .and()
// //             .httpBasic(); // Enables basic authentication
// //     }
// // @Override
// // @Bean
// // protected UserDetailsService userDetailsService(){
// //     // User.builder()
// //     //         .username("annasmith")
// //     //         .password("password")
// //     //         .roles("STUDENT");

// //     // extract the commented part with a variable
// //      User.UserBuilder annasmith = User.builder()
// //              .username("annasmith")
// //              .password("password")
// //              .roles("STUDENT");
// // }

// // }

// package com.example.school.security;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.core.userdetails.User;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.provisioning.InMemoryUserDetailsManager;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// public class AppSecurityConfig {

//     @Autowired
//     private final PasswordEncoder passwordEncoder;

//     public AppSecurityConfig(PasswordEncoder passwordEncoder) {
//         this.passwordEncoder = passwordEncoder;
//     }

//     @Bean
//     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//         http
//                 .authorizeHttpRequests(authorize -> authorize
//                         // .requestMatchers("/", "/index", "/css/**", "/js/**").permitAll() // Corrected
//                         // request matchers
//                         .anyRequest().authenticated() // All other requests require authentication
//                 )
//                 .httpBasic(); // Enables basic authentication //wen login using thurnderClient or postman u hv to select BasicAuth after inserting ua username n pssword5

//         return http.build(); // Return the configured SecurityFilterChain
//     }

//     // @Override

//     @Bean
//     protected UserDetailsService userDetailsService() {
//         // Anna Smith with a student role
//         UserDetails annaSmithUser = User.builder()
//                 .username("annasmith")
//                 .password(passwordEncoder.encode("password"))
//                 // .roles("STUDENT")
//                 .roles(AppUserRole.STUDENT.name())
//                 .build();
//         // linda with an admin role
//         UserDetails lindaUser = User.builder()
//                 .username("linda")
//                 .password(passwordEncoder.encode("password123"))
//                 // .roles("ADMIN")
//                 .roles(AppUserRole.ADMIN.name())
//                 .build();

//         return new InMemoryUserDetailsManager(
//             annaSmithUser,
//             lindaUser
//         );
//     }

// }
