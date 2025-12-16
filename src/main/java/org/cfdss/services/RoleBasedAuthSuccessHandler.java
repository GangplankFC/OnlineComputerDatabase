package org.cfdss.services;

import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;

public class RoleBasedAuthSuccessHandler implements AuthenticationSuccessHandler {

    private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        // 1. Get the roles (authorities) of the logged-in user
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String targetUrl = determineTargetUrl(authorities);

        // 2. Perform the actual redirect
        redirectStrategy.sendRedirect(request, response, targetUrl);
    }

    protected String determineTargetUrl(Collection<? extends GrantedAuthority> authorities) {
        String url = "";

        // Check for specific roles to determine the target page
        for (GrantedAuthority authority : authorities) {
            String role = authority.getAuthority();

            if (role.contains("ROLE_EDITOR")) {
                // Highest priority: If user has ADMIN role, send them to the admin page
                url = "/calculatoare-editor-page";
                break; // Stop checking, this is the final destination
            } else if (role.contains("ROLE_USER")) {
                // If the user has the USER role (and not ADMIN, because of the break above)
                url = "/calculatoare-user-page";
                // Don't break here if you want to allow a lower-priority role check to potentially override
                // but for simple Admin/User, this is fine.
            }
        }

        // If no specific role was found (shouldn't happen if they logged in),
        // fallback to a safe URL.
        if (url.isEmpty()) {
            url = "/login";
        }

        return url;
    }
}
