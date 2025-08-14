package s5;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.OutputStream;
import v5.b;

public final class c extends OutputStream {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f14886a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f14887b;

    /* renamed from: c  reason: collision with root package name */
    private b f14888c;

    /* renamed from: d  reason: collision with root package name */
    private int f14889d;

    public c(@NonNull OutputStream outputStream, @NonNull b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i10 = this.f14889d;
        if (i10 > 0) {
            this.f14886a.write(this.f14887b, 0, i10);
            this.f14889d = 0;
        }
    }

    private void b() throws IOException {
        if (this.f14889d == this.f14887b.length) {
            a();
        }
    }

    private void release() {
        byte[] bArr = this.f14887b;
        if (bArr != null) {
            this.f14888c.put(bArr);
            this.f14887b = null;
        }
    }

    /* JADX INFO: finally extract failed */
    public void close() throws IOException {
        try {
            flush();
            this.f14886a.close();
            release();
        } catch (Throwable th2) {
            this.f14886a.close();
            throw th2;
        }
    }

    public void flush() throws IOException {
        a();
        this.f14886a.flush();
    }

    public void write(int i10) throws IOException {
        byte[] bArr = this.f14887b;
        int i11 = this.f14889d;
        this.f14889d = i11 + 1;
        bArr[i11] = (byte) i10;
        b();
    }

    @VisibleForTesting
    c(@NonNull OutputStream outputStream, b bVar, int i10) {
        this.f14886a = outputStream;
        this.f14888c = bVar;
        this.f14887b = (byte[]) bVar.e(i10, byte[].class);
    }

    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public void write(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f14889d;
            if (i15 != 0 || i13 < this.f14887b.length) {
                int min = Math.min(i13, this.f14887b.length - i15);
                System.arraycopy(bArr, i14, this.f14887b, this.f14889d, min);
                this.f14889d += min;
                i12 += min;
                b();
            } else {
                this.f14886a.write(bArr, i14, i13);
                return;
            }
        } while (i12 < i11);
    }
}
