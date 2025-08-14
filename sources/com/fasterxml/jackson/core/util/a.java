package com.fasterxml.jackson.core.util;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f9345c = {8000, 8000, 2000, 2000};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f9346d = {4000, 4000, 200, 200};

    /* renamed from: a  reason: collision with root package name */
    protected final byte[][] f9347a;

    /* renamed from: b  reason: collision with root package name */
    protected final char[][] f9348b;

    public a() {
        this(4, 4);
    }

    public final byte[] a(int i10) {
        return b(i10, 0);
    }

    public byte[] b(int i10, int i11) {
        int f10 = f(i10);
        if (i11 < f10) {
            i11 = f10;
        }
        byte[][] bArr = this.f9347a;
        byte[] bArr2 = bArr[i10];
        if (bArr2 == null || bArr2.length < i11) {
            return e(i11);
        }
        bArr[i10] = null;
        return bArr2;
    }

    public final char[] c(int i10) {
        return d(i10, 0);
    }

    public char[] d(int i10, int i11) {
        int h10 = h(i10);
        if (i11 < h10) {
            i11 = h10;
        }
        char[][] cArr = this.f9348b;
        char[] cArr2 = cArr[i10];
        if (cArr2 == null || cArr2.length < i11) {
            return g(i11);
        }
        cArr[i10] = null;
        return cArr2;
    }

    /* access modifiers changed from: protected */
    public byte[] e(int i10) {
        return new byte[i10];
    }

    /* access modifiers changed from: protected */
    public int f(int i10) {
        return f9345c[i10];
    }

    /* access modifiers changed from: protected */
    public char[] g(int i10) {
        return new char[i10];
    }

    /* access modifiers changed from: protected */
    public int h(int i10) {
        return f9346d[i10];
    }

    public void i(int i10, byte[] bArr) {
        this.f9347a[i10] = bArr;
    }

    public void j(int i10, char[] cArr) {
        this.f9348b[i10] = cArr;
    }

    protected a(int i10, int i11) {
        this.f9347a = new byte[i10][];
        this.f9348b = new char[i11][];
    }
}
