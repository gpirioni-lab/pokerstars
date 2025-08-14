package s5;

import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class g extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f14893c;

    /* renamed from: d  reason: collision with root package name */
    private static final int f14894d;

    /* renamed from: e  reason: collision with root package name */
    private static final int f14895e;

    /* renamed from: a  reason: collision with root package name */
    private final byte f14896a;

    /* renamed from: b  reason: collision with root package name */
    private int f14897b;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, Ascii.DC2, 0, 2, 0, 0, 0, 1, 0};
        f14893c = bArr;
        int length = bArr.length;
        f14894d = length;
        f14895e = length + 2;
    }

    public g(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 < -1 || i10 > 8) {
            throw new IllegalArgumentException("Cannot add invalid orientation: " + i10);
        }
        this.f14896a = (byte) i10;
    }

    public void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    public boolean markSupported() {
        return false;
    }

    public int read() throws IOException {
        int i10;
        int i11;
        int i12 = this.f14897b;
        if (i12 < 2 || i12 > (i11 = f14895e)) {
            i10 = super.read();
        } else if (i12 == i11) {
            i10 = this.f14896a;
        } else {
            i10 = f14893c[i12 - 2] & UnsignedBytes.MAX_VALUE;
        }
        if (i10 != -1) {
            this.f14897b++;
        }
        return i10;
    }

    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    public long skip(long j10) throws IOException {
        long skip = super.skip(j10);
        if (skip > 0) {
            this.f14897b = (int) (((long) this.f14897b) + skip);
        }
        return skip;
    }

    public int read(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f14897b;
        int i14 = f14895e;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f14896a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int min = Math.min(i14 - i13, i11);
            System.arraycopy(f14893c, this.f14897b - 2, bArr, i10, min);
            i12 = min;
        }
        if (i12 > 0) {
            this.f14897b += i12;
        }
        return i12;
    }
}
