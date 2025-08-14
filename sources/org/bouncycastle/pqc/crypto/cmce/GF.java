package org.bouncycastle.pqc.crypto.cmce;

abstract class GF {
    protected final int GFBITS;
    protected final int GFMASK;

    public GF(int i10) {
        this.GFBITS = i10;
        this.GFMASK = (1 << i10) - 1;
    }

    /* access modifiers changed from: package-private */
    public short gf_add(short s10, short s11) {
        return (short) (s10 ^ s11);
    }

    /* access modifiers changed from: protected */
    public abstract short gf_frac(short s10, short s11);

    /* access modifiers changed from: protected */
    public abstract short gf_inv(short s10);

    /* access modifiers changed from: package-private */
    public short gf_iszero(short s10) {
        return (short) ((s10 - 1) >>> 19);
    }

    /* access modifiers changed from: protected */
    public abstract short gf_mul(short s10, short s11);
}
