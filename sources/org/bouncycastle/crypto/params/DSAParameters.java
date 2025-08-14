package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class DSAParameters implements CipherParameters {

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f44897g;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f44898p;

    /* renamed from: q  reason: collision with root package name */
    private BigInteger f44899q;
    private DSAValidationParameters validation;

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f44897g = bigInteger3;
        this.f44898p = bigInteger;
        this.f44899q = bigInteger2;
    }

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, DSAValidationParameters dSAValidationParameters) {
        this.f44897g = bigInteger3;
        this.f44898p = bigInteger;
        this.f44899q = bigInteger2;
        this.validation = dSAValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        DSAParameters dSAParameters = (DSAParameters) obj;
        return dSAParameters.getP().equals(this.f44898p) && dSAParameters.getQ().equals(this.f44899q) && dSAParameters.getG().equals(this.f44897g);
    }

    public BigInteger getG() {
        return this.f44897g;
    }

    public BigInteger getP() {
        return this.f44898p;
    }

    public BigInteger getQ() {
        return this.f44899q;
    }

    public DSAValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }
}
