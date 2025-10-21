package com.hospital.hospitalManagementSystem.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.hospitalManagementSystem.dto.LoginResponseDto;
import com.hospital.hospitalManagementSystem.services.AuthService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final AuthService authService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        OAuth2User oauth2User = token.getPrincipal();

        String registrationId = token.getAuthorizedClientRegistrationId();

        ResponseEntity<LoginResponseDto> loginResponse = authService.handleOAuth2LoginReuqest(oauth2User, registrationId);

        var body = loginResponse.getBody();
        String displayName = oauth2User.getAttribute("name");
        if (displayName == null) {
            displayName = oauth2User.getAttribute("login");
        }

        String redirectUrl = "/api/auth/login-success?id=" + (body != null ? body.getUserId() : "unknown") + 
                           "&username=" + java.net.URLEncoder.encode(oauth2User.getName(), "UTF-8") +
                           "&name=" + java.net.URLEncoder.encode(displayName != null ? displayName : "", "UTF-8");
        
        response.sendRedirect(redirectUrl);
    }
}