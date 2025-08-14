package com.fasterxml.jackson.core.util;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;

public final class ByteArrayBuilder extends OutputStream {

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f9328f = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    private final a f9329a;

    /* renamed from: b  reason: collision with root package name */
    private final LinkedList<byte[]> f9330b;

    /* renamed from: c  reason: collision with root package name */
    private int f9331c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f9332d;

    /* renamed from: e  reason: collision with root package name */
    private int f9333e;

    public ByteArrayBuilder() {
        this((a) null);
    }

    private void _allocMore() {
        int length = this.f9331c + this.f9332d.length;
        if (length >= 0) {
            this.f9331c = length;
            int max = Math.max(length >> 1, 1000);
            if (max > 262144) {
                max = 262144;
            }
            this.f9330b.add(this.f9332d);
            this.f9332d = new byte[max];
            this.f9333e = 0;
            return;
        }
        throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
    }

    public void A() {
        this.f9331c = 0;
        this.f9333e = 0;
        if (!this.f9330b.isEmpty()) {
            this.f9330b.clear();
        }
    }

    public byte[] D() {
        A();
        return this.f9332d;
    }

    public void E(int i10) {
        this.f9333e = i10;
    }

    public byte[] L() {
        int i10 = this.f9331c + this.f9333e;
        if (i10 == 0) {
            return f9328f;
        }
        byte[] bArr = new byte[i10];
        Iterator<byte[]> it = this.f9330b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            byte[] next = it.next();
            int length = next.length;
            System.arraycopy(next, 0, bArr, i11, length);
            i11 += length;
        }
        System.arraycopy(this.f9332d, 0, bArr, i11, this.f9333e);
        int i12 = i11 + this.f9333e;
        if (i12 == i10) {
            if (!this.f9330b.isEmpty()) {
                A();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i10 + ", copied " + i12 + " bytes");
    }

    public void a(int i10) {
        if (this.f9333e >= this.f9332d.length) {
            _allocMore();
        }
        byte[] bArr = this.f9332d;
        int i11 = this.f9333e;
        this.f9333e = i11 + 1;
        bArr[i11] = (byte) i10;
    }

    public void b(int i10) {
        int i11 = this.f9333e;
        int i12 = i11 + 2;
        byte[] bArr = this.f9332d;
        if (i12 < bArr.length) {
            int i13 = i11 + 1;
            bArr[i11] = (byte) (i10 >> 16);
            int i14 = i13 + 1;
            bArr[i13] = (byte) (i10 >> 8);
            this.f9333e = i14 + 1;
            bArr[i14] = (byte) i10;
            return;
        }
        a(i10 >> 16);
        a(i10 >> 8);
        a(i10);
    }

    public void close() {
    }

    public void d(int i10) {
        int i11 = this.f9333e;
        int i12 = i11 + 1;
        byte[] bArr = this.f9332d;
        if (i12 < bArr.length) {
            int i13 = i11 + 1;
            bArr[i11] = (byte) (i10 >> 8);
            this.f9333e = i13 + 1;
            bArr[i13] = (byte) i10;
            return;
        }
        a(i10 >> 8);
        a(i10);
    }

    public void flush() {
    }

    public byte[] g(int i10) {
        this.f9333e = i10;
        return L();
    }

    public byte[] m() {
        _allocMore();
        return this.f9332d;
    }

    public byte[] p() {
        return this.f9332d;
    }

    public int u() {
        return this.f9333e;
    }

    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public ByteArrayBuilder(a aVar) {
        this(aVar, 500);
    }

    public void write(byte[] bArr, int i10, int i11) {
        while (true) {
            int min = Math.min(this.f9332d.length - this.f9333e, i11);
            if (min > 0) {
                System.arraycopy(bArr, i10, this.f9332d, this.f9333e, min);
                i10 += min;
                this.f9333e += min;
                i11 -= min;
            }
            if (i11 > 0) {
                _allocMore();
            } else {
                return;
            }
        }
    }

    public ByteArrayBuilder(int i10) {
        this((a) null, i10);
    }

    public ByteArrayBuilder(a aVar, int i10) {
        this.f9330b = new LinkedList<>();
        this.f9329a = aVar;
        this.f9332d = aVar == null ? new byte[i10] : aVar.a(2);
    }

    public void write(int i10) {
        a(i10);
    }
}
