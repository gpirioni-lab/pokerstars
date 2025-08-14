package org.ejbca.cvc;

import com.google.common.primitives.UnsignedBytes;

public class AuthorizationRoleRawValue implements AuthorizationRole {
    private final byte value;

    AuthorizationRoleRawValue(byte b10) {
        this.value = b10;
    }

    public byte getValue() {
        return this.value;
    }

    public boolean isAccreditationBodyDV() {
        return false;
    }

    public boolean isAuthenticationTerminal() {
        return false;
    }

    public boolean isCVCA() {
        return false;
    }

    public boolean isCertificationServiceProviderDV() {
        return false;
    }

    public boolean isDV() {
        return false;
    }

    public boolean isDomesticDV() {
        return false;
    }

    public boolean isForeignDV() {
        return false;
    }

    public boolean isIS() {
        return false;
    }

    public boolean isSignatureTerminal() {
        return false;
    }

    public String name() {
        return "RAW_AUTHORIZATION_ROLE";
    }

    public String toString() {
        return "AuthorizationRoleRawValue(" + Integer.toString(this.value & UnsignedBytes.MAX_VALUE, 16).toUpperCase() + ")";
    }
}
