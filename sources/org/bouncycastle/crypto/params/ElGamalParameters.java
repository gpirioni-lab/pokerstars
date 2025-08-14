package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class ElGamalParameters implements CipherParameters {

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f44906g;

    /* renamed from: l  reason: collision with root package name */
    private int f44907l;

    /* renamed from: p  reason: collision with root package name */
    private BigInteger f44908p;

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.f44906g = bigInteger2;
        this.f44908p = bigInteger;
        this.f44907l = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ElGamalParameters)) {
            return false;
        }
        ElGamalParameters elGamalParameters = (ElGamalParameters) obj;
        return elGamalParameters.getP().equals(this.f44908p) && elGamalParameters.getG().equals(this.f44906g) && elGamalParameters.getL() == this.f44907l;
    }

    public BigInteger getG() {
        return this.f44906g;
    }

    public int getL() {
        return this.f44907l;
    }

    public BigInteger getP() {
        return this.f44908p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f44907l;
    }
}
