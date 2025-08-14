package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

public class ElGamalParameterSpec implements AlgorithmParameterSpec {

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f44984g;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f44985p;

    public ElGamalParameterSpec(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f44985p = bigInteger;
        this.f44984g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f44984g;
    }

    public BigInteger getP() {
        return this.f44985p;
    }
}
