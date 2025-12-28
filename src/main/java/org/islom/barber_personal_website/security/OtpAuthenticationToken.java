package org.islom.barber_personal_website.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class OtpAuthenticationToken extends AbstractAuthenticationToken {

    private final String phoneNumber;
    private final String otpCode;

    public OtpAuthenticationToken(String phoneNumber, String otpCode) {
        super(null);
        this.phoneNumber = phoneNumber;
        this.otpCode = otpCode;
        setAuthenticated(false);
    }

    public OtpAuthenticationToken(
            String phoneNumber,
            Collection<? extends GrantedAuthority> authorities) {
        super(authorities);
        this.phoneNumber = phoneNumber;
        this.otpCode = null;
    }

    @Override
    public Object getCredentials() {
        return otpCode;
    }

    @Override
    public Object getPrincipal() {
        return phoneNumber;
    }
}
