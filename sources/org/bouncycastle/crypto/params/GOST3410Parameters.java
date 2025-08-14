package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class GOST3410Parameters implements CipherParameters {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f44911a;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f44912p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f44913q;
    private GOST3410ValidationParameters validation;

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f44912p = bigInteger;
        this.f44913q = bigInteger2;
        this.f44911a = bigInteger3;
    }

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, GOST3410ValidationParameters gOST3410ValidationParameters) {
        this.f44911a = bigInteger3;
        this.f44912p = bigInteger;
        this.f44913q = bigInteger2;
        this.validation = gOST3410ValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410Parameters)) {
            return false;
        }
        GOST3410Parameters gOST3410Parameters = (GOST3410Parameters) obj;
        return gOST3410Parameters.getP().equals(this.f44912p) && gOST3410Parameters.getQ().equals(this.f44913q) && gOST3410Parameters.getA().equals(this.f44911a);
    }

    public BigInteger getA() {
        return this.f44911a;
    }

    public BigInteger getP() {
        return this.f44912p;
    }

    public BigInteger getQ() {
        return this.f44913q;
    }

    public GOST3410ValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (this.f44912p.hashCode() ^ this.f44913q.hashCode()) ^ this.f44911a.hashCode();
    }
}
