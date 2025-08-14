package com.fasterxml.jackson.core.io;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;

public final class MergedStream extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final IOContext f9136a;

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f9137b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f9138c;

    /* renamed from: d  reason: collision with root package name */
    private int f9139d;

    /* renamed from: e  reason: collision with root package name */
    private final int f9140e;

    public MergedStream(IOContext iOContext, InputStream inputStream, byte[] bArr, int i10, int i11) {
        this.f9136a = iOContext;
        this.f9137b = inputStream;
        this.f9138c = bArr;
        this.f9139d = i10;
        this.f9140e = i11;
    }

    private void _free() {
        byte[] bArr = this.f9138c;
        if (bArr != null) {
            this.f9138c = null;
            IOContext iOContext = this.f9136a;
            if (iOContext != null) {
                iOContext.o(bArr);
            }
        }
    }

    public int available() throws IOException {
        if (this.f9138c != null) {
            return this.f9140e - this.f9139d;
        }
        return this.f9137b.available();
    }

    public void close() throws IOException {
        _free();
        this.f9137b.close();
    }

    public void mark(int i10) {
        if (this.f9138c == null) {
            this.f9137b.mark(i10);
        }
    }

    public boolean markSupported() {
        return this.f9138c == null && this.f9137b.markSupported();
    }

    public int read() throws IOException {
        byte[] bArr = this.f9138c;
        if (bArr == null) {
            return this.f9137b.read();
        }
        int i10 = this.f9139d;
        int i11 = i10 + 1;
        this.f9139d = i11;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (i11 >= this.f9140e) {
            _free();
        }
        return b10;
    }

    public void reset() throws IOException {
        if (this.f9138c == null) {
            this.f9137b.reset();
        }
    }

    public long skip(long j10) throws IOException {
        long j11;
        if (this.f9138c != null) {
            int i10 = this.f9140e;
            int i11 = this.f9139d;
            long j12 = (long) (i10 - i11);
            if (j12 > j10) {
                this.f9139d = i11 + ((int) j10);
                return j10;
            }
            _free();
            j11 = j12 + 0;
            j10 -= j12;
        } else {
            j11 = 0;
        }
        if (j10 > 0) {
            return j11 + this.f9137b.skip(j10);
        }
        return j11;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2 = this.f9138c;
        if (bArr2 == null) {
            return this.f9137b.read(bArr, i10, i11);
        }
        int i12 = this.f9140e;
        int i13 = this.f9139d;
        int i14 = i12 - i13;
        if (i11 > i14) {
            i11 = i14;
        }
        System.arraycopy(bArr2, i13, bArr, i10, i11);
        int i15 = this.f9139d + i11;
        this.f9139d = i15;
        if (i15 >= this.f9140e) {
            _free();
        }
        return i11;
    }
}
