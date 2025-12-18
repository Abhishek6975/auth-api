package com.techpluse.util;

public final class AppConstants {

    public static final String ROLE_ADMIN = "hasRole('ADMIN')";

    public static final String ROLE_USER = "hasRole('USER')";

    public static final String ROLE_USER_ADMIN = "hasAnyRole('USER','ADMIN')";

    public static final String ADMIN = "ADMIN";

    public static final String USER = "USER";

    public static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";

    public static final String DEFAULT_ADMIN_PSWD = "admin@123";

    public static final String DEFAULT_ADMIN_EMAIL = "admin@system.com";

    private AppConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
