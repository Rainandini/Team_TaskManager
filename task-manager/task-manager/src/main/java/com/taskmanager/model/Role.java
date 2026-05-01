package com.taskmanager.model;

/**
 * User roles for role-based access control.
 * Spring Security requires roles to be prefixed with "ROLE_"
 * when using hasRole(). We store without prefix in DB.
 */
public enum Role {
    ADMIN,
    MEMBER
}
