package org.islom.barber_personal_website.enums;

public enum Role {
    ADMIN,
    BARBER,
    CUSTOMER;

    public String getAuthority() {
        return "ROLE_" + this.name();
    }
}
