package org.bouncycastle.crypto.ec;

import org.bouncycastle.math.ec.ECPoint;

public class ECPair {

    /* renamed from: x  reason: collision with root package name */
    private final ECPoint f44781x;

    /* renamed from: y  reason: collision with root package name */
    private final ECPoint f44782y;

    public ECPair(ECPoint eCPoint, ECPoint eCPoint2) {
        this.f44781x = eCPoint;
        this.f44782y = eCPoint2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().equals(getX()) && eCPair.getY().equals(getY());
    }

    public ECPoint getX() {
        return this.f44781x;
    }

    public ECPoint getY() {
        return this.f44782y;
    }

    public int hashCode() {
        return this.f44781x.hashCode() + (this.f44782y.hashCode() * 37);
    }
}
