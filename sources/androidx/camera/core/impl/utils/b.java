package androidx.camera.core.impl.utils;

import androidx.annotation.RequiresApi;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

@RequiresApi
class b extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    final OutputStream f2403a;

    /* renamed from: b  reason: collision with root package name */
    private ByteOrder f2404b;

    b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f2403a = outputStream;
        this.f2404b = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.f2404b = byteOrder;
    }

    public void b(int i10) throws IOException {
        this.f2403a.write(i10);
    }

    public void d(int i10) throws IOException {
        ByteOrder byteOrder = this.f2404b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f2403a.write((i10 >>> 0) & 255);
            this.f2403a.write((i10 >>> 8) & 255);
            this.f2403a.write((i10 >>> 16) & 255);
            this.f2403a.write((i10 >>> 24) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f2403a.write((i10 >>> 24) & 255);
            this.f2403a.write((i10 >>> 16) & 255);
            this.f2403a.write((i10 >>> 8) & 255);
            this.f2403a.write((i10 >>> 0) & 255);
        }
    }

    public void g(short s10) throws IOException {
        ByteOrder byteOrder = this.f2404b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f2403a.write((s10 >>> 0) & 255);
            this.f2403a.write((s10 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f2403a.write((s10 >>> 8) & 255);
            this.f2403a.write((s10 >>> 0) & 255);
        }
    }

    public void m(long j10) throws IOException {
        d((int) j10);
    }

    public void p(int i10) throws IOException {
        g((short) i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.f2403a.write(bArr);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f2403a.write(bArr, i10, i11);
    }
}
