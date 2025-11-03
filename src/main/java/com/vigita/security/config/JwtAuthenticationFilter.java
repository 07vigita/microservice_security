package com.vigita.security.config;

import com.vigita.security.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    //What is OncePerRequestFilter?
    //
    //OncePerRequestFilter is an abstract class in Spring (org.springframework.web.filter.OncePerRequestFilter)
    //that ensures a filter is executed only once per request — even if the request is forwarded or dispatched multiple times internally.
    //with this filter we can intercept every request , make and extract data from request and
    // provide new data within the response, for eg adding an header to the response , we can do it using request filter
    //filter chain is the chain of responsibilty design pattern , it will contain the list of other filters
    @Override
    protected void doFilterInternal( @NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        final String authHeader=request.getHeader("Authorization");
        final String jwt;
        final String userEmail;
        if (authHeader==null ||!authHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return ;
        }
        //If the header is missing or malformed, the filter just passes the request forward (no authentication done).
        //
        //Calling filterChain.doFilter() means:
        //
        //“I’m done — continue with the next filter or controller.”

        jwt = authHeader.substring(7);
        userEmail=jwtService.extractUsername(jwt);
        //This removes "Bearer " from the start and gives you just the JWT token string.

        userEmail=//todo extract the userEmail from JWt token;




    }
}
