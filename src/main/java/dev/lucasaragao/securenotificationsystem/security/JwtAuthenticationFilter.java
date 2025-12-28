package dev.lucasaragao.securenotificationsystem.security;

import dev.lucasaragao.securenotificationsystem.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;

        // 1. Verifica se tem o Header "Authorization" começando com "Bearer "
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. Extrai o Token (remove o prefixo "Bearer ")
        jwt = authHeader.substring(7);

        // 3. Extrai o usuário do Token
        username = tokenService.getUsernameFromToken(jwt);

        // 4. Se o usuário existe e ninguém está autenticado no contexto ainda
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Busca o usuário no Banco (Simulando UserDetailsService aqui pra simplificar)
            UserDetails userDetails = userRepository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));

            // 5. Valida se o Token bate com o Usuário
            if (tokenService.isTokenValid(jwt, userDetails.getUsername())) {

                // 6. Cria o objeto de autenticação do Spring
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // 7. Atualiza o Contexto de Segurança (O usuário está logado!)
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 8. Chama o próximo filtro
        filterChain.doFilter(request, response);
    }
}