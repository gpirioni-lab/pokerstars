package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

public class GOST3410PublicKeySpec implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f44995a;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f44996p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f44997q;

    /* renamed from: y  reason: collision with root package name */
    private BigInteger f44998y;

    public GOST3410PublicKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f44998y = bigInteger;
        this.f44996p = bigInteger2;
        this.f44997q = bigInteger3;
        this.f44995a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f44995a;
    }

    public BigInteger getP() {
        return this.f44996p;
    }

    public BigInteger getQ() {
        return this.f44997q;
    }

    public BigInteger getY() {
        return this.f44998y;
    }
}
