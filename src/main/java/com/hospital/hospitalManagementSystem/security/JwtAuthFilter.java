package com.hospital.hospitalManagementSystem.security;

import com.hospital.hospitalManagementSystem.models.User;
import com.hospital.hospitalManagementSystem.repositories.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.util.AntPathMatcher;

import java.io.IOException;

@Component
@Slf4j
public class JwtAuthFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;
    private final AuthUtil authUtil;
    private final HandlerExceptionResolver exceptionResolver;

    public JwtAuthFilter(UserRepository userRepository,
                         AuthUtil authUtil,
                         @Qualifier("handlerExceptionResolver") HandlerExceptionResolver exceptionResolver) {
        this.userRepository = userRepository;
        this.authUtil = authUtil;
        this.exceptionResolver = exceptionResolver;
    }

    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();
    private boolean isPublicPath(HttpServletRequest request) {
        String uri = request.getRequestURI();
        return PATH_MATCHER.match("/oauth2/**", uri)
                || PATH_MATCHER.match("/api/auth/**", uri)
                || PATH_MATCHER.match("/login.html", uri)
                || PATH_MATCHER.match("/error", uri)
                || PATH_MATCHER.match("/actuator/**", uri)
                || PATH_MATCHER.match("/favicon.ico", uri)
                || PATH_MATCHER.match("/static/**", uri)
                || PATH_MATCHER.match("/css/**", uri)
                || PATH_MATCHER.match("/js/**", uri)
                || PATH_MATCHER.match("/images/**", uri);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return isPublicPath(request);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        try {
            log.info("Incoming request: {}", request.getRequestURI());

            final String requestTokenHeader = request.getHeader("Authorization");

            if (requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }

            String token = requestTokenHeader.substring(7);
            String username = authUtil.getUsernameFromToken(token);

            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                User user = userRepository.findByUsername(username).orElseThrow();
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

            filterChain.doFilter(request, response);

        } catch (Exception e) {
            exceptionResolver.resolveException(request, response, null, e);
        }
    }
}
