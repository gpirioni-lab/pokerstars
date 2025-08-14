package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class DHPrivateKeyParameters extends DHKeyParameters {

    /* renamed from: x  reason: collision with root package name */
    private BigInteger f44893x;

    public DHPrivateKeyParameters(BigInteger bigInteger, DHParameters dHParameters) {
        super(true, dHParameters);
        this.f44893x = bigInteger;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DHPrivateKeyParameters) && ((DHPrivateKeyParameters) obj).getX().equals(this.f44893x) && super.equals(obj);
    }

    public BigInteger getX() {
        return this.f44893x;
    }

    public int hashCode() {
        return this.f44893x.hashCode() ^ super.hashCode();
    }
}
