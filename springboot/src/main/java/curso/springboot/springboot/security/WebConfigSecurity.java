package curso.springboot.springboot.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;


@Configuration
@EnableWebSecurity

public class WebConfigSecurity {
	
	@Bean
     SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/").permitAll()
                .requestMatchers(HttpMethod.GET, "/cadastropessoa").hasAnyRole("ADMIN", "CAIXA")
                .requestMatchers(HttpMethod.GET, "/telefones/**").hasAnyRole("ADMIN", "CAIXA")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form.loginPage("/login")
            		.defaultSuccessUrl("/cadastropessoa")
            		.failureUrl("/login?error=true")
            		.permitAll())
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    // O @Bean AQUI É OBRIGATÓRIO para substituir a senha gerada do console
  /*  @Bean
     UserDetailsService
    userDetailsService(PasswordEncoder encoder) {
    	UserDetails admin = User.builder()
                .username("alex")
                .password(encoder.encode("123"))
                .roles("ADMIN")
                .build();

            return new InMemoryUserDetailsManager(admin);
    }*/

    // O @Bean AQUI TAMBÉM É OBRIGATÓRIO
    @Bean
    
     PasswordEncoder passwordEncoder( ) throws Exception {
     
	   return new BCryptPasswordEncoder() ;
    }

    @Bean
    WebSecurityCustomizer webSecurityCustomizer() {
    	return (web) -> web.ignoring().requestMatchers("/materialize/**", "/static/**", "/resources/**");
    }
	}


