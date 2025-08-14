package org.bouncycastle.pqc.crypto.cmce;

class GF12 extends GF {
    public GF12(int i10) {
        super(i10);
    }

    /* access modifiers changed from: protected */
    public short gf_frac(short s10, short s11) {
        return gf_mul(gf_inv(s10), s11);
    }

    /* access modifiers changed from: protected */
    public short gf_inv(short s10) {
        short gf_mul = gf_mul(gf_sq(s10), s10);
        short gf_mul2 = gf_mul(gf_sq(gf_sq(gf_mul)), gf_mul);
        return gf_sq(gf_mul(gf_sq(gf_mul(gf_sq(gf_sq(gf_mul(gf_sq(gf_sq(gf_sq(gf_sq(gf_mul2)))), gf_mul2))), gf_mul)), s10));
    }

    /* access modifiers changed from: protected */
    public short gf_mul(short s10, short s11) {
        int i10 = (s11 & 1) * s10;
        int i11 = 1;
        while (true) {
            int i12 = this.GFBITS;
            if (i11 < i12) {
                i10 ^= ((1 << i11) & s11) * s10;
                i11++;
            } else {
                int i13 = 8372224 & i10;
                int i14 = (i13 >> 12) ^ ((i13 >> 9) ^ i10);
                int i15 = i14 & 12288;
                return (short) (((i14 ^ (i15 >> 9)) ^ (i15 >> 12)) & ((1 << i12) - 1));
            }
        }
    }

    /* access modifiers changed from: protected */
    public short gf_sq(short s10) {
        int[] iArr = {1431655765, 858993459, 252645135, 16711935};
        short s11 = (s10 | (s10 << 8)) & iArr[3];
        short s12 = (s11 | (s11 << 4)) & iArr[2];
        short s13 = (s12 | (s12 << 2)) & iArr[1];
        short s14 = (s13 | (s13 << 1)) & iArr[0];
        short s15 = 8372224 & s14;
        short s16 = (s14 ^ (s15 >> 9)) ^ (s15 >> 12);
        short s17 = s16 & 12288;
        return (short) (((s16 ^ (s17 >> 9)) ^ (s17 >> 12)) & ((1 << this.GFBITS) - 1));
    }
}
