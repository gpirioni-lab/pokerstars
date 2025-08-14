package q5;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.primitives.UnsignedBytes;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f13943a = new byte[256];

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f13944b;

    /* renamed from: c  reason: collision with root package name */
    private c f13945c;

    /* renamed from: d  reason: collision with root package name */
    private int f13946d = 0;

    private boolean b() {
        return this.f13945c.f13931b != 0;
    }

    private int d() {
        try {
            return this.f13944b.get() & UnsignedBytes.MAX_VALUE;
        } catch (Exception unused) {
            this.f13945c.f13931b = 1;
            return 0;
        }
    }

    private void e() {
        boolean z10;
        this.f13945c.f13933d.f13919a = n();
        this.f13945c.f13933d.f13920b = n();
        this.f13945c.f13933d.f13921c = n();
        this.f13945c.f13933d.f13922d = n();
        int d10 = d();
        boolean z11 = false;
        if ((d10 & 128) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int pow = (int) Math.pow(2.0d, (double) ((d10 & 7) + 1));
        b bVar = this.f13945c.f13933d;
        if ((d10 & 64) != 0) {
            z11 = true;
        }
        bVar.f13923e = z11;
        if (z10) {
            bVar.f13929k = g(pow);
        } else {
            bVar.f13929k = null;
        }
        this.f13945c.f13933d.f13928j = this.f13944b.position();
        r();
        if (!b()) {
            c cVar = this.f13945c;
            cVar.f13932c++;
            cVar.f13934e.add(cVar.f13933d);
        }
    }

    private void f() {
        int d10 = d();
        this.f13946d = d10;
        if (d10 > 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                try {
                    int i12 = this.f13946d;
                    if (i10 < i12) {
                        i11 = i12 - i10;
                        this.f13944b.get(this.f13943a, i10, i11);
                        i10 += i11;
                    } else {
                        return;
                    }
                } catch (Exception e10) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f13946d, e10);
                    }
                    this.f13945c.f13931b = 1;
                    return;
                }
            }
        }
    }

    @Nullable
    private int[] g(int i10) {
        byte[] bArr = new byte[(i10 * 3)];
        int[] iArr = null;
        try {
            this.f13944b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = i12 + 1;
                int i14 = i13 + 1;
                int i15 = i14 + 1;
                int i16 = i11 + 1;
                iArr[i11] = ((bArr[i12] & UnsignedBytes.MAX_VALUE) << 16) | -16777216 | ((bArr[i13] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i14] & UnsignedBytes.MAX_VALUE);
                i12 = i15;
                i11 = i16;
            }
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f13945c.f13931b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f13945c.f13932c <= i10) {
            int d10 = d();
            if (d10 == 33) {
                int d11 = d();
                if (d11 == 1) {
                    q();
                } else if (d11 == 249) {
                    this.f13945c.f13933d = new b();
                    j();
                } else if (d11 == 254) {
                    q();
                } else if (d11 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f13943a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (d10 == 44) {
                c cVar = this.f13945c;
                if (cVar.f13933d == null) {
                    cVar.f13933d = new b();
                }
                e();
            } else if (d10 != 59) {
                this.f13945c.f13931b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void j() {
        d();
        int d10 = d();
        b bVar = this.f13945c.f13933d;
        int i10 = (d10 & 28) >> 2;
        bVar.f13925g = i10;
        boolean z10 = true;
        if (i10 == 0) {
            bVar.f13925g = 1;
        }
        if ((d10 & 1) == 0) {
            z10 = false;
        }
        bVar.f13924f = z10;
        int n10 = n();
        if (n10 < 2) {
            n10 = 10;
        }
        b bVar2 = this.f13945c.f13933d;
        bVar2.f13927i = n10 * 10;
        bVar2.f13926h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f13945c.f13931b = 1;
            return;
        }
        l();
        if (this.f13945c.f13937h && !b()) {
            c cVar = this.f13945c;
            cVar.f13930a = g(cVar.f13938i);
            c cVar2 = this.f13945c;
            cVar2.f13941l = cVar2.f13930a[cVar2.f13939j];
        }
    }

    private void l() {
        boolean z10;
        this.f13945c.f13935f = n();
        this.f13945c.f13936g = n();
        int d10 = d();
        c cVar = this.f13945c;
        if ((d10 & 128) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        cVar.f13937h = z10;
        cVar.f13938i = (int) Math.pow(2.0d, (double) ((d10 & 7) + 1));
        this.f13945c.f13939j = d();
        this.f13945c.f13940k = d();
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m() {
        /*
            r3 = this;
        L_0x0000:
            r3.f()
            byte[] r0 = r3.f13943a
            r1 = 0
            byte r1 = r0[r1]
            r2 = 1
            if (r1 != r2) goto L_0x001b
            byte r1 = r0[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 2
            byte r0 = r0[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            q5.c r2 = r3.f13945c
            int r0 = r0 << 8
            r0 = r0 | r1
            r2.f13942m = r0
        L_0x001b:
            int r0 = r3.f13946d
            if (r0 <= 0) goto L_0x0025
            boolean r0 = r3.b()
            if (r0 == 0) goto L_0x0000
        L_0x0025:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.d.m():void");
    }

    private int n() {
        return this.f13944b.getShort();
    }

    private void o() {
        this.f13944b = null;
        Arrays.fill(this.f13943a, (byte) 0);
        this.f13945c = new c();
        this.f13946d = 0;
    }

    private void q() {
        int d10;
        do {
            d10 = d();
            this.f13944b.position(Math.min(this.f13944b.position() + d10, this.f13944b.limit()));
        } while (d10 > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f13944b = null;
        this.f13945c = null;
    }

    @NonNull
    public c c() {
        if (this.f13944b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (b()) {
            return this.f13945c;
        } else {
            k();
            if (!b()) {
                h();
                c cVar = this.f13945c;
                if (cVar.f13932c < 0) {
                    cVar.f13931b = 1;
                }
            }
            return this.f13945c;
        }
    }

    public d p(@NonNull ByteBuffer byteBuffer) {
        o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f13944b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f13944b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
