package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class DSAPrivateKeyParameters extends DSAKeyParameters {

    /* renamed from: x  reason: collision with root package name */
    private BigInteger f44900x;

    public DSAPrivateKeyParameters(BigInteger bigInteger, DSAParameters dSAParameters) {
        super(true, dSAParameters);
        this.f44900x = bigInteger;
    }

    public BigInteger getX() {
        return this.f44900x;
    }
}
