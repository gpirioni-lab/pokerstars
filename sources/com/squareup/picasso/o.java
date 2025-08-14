package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

final class o extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f32304a;

    /* renamed from: b  reason: collision with root package name */
    private long f32305b;

    /* renamed from: c  reason: collision with root package name */
    private long f32306c;

    /* renamed from: d  reason: collision with root package name */
    private long f32307d;

    /* renamed from: e  reason: collision with root package name */
    private long f32308e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f32309f;

    /* renamed from: g  reason: collision with root package name */
    private int f32310g;

    o(InputStream inputStream) {
        this(inputStream, 4096);
    }

    private void g(long j10) {
        try {
            long j11 = this.f32306c;
            long j12 = this.f32305b;
            if (j11 >= j12 || j12 > this.f32307d) {
                this.f32306c = j12;
                this.f32304a.mark((int) (j10 - j12));
            } else {
                this.f32304a.reset();
                this.f32304a.mark((int) (j10 - this.f32306c));
                m(this.f32306c, this.f32305b);
            }
            this.f32307d = j10;
        } catch (IOException e10) {
            throw new IllegalStateException("Unable to mark: " + e10);
        }
    }

    private void m(long j10, long j11) throws IOException {
        while (j10 < j11) {
            long skip = this.f32304a.skip(j11 - j10);
            if (skip == 0) {
                if (read() != -1) {
                    skip = 1;
                } else {
                    return;
                }
            }
            j10 += skip;
        }
    }

    public void a(boolean z10) {
        this.f32309f = z10;
    }

    public int available() throws IOException {
        return this.f32304a.available();
    }

    public void b(long j10) throws IOException {
        if (this.f32305b > this.f32307d || j10 < this.f32306c) {
            throw new IOException("Cannot reset");
        }
        this.f32304a.reset();
        m(this.f32306c, j10);
        this.f32305b = j10;
    }

    public void close() throws IOException {
        this.f32304a.close();
    }

    public long d(int i10) {
        long j10 = this.f32305b + ((long) i10);
        if (this.f32307d < j10) {
            g(j10);
        }
        return this.f32305b;
    }

    public void mark(int i10) {
        this.f32308e = d(i10);
    }

    public boolean markSupported() {
        return this.f32304a.markSupported();
    }

    public int read() throws IOException {
        if (!this.f32309f) {
            long j10 = this.f32307d;
            if (this.f32305b + 1 > j10) {
                g(j10 + ((long) this.f32310g));
            }
        }
        int read = this.f32304a.read();
        if (read != -1) {
            this.f32305b++;
        }
        return read;
    }

    public void reset() throws IOException {
        b(this.f32308e);
    }

    public long skip(long j10) throws IOException {
        if (!this.f32309f) {
            long j11 = this.f32305b;
            if (j11 + j10 > this.f32307d) {
                g(j11 + j10 + ((long) this.f32310g));
            }
        }
        long skip = this.f32304a.skip(j10);
        this.f32305b += skip;
        return skip;
    }

    o(InputStream inputStream, int i10) {
        this(inputStream, i10, 1024);
    }

    private o(InputStream inputStream, int i10, int i11) {
        this.f32308e = -1;
        this.f32309f = true;
        this.f32310g = -1;
        this.f32304a = !inputStream.markSupported() ? new BufferedInputStream(inputStream, i10) : inputStream;
        this.f32310g = i11;
    }

    public int read(byte[] bArr) throws IOException {
        if (!this.f32309f) {
            long j10 = this.f32305b;
            if (((long) bArr.length) + j10 > this.f32307d) {
                g(j10 + ((long) bArr.length) + ((long) this.f32310g));
            }
        }
        int read = this.f32304a.read(bArr);
        if (read != -1) {
            this.f32305b += (long) read;
        }
        return read;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f32309f) {
            long j10 = this.f32305b;
            long j11 = (long) i11;
            if (j10 + j11 > this.f32307d) {
                g(j10 + j11 + ((long) this.f32310g));
            }
        }
        int read = this.f32304a.read(bArr, i10, i11);
        if (read != -1) {
            this.f32305b += (long) read;
        }
        return read;
    }
}
