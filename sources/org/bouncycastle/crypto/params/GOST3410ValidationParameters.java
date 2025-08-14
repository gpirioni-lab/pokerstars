package org.bouncycastle.crypto.params;

public class GOST3410ValidationParameters {

    /* renamed from: c  reason: collision with root package name */
    private int f44916c;
    private long cL;

    /* renamed from: x0  reason: collision with root package name */
    private int f44917x0;
    private long x0L;

    public GOST3410ValidationParameters(int i10, int i11) {
        this.f44917x0 = i10;
        this.f44916c = i11;
    }

    public GOST3410ValidationParameters(long j10, long j11) {
        this.x0L = j10;
        this.cL = j11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410ValidationParameters)) {
            return false;
        }
        GOST3410ValidationParameters gOST3410ValidationParameters = (GOST3410ValidationParameters) obj;
        return gOST3410ValidationParameters.f44916c == this.f44916c && gOST3410ValidationParameters.f44917x0 == this.f44917x0 && gOST3410ValidationParameters.cL == this.cL && gOST3410ValidationParameters.x0L == this.x0L;
    }

    public int getC() {
        return this.f44916c;
    }

    public long getCL() {
        return this.cL;
    }

    public int getX0() {
        return this.f44917x0;
    }

    public long getX0L() {
        return this.x0L;
    }

    public int hashCode() {
        int i10 = this.f44917x0 ^ this.f44916c;
        long j10 = this.x0L;
        long j11 = this.cL;
        return (((i10 ^ ((int) j10)) ^ ((int) (j10 >> 32))) ^ ((int) j11)) ^ ((int) (j11 >> 32));
    }
}
