package org.bouncycastle.crypto.params;

import java.math.BigInteger;

public class CramerShoupPrivateKeyParameters extends CramerShoupKeyParameters {

    /* renamed from: pk  reason: collision with root package name */
    private CramerShoupPublicKeyParameters f44878pk;

    /* renamed from: x1  reason: collision with root package name */
    private BigInteger f44879x1;

    /* renamed from: x2  reason: collision with root package name */
    private BigInteger f44880x2;

    /* renamed from: y1  reason: collision with root package name */
    private BigInteger f44881y1;

    /* renamed from: y2  reason: collision with root package name */
    private BigInteger f44882y2;

    /* renamed from: z  reason: collision with root package name */
    private BigInteger f44883z;

    public CramerShoupPrivateKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(true, cramerShoupParameters);
        this.f44879x1 = bigInteger;
        this.f44880x2 = bigInteger2;
        this.f44881y1 = bigInteger3;
        this.f44882y2 = bigInteger4;
        this.f44883z = bigInteger5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPrivateKeyParameters)) {
            return false;
        }
        CramerShoupPrivateKeyParameters cramerShoupPrivateKeyParameters = (CramerShoupPrivateKeyParameters) obj;
        return cramerShoupPrivateKeyParameters.getX1().equals(this.f44879x1) && cramerShoupPrivateKeyParameters.getX2().equals(this.f44880x2) && cramerShoupPrivateKeyParameters.getY1().equals(this.f44881y1) && cramerShoupPrivateKeyParameters.getY2().equals(this.f44882y2) && cramerShoupPrivateKeyParameters.getZ().equals(this.f44883z) && super.equals(obj);
    }

    public CramerShoupPublicKeyParameters getPk() {
        return this.f44878pk;
    }

    public BigInteger getX1() {
        return this.f44879x1;
    }

    public BigInteger getX2() {
        return this.f44880x2;
    }

    public BigInteger getY1() {
        return this.f44881y1;
    }

    public BigInteger getY2() {
        return this.f44882y2;
    }

    public BigInteger getZ() {
        return this.f44883z;
    }

    public int hashCode() {
        return ((((this.f44879x1.hashCode() ^ this.f44880x2.hashCode()) ^ this.f44881y1.hashCode()) ^ this.f44882y2.hashCode()) ^ this.f44883z.hashCode()) ^ super.hashCode();
    }

    public void setPk(CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters) {
        this.f44878pk = cramerShoupPublicKeyParameters;
    }
}
