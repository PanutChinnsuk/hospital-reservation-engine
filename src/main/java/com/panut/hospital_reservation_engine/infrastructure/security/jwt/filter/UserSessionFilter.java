package com.panut.hospital_reservation_engine.infrastructure.security.jwt.filter;

import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.blacklist.JwtTokenBlacklist;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenHeader;
import com.panut.hospital_reservation_engine.infrastructure.security.userdetails.UserDetailsPrincipal;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class UserSessionFilter extends OncePerRequestFilter {
    private final JwtClaims jwtClaims;
    private final UserSessionFilterCacheHandler userSessionFilterCacheHandler;
    private final JwtTokenBlacklist jwtTokenBlacklist;


    public UserSessionFilter(JwtClaims jwtClaims,
                             UserSessionFilterCacheHandler userSessionFilterCacheHandler,
                             JwtTokenBlacklist jwtTokenBlacklist) {
        this.jwtClaims = jwtClaims;
        this.userSessionFilterCacheHandler = userSessionFilterCacheHandler;
        this.jwtTokenBlacklist = jwtTokenBlacklist;

    }

    public UserDetailsPrincipal toPrincipal(final UserModel user) {

        return new UserDetailsPrincipal(user.getUserId(),
                user.getSimpleGrantedAuthorities());
    }

    private void writeResponse(HttpServletResponse response,
                               String msg) throws IOException {
        response
                .getWriter()
                .write("{\"error\":" + "\"" + msg + "\"}");

        response.setContentType("application/json");
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
    }




    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String token = JwtTokenHeader.safeGetUserAccessIdentifier(request);
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            jwtTokenBlacklist.checkBlacklist(token);
            Claims validated = jwtClaims.getValidatedToken(token);

            UserModel userModel = userSessionFilterCacheHandler.handle(validated, request);

            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetailsPrincipal principal = toPrincipal(userModel);


                UsernamePasswordAuthenticationToken authToken
                        = new UsernamePasswordAuthenticationToken(
                                principal, null, principal.getAuthorities()
                );


                SecurityContextHolder.getContext().setAuthentication(authToken);
            }

        }catch (JwtException e) {
            logger.error(e.getLocalizedMessage());

            writeResponse(response,e.getMessage());


            return;
        }catch (Unauthorized e) {
            if (e.isInvalidToken()) {
                jwtTokenBlacklist.blacklist(token);

            }

            logger.error(e.getLocalizedMessage());
            writeResponse(response,e.getMessage());


            return;
        }catch (Exception e) {
            logger.error(e.getLocalizedMessage());

            writeResponse(response,e.getMessage());


            return;
        }


        filterChain.doFilter(request, response);
    }
}
