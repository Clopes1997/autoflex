package com.inventory.auth;

import java.util.List;

/**
 * Central list of path substrings that bypass JWT authentication.
 * Used by {@link JwtAuthFilter} to decide which requests do not require a Bearer token.
 * <p>
 * When adding a new public API path (e.g. password reset, public health, OpenAPI),
 * add a matching substring here so the filter skips JWT validation for that path.
 */
public final class AuthBypassPaths {

    private AuthBypassPaths() {
    }

    /**
     * Path substrings that bypass JWT. A request path is allowed without auth
     * if it contains any of these strings (e.g. "auth/login", "q/health").
     */
    public static final List<String> PATTERNS = List.of(
            "auth/login",
            "q/health",
            "health/",
            "openapi",
            "swagger-ui"
    );
}
