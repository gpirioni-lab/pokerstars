package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

public class GOST3410PrivateKeySpec implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f44988a;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f44989p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f44990q;

    /* renamed from: x  reason: collision with root package name */
    private BigInteger f44991x;

    public GOST3410PrivateKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f44991x = bigInteger;
        this.f44989p = bigInteger2;
        this.f44990q = bigInteger3;
        this.f44988a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f44988a;
    }

    public BigInteger getP() {
        return this.f44989p;
    }

    public BigInteger getQ() {
        return this.f44990q;
    }

    public BigInteger getX() {
        return this.f44991x;
    }
}
