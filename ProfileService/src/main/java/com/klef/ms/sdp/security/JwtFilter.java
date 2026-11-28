package com.klef.ms.sdp.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.klef.ms.sdp.service.ProfileService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private ProfileService profileService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String requestURI = request.getServletPath();

        System.out.println();
        System.out.println("======================================");
        System.out.println("JWT FILTER");
        System.out.println("Request URI : " + request.getRequestURI());
        System.out.println("Servlet Path: " + requestURI);
        System.out.println("======================================");

        // ==========================================
        // PUBLIC ENDPOINTS
        // ==========================================

        boolean isPublicEndpoint =
                requestURI.equals("/profile/")
                || requestURI.equals("/profile/add")
                || requestURI.equals("/profile/login")
                || requestURI.equals("/profile/test")
                || requestURI.equals("/profile/displayalljobs")
                || requestURI.startsWith("/swagger-ui")
                || requestURI.startsWith("/v3/api-docs")
                || requestURI.startsWith("/actuator");

        // ==========================================
        // SKIP JWT VALIDATION FOR PUBLIC ENDPOINTS
        // ==========================================

        if (isPublicEndpoint) {

            System.out.println(
                    "Public Endpoint - JWT validation skipped"
            );

            filterChain.doFilter(request, response);
            return;
        }

        // ==========================================
        // PROTECTED ENDPOINTS
        // ==========================================

        System.out.println(
                "Protected Endpoint - JWT validation required"
        );

        // ==========================================
        // READ AUTHORIZATION HEADER
        // ==========================================

        String header = request.getHeader("Authorization");

        System.out.println(
                "Authorization Header = " + header
        );

        // ==========================================
        // CHECK BEARER TOKEN
        // ==========================================

        if (header == null || !header.startsWith("Bearer ")) {

            sendErrorResponse(
                    response,
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Authorization header is missing or invalid"
            );

            return;
        }

        // ==========================================
        // EXTRACT TOKEN
        // ==========================================

        String token = header.substring(7).trim();

        if (token.isEmpty()) {

            sendErrorResponse(
                    response,
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Token is missing"
            );

            return;
        }

        try {

            // ==========================================
            // EXTRACT USERNAME
            // ==========================================

            String username = jwtUtil.extractUsername(token);

            System.out.println(
                    "Username from JWT = " + username
            );

            // ==========================================
            // CHECK AUTHENTICATION
            // ==========================================

            if (SecurityContextHolder
                    .getContext()
                    .getAuthentication() == null) {

                // ==========================================
                // LOAD USER DETAILS
                // ==========================================

                UserDetails userDetails =
                        profileService.loadUserByUsername(username);

                // ==========================================
                // VALIDATE TOKEN
                // ==========================================

                if (userDetails != null
                        && jwtUtil.validateToken(token, userDetails)) {

                    // ==========================================
                    // CREATE AUTHENTICATION
                    // ==========================================

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    // ==========================================
                    // ADD REQUEST DETAILS
                    // ==========================================

                    authentication.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    // ==========================================
                    // STORE AUTHENTICATION
                    // ==========================================

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(authentication);

                    System.out.println(
                            "JWT Authentication Successful: " + username
                    );

                    System.out.println(
                            "Authorities: "
                            + userDetails.getAuthorities()
                    );

                } else {

                    SecurityContextHolder.clearContext();

                    sendErrorResponse(
                            response,
                            HttpServletResponse.SC_UNAUTHORIZED,
                            "Invalid or expired token"
                    );

                    return;
                }
            }

        } catch (Exception exception) {

            SecurityContextHolder.clearContext();

            System.out.println(
                    "JWT Authentication Failed: "
                    + exception.getMessage()
            );

            sendErrorResponse(
                    response,
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid token"
            );

            return;
        }

        // ==========================================
        // CONTINUE REQUEST
        // ==========================================

        filterChain.doFilter(request, response);
    }

    // ==========================================
    // SEND ERROR RESPONSE
    // ==========================================

    private void sendErrorResponse(
            HttpServletResponse response,
            int status,
            String message)
            throws IOException {

        response.setStatus(status);

        response.setContentType("application/json");

        response.setCharacterEncoding("UTF-8");

        String jsonResponse =
                "{\"error\":\"Unauthorized\",\"message\":\""
                + message
                + "\"}";

        response.getWriter().write(jsonResponse);
    }
}
