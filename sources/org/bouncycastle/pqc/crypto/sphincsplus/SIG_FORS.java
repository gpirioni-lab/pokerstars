package org.bouncycastle.pqc.crypto.sphincsplus;

class SIG_FORS {
    final byte[][] authPath;

    /* renamed from: sk  reason: collision with root package name */
    final byte[] f45210sk;

    SIG_FORS(byte[] bArr, byte[][] bArr2) {
        this.authPath = bArr2;
        this.f45210sk = bArr;
    }

    public byte[][] getAuthPath() {
        return this.authPath;
    }

    /* access modifiers changed from: package-private */
    public byte[] getSK() {
        return this.f45210sk;
    }
}
