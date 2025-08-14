package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f44884c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f44885d;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f44886h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, cramerShoupParameters);
        this.f44884c = bigInteger;
        this.f44885d = bigInteger2;
        this.f44886h = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPublicKeyParameters)) {
            return false;
        }
        CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters = (CramerShoupPublicKeyParameters) obj;
        return cramerShoupPublicKeyParameters.getC().equals(this.f44884c) && cramerShoupPublicKeyParameters.getD().equals(this.f44885d) && cramerShoupPublicKeyParameters.getH().equals(this.f44886h) && super.equals(obj);
    }

    public BigInteger getC() {
        return this.f44884c;
    }

    public BigInteger getD() {
        return this.f44885d;
    }

    public BigInteger getH() {
        return this.f44886h;
    }

    public int hashCode() {
        return ((this.f44884c.hashCode() ^ this.f44885d.hashCode()) ^ this.f44886h.hashCode()) ^ super.hashCode();
    }
}
