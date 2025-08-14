package org.bouncycastle.jce.spec;

import java.math.BigInteger;

public class GOST3410PublicKeyParameterSetSpec {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f44992a;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f44993p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f44994q;

    public GOST3410PublicKeyParameterSetSpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f44993p = bigInteger;
        this.f44994q = bigInteger2;
        this.f44992a = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410PublicKeyParameterSetSpec)) {
            return false;
        }
        GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec = (GOST3410PublicKeyParameterSetSpec) obj;
        return this.f44992a.equals(gOST3410PublicKeyParameterSetSpec.f44992a) && this.f44993p.equals(gOST3410PublicKeyParameterSetSpec.f44993p) && this.f44994q.equals(gOST3410PublicKeyParameterSetSpec.f44994q);
    }

    public BigInteger getA() {
        return this.f44992a;
    }

    public BigInteger getP() {
        return this.f44993p;
    }

    public BigInteger getQ() {
        return this.f44994q;
    }

    public int hashCode() {
        return (this.f44992a.hashCode() ^ this.f44993p.hashCode()) ^ this.f44994q.hashCode();
    }
}
