package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.urbanairship.remotedata.RemoteData;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import net.sf.scuba.smartcards.ISO7816;
import okhttp3.internal.connection.RealConnection;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.jetbrains.annotations.NotNull;

public final class e implements g, f, Cloneable, ByteChannel {

    /* renamed from: a  reason: collision with root package name */
    public x f44221a;

    /* renamed from: b  reason: collision with root package name */
    private long f44222b;

    public static final class a implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public e f44223a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f44224b;

        /* renamed from: c  reason: collision with root package name */
        private x f44225c;

        /* renamed from: d  reason: collision with root package name */
        public long f44226d = -1;

        /* renamed from: e  reason: collision with root package name */
        public byte[] f44227e;

        /* renamed from: f  reason: collision with root package name */
        public int f44228f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f44229g = -1;

        public final x a() {
            return this.f44225c;
        }

        public final int b() {
            boolean z10;
            long j10;
            if (this.f44226d != this.f44223a.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                long j11 = this.f44226d;
                if (j11 == -1) {
                    j10 = 0;
                } else {
                    j10 = j11 + ((long) (this.f44229g - this.f44228f));
                }
                return g(j10);
            }
            throw new IllegalStateException("no more bytes".toString());
        }

        public void close() {
            boolean z10;
            if (this.f44223a != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f44223a = null;
                m((x) null);
                this.f44226d = -1;
                this.f44227e = null;
                this.f44228f = -1;
                this.f44229g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final long d(long j10) {
            boolean z10;
            long j11 = j10;
            e eVar = this.f44223a;
            if (eVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            } else if (this.f44224b) {
                long size = eVar.size();
                int i10 = 1;
                int i11 = (j11 > size ? 1 : (j11 == size ? 0 : -1));
                if (i11 <= 0) {
                    if (j11 >= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        long j12 = size - j11;
                        while (true) {
                            if (j12 <= 0) {
                                break;
                            }
                            x xVar = eVar.f44221a.f44278g;
                            int i12 = xVar.f44274c;
                            long j13 = (long) (i12 - xVar.f44273b);
                            if (j13 > j12) {
                                xVar.f44274c = i12 - ((int) j12);
                                break;
                            }
                            eVar.f44221a = xVar.b();
                            y.b(xVar);
                            j12 -= j13;
                        }
                        m((x) null);
                        this.f44226d = j11;
                        this.f44227e = null;
                        this.f44228f = -1;
                        this.f44229g = -1;
                    } else {
                        throw new IllegalArgumentException(("newSize < 0: " + j11).toString());
                    }
                } else if (i11 > 0) {
                    long j14 = j11 - size;
                    boolean z11 = true;
                    while (j14 > 0) {
                        x Y0 = eVar.Y0(i10);
                        int min = (int) Math.min(j14, (long) (8192 - Y0.f44274c));
                        Y0.f44274c += min;
                        j14 -= (long) min;
                        if (z11) {
                            m(Y0);
                            this.f44226d = size;
                            this.f44227e = Y0.f44272a;
                            int i13 = Y0.f44274c;
                            this.f44228f = i13 - min;
                            this.f44229g = i13;
                            i10 = 1;
                            z11 = false;
                        } else {
                            i10 = 1;
                        }
                    }
                }
                eVar.J0(j11);
                return size;
            } else {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
        }

        public final int g(long j10) {
            x xVar;
            long j11 = j10;
            e eVar = this.f44223a;
            if (eVar != null) {
                int i10 = (j11 > -1 ? 1 : (j11 == -1 ? 0 : -1));
                if (i10 < 0 || j11 > eVar.size()) {
                    throw new ArrayIndexOutOfBoundsException("offset=" + j11 + " > size=" + eVar.size());
                } else if (i10 == 0 || j11 == eVar.size()) {
                    m((x) null);
                    this.f44226d = j11;
                    this.f44227e = null;
                    this.f44228f = -1;
                    this.f44229g = -1;
                    return -1;
                } else {
                    long j12 = 0;
                    long size = eVar.size();
                    x xVar2 = eVar.f44221a;
                    if (a() != null) {
                        long j13 = this.f44226d - ((long) (this.f44228f - a().f44273b));
                        if (j13 > j11) {
                            x xVar3 = xVar2;
                            xVar2 = a();
                            size = j13;
                            xVar = xVar3;
                        } else {
                            long j14 = j13;
                            xVar = a();
                            j12 = j14;
                        }
                    } else {
                        xVar = xVar2;
                    }
                    if (size - j11 > j11 - j12) {
                        while (true) {
                            int i11 = xVar.f44274c;
                            int i12 = xVar.f44273b;
                            if (j11 < ((long) (i11 - i12)) + j12) {
                                break;
                            }
                            j12 += (long) (i11 - i12);
                            xVar = xVar.f44277f;
                        }
                    } else {
                        while (size > j11) {
                            xVar2 = xVar2.f44278g;
                            size -= (long) (xVar2.f44274c - xVar2.f44273b);
                        }
                        j12 = size;
                        xVar = xVar2;
                    }
                    if (this.f44224b && xVar.f44275d) {
                        x f10 = xVar.f();
                        if (eVar.f44221a == xVar) {
                            eVar.f44221a = f10;
                        }
                        xVar = xVar.c(f10);
                        xVar.f44278g.b();
                    }
                    m(xVar);
                    this.f44226d = j11;
                    this.f44227e = xVar.f44272a;
                    int i13 = xVar.f44273b + ((int) (j11 - j12));
                    this.f44228f = i13;
                    int i14 = xVar.f44274c;
                    this.f44229g = i14;
                    return i14 - i13;
                }
            } else {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
        }

        public final void m(x xVar) {
            this.f44225c = xVar;
        }
    }

    public static final class c extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f44231a;

        c(e eVar) {
            this.f44231a = eVar;
        }

        public void close() {
        }

        public void flush() {
        }

        @NotNull
        public String toString() {
            return this.f44231a + ".outputStream()";
        }

        public void write(int i10) {
            this.f44231a.writeByte(i10);
        }

        public void write(@NotNull byte[] bArr, int i10, int i11) {
            this.f44231a.write(bArr, i10, i11);
        }
    }

    public static /* synthetic */ a b0(e eVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = b.d();
        }
        return eVar.a0(aVar);
    }

    @NotNull
    /* renamed from: A */
    public e t() {
        return this;
    }

    public long B(@NotNull h hVar) {
        return W(hVar, 0);
    }

    @NotNull
    /* renamed from: D */
    public e C() {
        return this;
    }

    @NotNull
    public String D0(@NotNull Charset charset) {
        return g0(this.f44222b, charset);
    }

    public final byte E(long j10) {
        b.b(size(), j10, 1);
        x xVar = this.f44221a;
        xVar.getClass();
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                xVar = xVar.f44278g;
                size -= (long) (xVar.f44274c - xVar.f44273b);
            }
            return xVar.f44272a[(int) ((((long) xVar.f44273b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (xVar.f44274c - xVar.f44273b)) + j11;
            if (j12 > j10) {
                return xVar.f44272a[(int) ((((long) xVar.f44273b) + j10) - j11)];
            }
            xVar = xVar.f44277f;
            j11 = j12;
        }
    }

    @NotNull
    public h F0() {
        return n0(size());
    }

    @NotNull
    public String G(long j10) throws EOFException {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long j11 = Long.MAX_VALUE;
            if (j10 != Long.MAX_VALUE) {
                j11 = j10 + 1;
            }
            long L = L((byte) 10, 0, j11);
            if (L != -1) {
                return p003do.a.d(this, L);
            }
            if (j11 < size() && E(j11 - 1) == 13 && E(j11) == 10) {
                return p003do.a.d(this, j11);
            }
            e eVar = new e();
            u(eVar, 0, Math.min((long) 32, size()));
            throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + eVar.F0().q() + 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j10).toString());
    }

    public final void J0(long j10) {
        this.f44222b = j10;
    }

    public long L(byte b10, long j10, long j11) {
        x xVar;
        int i10;
        long j12;
        boolean z10 = false;
        long j13 = 0;
        if (0 <= j10 && j10 <= j11) {
            z10 = true;
        }
        if (z10) {
            if (j11 > size()) {
                j11 = size();
            }
            if (j10 == j11 || (xVar = this.f44221a) == null) {
                return -1;
            }
            if (size() - j10 < j10) {
                j12 = size();
                while (j12 > j10) {
                    xVar = xVar.f44278g;
                    j12 -= (long) (xVar.f44274c - xVar.f44273b);
                }
                while (j12 < j11) {
                    byte[] bArr = xVar.f44272a;
                    int min = (int) Math.min((long) xVar.f44274c, (((long) xVar.f44273b) + j11) - j12);
                    i10 = (int) ((((long) xVar.f44273b) + j10) - j12);
                    while (i10 < min) {
                        if (bArr[i10] != b10) {
                            i10++;
                        }
                    }
                    j12 += (long) (xVar.f44274c - xVar.f44273b);
                    xVar = xVar.f44277f;
                    j10 = j12;
                }
                return -1;
            }
            while (true) {
                long j14 = ((long) (xVar.f44274c - xVar.f44273b)) + j13;
                if (j14 > j10) {
                    break;
                }
                xVar = xVar.f44277f;
                j13 = j14;
            }
            while (j12 < j11) {
                byte[] bArr2 = xVar.f44272a;
                int min2 = (int) Math.min((long) xVar.f44274c, (((long) xVar.f44273b) + j11) - j12);
                int i11 = (int) ((((long) xVar.f44273b) + j10) - j12);
                while (i10 < min2) {
                    if (bArr2[i10] != b10) {
                        i11 = i10 + 1;
                    }
                }
                j13 = j12 + ((long) (xVar.f44274c - xVar.f44273b));
                xVar = xVar.f44277f;
                j10 = j13;
            }
            return -1;
            return ((long) (i10 - xVar.f44273b)) + j12;
        }
        throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
    }

    public boolean P(long j10, @NotNull h hVar) {
        return Y(j10, hVar, 0, hVar.size());
    }

    public long Q0(@NotNull a0 a0Var) throws IOException {
        long size = size();
        if (size > 0) {
            a0Var.write(this, size);
        }
        return size;
    }

    public long T(@NotNull c0 c0Var) throws IOException {
        long j10 = 0;
        while (true) {
            long read = c0Var.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (read == -1) {
                return j10;
            }
            j10 += read;
        }
    }

    @NotNull
    public final h T0() {
        boolean z10;
        if (size() <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return X0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0093, code lost:
        if (r8 != r9) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0095, code lost:
        r15.f44221a = r6.b();
        okio.y.b(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009f, code lost:
        r6.f44273b = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a1, code lost:
        if (r1 != false) goto L_0x00a7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0078 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long U0() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.size()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00b1
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000d:
            okio.x r6 = r15.f44221a
            byte[] r7 = r6.f44272a
            int r8 = r6.f44273b
            int r9 = r6.f44274c
        L_0x0015:
            if (r8 >= r9) goto L_0x0093
            byte r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0024
            r11 = 57
            if (r10 > r11) goto L_0x0024
            int r11 = r10 + -48
            goto L_0x003c
        L_0x0024:
            r11 = 97
            if (r10 < r11) goto L_0x0031
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x0031
            int r11 = r10 + -97
        L_0x002e:
            int r11 = r11 + 10
            goto L_0x003c
        L_0x0031:
            r11 = 65
            if (r10 < r11) goto L_0x0074
            r11 = 70
            if (r10 > r11) goto L_0x0074
            int r11 = r10 + -65
            goto L_0x002e
        L_0x003c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L_0x004c
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L_0x0015
        L_0x004c:
            okio.e r0 = new okio.e
            r0.<init>()
            okio.e r0 = r0.E0(r4)
            okio.e r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.h0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0074:
            if (r0 == 0) goto L_0x0078
            r1 = 1
            goto L_0x0093
        L_0x0078:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = okio.b.j(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0093:
            if (r8 != r9) goto L_0x009f
            okio.x r7 = r6.b()
            r15.f44221a = r7
            okio.y.b(r6)
            goto L_0x00a1
        L_0x009f:
            r6.f44273b = r8
        L_0x00a1:
            if (r1 != 0) goto L_0x00a7
            okio.x r6 = r15.f44221a
            if (r6 != 0) goto L_0x000d
        L_0x00a7:
            long r1 = r15.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.J0(r1)
            return r4
        L_0x00b1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.e.U0():long");
    }

    public long V(@NotNull h hVar, long j10) throws IOException {
        boolean z10;
        boolean z11;
        long j11 = j10;
        if (hVar.size() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long j12 = 0;
            if (j11 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                x xVar = this.f44221a;
                if (xVar != null) {
                    if (size() - j11 < j11) {
                        long size = size();
                        while (size > j11) {
                            xVar = xVar.f44278g;
                            size -= (long) (xVar.f44274c - xVar.f44273b);
                        }
                        byte[] r10 = hVar.r();
                        byte b10 = r10[0];
                        int size2 = hVar.size();
                        long size3 = (size() - ((long) size2)) + 1;
                        while (size < size3) {
                            byte[] bArr = xVar.f44272a;
                            long j13 = size;
                            int min = (int) Math.min((long) xVar.f44274c, (((long) xVar.f44273b) + size3) - size);
                            long j14 = ((long) xVar.f44273b) + j11;
                            long j15 = j13;
                            for (int i10 = (int) (j14 - j15); i10 < min; i10++) {
                                if (bArr[i10] == b10 && p003do.a.c(xVar, i10 + 1, r10, 1, size2)) {
                                    return ((long) (i10 - xVar.f44273b)) + j15;
                                }
                            }
                            size = j15 + ((long) (xVar.f44274c - xVar.f44273b));
                            xVar = xVar.f44277f;
                            j11 = size;
                        }
                    } else {
                        while (true) {
                            long j16 = ((long) (xVar.f44274c - xVar.f44273b)) + j12;
                            if (j16 > j11) {
                                break;
                            }
                            xVar = xVar.f44277f;
                            j12 = j16;
                        }
                        byte[] r11 = hVar.r();
                        byte b11 = r11[0];
                        int size4 = hVar.size();
                        long size5 = (size() - ((long) size4)) + 1;
                        while (j12 < size5) {
                            byte[] bArr2 = xVar.f44272a;
                            long j17 = size5;
                            int min2 = (int) Math.min((long) xVar.f44274c, (((long) xVar.f44273b) + size5) - j12);
                            for (int i11 = (int) ((((long) xVar.f44273b) + j11) - j12); i11 < min2; i11++) {
                                if (bArr2[i11] == b11) {
                                    if (p003do.a.c(xVar, i11 + 1, r11, 1, size4)) {
                                        return ((long) (i11 - xVar.f44273b)) + j12;
                                    }
                                }
                            }
                            j12 += (long) (xVar.f44274c - xVar.f44273b);
                            xVar = xVar.f44277f;
                            j11 = j12;
                            size5 = j17;
                        }
                    }
                }
                return -1;
            }
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        throw new IllegalArgumentException("bytes is empty".toString());
    }

    @NotNull
    public InputStream V0() {
        return new b(this);
    }

    public long W(@NotNull h hVar, long j10) {
        boolean z10;
        int i10;
        long j11;
        int i11;
        int i12;
        long j12 = 0;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            x xVar = this.f44221a;
            if (xVar == null) {
                return -1;
            }
            if (size() - j10 < j10) {
                j11 = size();
                while (j11 > j10) {
                    xVar = xVar.f44278g;
                    j11 -= (long) (xVar.f44274c - xVar.f44273b);
                }
                if (hVar.size() == 2) {
                    byte l10 = hVar.l(0);
                    byte l11 = hVar.l(1);
                    while (j11 < size()) {
                        byte[] bArr = xVar.f44272a;
                        i10 = (int) ((((long) xVar.f44273b) + j10) - j11);
                        int i13 = xVar.f44274c;
                        while (i10 < i13) {
                            byte b10 = bArr[i10];
                            if (!(b10 == l10 || b10 == l11)) {
                                i10++;
                            }
                        }
                        j11 += (long) (xVar.f44274c - xVar.f44273b);
                        xVar = xVar.f44277f;
                        j10 = j11;
                    }
                    return -1;
                }
                byte[] r10 = hVar.r();
                while (j11 < size()) {
                    byte[] bArr2 = xVar.f44272a;
                    i12 = (int) ((((long) xVar.f44273b) + j10) - j11);
                    int i14 = xVar.f44274c;
                    while (i12 < i14) {
                        byte b11 = bArr2[i12];
                        for (byte b12 : r10) {
                            if (b11 == b12) {
                                i11 = xVar.f44273b;
                                return ((long) (i10 - i11)) + j11;
                            }
                        }
                        i12++;
                    }
                    j11 += (long) (xVar.f44274c - xVar.f44273b);
                    xVar = xVar.f44277f;
                    j10 = j11;
                }
                return -1;
            }
            while (true) {
                long j13 = ((long) (xVar.f44274c - xVar.f44273b)) + j12;
                if (j13 > j10) {
                    break;
                }
                xVar = xVar.f44277f;
                j12 = j13;
            }
            if (hVar.size() == 2) {
                byte l12 = hVar.l(0);
                byte l13 = hVar.l(1);
                while (j11 < size()) {
                    byte[] bArr3 = xVar.f44272a;
                    int i15 = (int) ((((long) xVar.f44273b) + j10) - j11);
                    int i16 = xVar.f44274c;
                    while (i10 < i16) {
                        byte b13 = bArr3[i10];
                        if (!(b13 == l12 || b13 == l13)) {
                            i15 = i10 + 1;
                        }
                    }
                    j12 = j11 + ((long) (xVar.f44274c - xVar.f44273b));
                    xVar = xVar.f44277f;
                    j10 = j12;
                }
                return -1;
            }
            byte[] r11 = hVar.r();
            while (j11 < size()) {
                byte[] bArr4 = xVar.f44272a;
                int i17 = (int) ((((long) xVar.f44273b) + j10) - j11);
                int i18 = xVar.f44274c;
                while (i12 < i18) {
                    byte b14 = bArr4[i12];
                    for (byte b15 : r11) {
                        if (b14 == b15) {
                            i11 = xVar.f44273b;
                            return ((long) (i10 - i11)) + j11;
                        }
                    }
                    i17 = i12 + 1;
                }
                j12 = j11 + ((long) (xVar.f44274c - xVar.f44273b));
                xVar = xVar.f44277f;
                j10 = j12;
            }
            return -1;
            i11 = xVar.f44273b;
            return ((long) (i10 - i11)) + j11;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
    }

    public int W0(@NotNull s sVar) {
        int f10 = p003do.a.f(this, sVar, false, 2, (Object) null);
        if (f10 == -1) {
            return -1;
        }
        skip((long) sVar.e()[f10].size());
        return f10;
    }

    @NotNull
    public OutputStream X() {
        return new c(this);
    }

    @NotNull
    public final h X0(int i10) {
        if (i10 == 0) {
            return h.f44233e;
        }
        b.b(size(), 0, (long) i10);
        x xVar = this.f44221a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            int i14 = xVar.f44274c;
            int i15 = xVar.f44273b;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                xVar = xVar.f44277f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[(i13 * 2)];
        x xVar2 = this.f44221a;
        int i16 = 0;
        while (i11 < i10) {
            bArr[i16] = xVar2.f44272a;
            i11 += xVar2.f44274c - xVar2.f44273b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = xVar2.f44273b;
            xVar2.f44275d = true;
            i16++;
            xVar2 = xVar2.f44277f;
        }
        return new z(bArr, iArr);
    }

    public boolean Y(long j10, @NotNull h hVar, int i10, int i11) {
        if (j10 < 0 || i10 < 0 || i11 < 0 || size() - j10 < ((long) i11) || hVar.size() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (E(((long) i12) + j10) != hVar.l(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final x Y0(int i10) {
        boolean z10 = true;
        if (i10 < 1 || i10 > 8192) {
            z10 = false;
        }
        if (z10) {
            x xVar = this.f44221a;
            if (xVar == null) {
                x c10 = y.c();
                this.f44221a = c10;
                c10.f44278g = c10;
                c10.f44277f = c10;
                return c10;
            }
            x xVar2 = xVar.f44278g;
            if (xVar2.f44274c + i10 > 8192 || !xVar2.f44276e) {
                return xVar2.c(y.c());
            }
            return xVar2;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    @NotNull
    public String Z() throws EOFException {
        return G(Long.MAX_VALUE);
    }

    @NotNull
    /* renamed from: Z0 */
    public e O0(@NotNull h hVar) {
        hVar.D(this, 0, hVar.size());
        return this;
    }

    public final void a() {
        skip(size());
    }

    @NotNull
    public final a a0(@NotNull a aVar) {
        return p003do.a.a(this, aVar);
    }

    @NotNull
    public e a1(@NotNull c0 c0Var, long j10) throws IOException {
        while (j10 > 0) {
            long read = c0Var.read(this, j10);
            if (read != -1) {
                j10 -= read;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @NotNull
    /* renamed from: b */
    public e clone() {
        return p();
    }

    @NotNull
    /* renamed from: b1 */
    public e write(@NotNull byte[] bArr) {
        return write(bArr, 0, bArr.length);
    }

    @NotNull
    public e c() {
        return this;
    }

    public int c0() throws EOFException {
        return b.h(readInt());
    }

    @NotNull
    /* renamed from: c1 */
    public e write(@NotNull byte[] bArr, int i10, int i11) {
        long j10 = (long) i11;
        b.b((long) bArr.length, (long) i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            x Y0 = Y0(1);
            int min = Math.min(i12 - i10, 8192 - Y0.f44274c);
            int i13 = i10 + min;
            byte[] unused = l.e(bArr, Y0.f44272a, Y0.f44274c, i10, i13);
            Y0.f44274c += min;
            i10 = i13;
        }
        J0(size() + j10);
        return this;
    }

    public void close() {
    }

    @NotNull
    public byte[] d0(long j10) throws EOFException {
        boolean z10;
        if (j10 < 0 || j10 > 2147483647L) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        } else if (size() >= j10) {
            byte[] bArr = new byte[((int) j10)];
            readFully(bArr);
            return bArr;
        } else {
            throw new EOFException();
        }
    }

    @NotNull
    /* renamed from: d1 */
    public e writeByte(int i10) {
        x Y0 = Y0(1);
        byte[] bArr = Y0.f44272a;
        int i11 = Y0.f44274c;
        Y0.f44274c = i11 + 1;
        bArr[i11] = (byte) i10;
        J0(size() + 1);
        return this;
    }

    @NotNull
    /* renamed from: e1 */
    public e k0(long j10) {
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 == 0) {
            return writeByte(48);
        }
        boolean z10 = false;
        int i11 = 1;
        if (i10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return O("-9223372036854775808");
            }
            z10 = true;
        }
        if (j10 < 100000000) {
            if (j10 < RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) {
                if (j10 < 100) {
                    if (j10 >= 10) {
                        i11 = 2;
                    }
                } else if (j10 < 1000) {
                    i11 = 3;
                } else {
                    i11 = 4;
                }
            } else if (j10 < 1000000) {
                if (j10 < 100000) {
                    i11 = 5;
                } else {
                    i11 = 6;
                }
            } else if (j10 < 10000000) {
                i11 = 7;
            } else {
                i11 = 8;
            }
        } else if (j10 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US) {
            if (j10 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                if (j10 < C.NANOS_PER_SECOND) {
                    i11 = 9;
                } else {
                    i11 = 10;
                }
            } else if (j10 < 100000000000L) {
                i11 = 11;
            } else {
                i11 = 12;
            }
        } else if (j10 < 1000000000000000L) {
            if (j10 < 10000000000000L) {
                i11 = 13;
            } else if (j10 < 100000000000000L) {
                i11 = 14;
            } else {
                i11 = 15;
            }
        } else if (j10 < 100000000000000000L) {
            if (j10 < 10000000000000000L) {
                i11 = 16;
            } else {
                i11 = 17;
            }
        } else if (j10 < 1000000000000000000L) {
            i11 = 18;
        } else {
            i11 = 19;
        }
        if (z10) {
            i11++;
        }
        x Y0 = Y0(i11);
        byte[] bArr = Y0.f44272a;
        int i12 = Y0.f44274c + i11;
        while (j10 != 0) {
            long j11 = (long) 10;
            i12--;
            bArr[i12] = p003do.a.b()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i12 - 1] = 45;
        }
        Y0.f44274c += i11;
        J0(size() + ((long) i11));
        return this;
    }

    /* JADX WARNING: type inference failed for: r21v0, types: [java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L_0x000b
        L_0x0008:
            r2 = 1
            goto L_0x0075
        L_0x000b:
            boolean r4 = r1 instanceof okio.e
            if (r4 != 0) goto L_0x0010
            goto L_0x0075
        L_0x0010:
            long r4 = r20.size()
            okio.e r1 = (okio.e) r1
            long r6 = r1.size()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x001f
            goto L_0x0075
        L_0x001f:
            long r4 = r20.size()
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L_0x002a
            goto L_0x0008
        L_0x002a:
            okio.x r4 = r0.f44221a
            okio.x r1 = r1.f44221a
            int r5 = r4.f44273b
            int r8 = r1.f44273b
            r9 = r6
        L_0x0033:
            long r11 = r20.size()
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 >= 0) goto L_0x0008
            int r11 = r4.f44274c
            int r11 = r11 - r5
            int r12 = r1.f44274c
            int r12 = r12 - r8
            int r11 = java.lang.Math.min(r11, r12)
            long r11 = (long) r11
            r13 = r6
        L_0x0047:
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 >= 0) goto L_0x0063
            byte[] r15 = r4.f44272a
            int r16 = r5 + 1
            byte r5 = r15[r5]
            byte[] r15 = r1.f44272a
            int r17 = r8 + 1
            byte r8 = r15[r8]
            if (r5 == r8) goto L_0x005a
            goto L_0x0075
        L_0x005a:
            r18 = 1
            long r13 = r13 + r18
            r5 = r16
            r8 = r17
            goto L_0x0047
        L_0x0063:
            int r13 = r4.f44274c
            if (r5 != r13) goto L_0x006b
            okio.x r4 = r4.f44277f
            int r5 = r4.f44273b
        L_0x006b:
            int r13 = r1.f44274c
            if (r8 != r13) goto L_0x0073
            okio.x r1 = r1.f44277f
            int r8 = r1.f44273b
        L_0x0073:
            long r9 = r9 + r11
            goto L_0x0033
        L_0x0075:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.e.equals(java.lang.Object):boolean");
    }

    public short f0() throws EOFException {
        return b.i(readShort());
    }

    @NotNull
    /* renamed from: f1 */
    public e E0(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        x Y0 = Y0(i10);
        byte[] bArr = Y0.f44272a;
        int i11 = Y0.f44274c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = p003do.a.b()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        Y0.f44274c += i10;
        J0(size() + ((long) i10));
        return this;
    }

    public void flush() {
    }

    @NotNull
    public String g0(long j10, @NotNull Charset charset) throws EOFException {
        boolean z10;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 < 0 || j10 > 2147483647L) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        } else if (this.f44222b < j10) {
            throw new EOFException();
        } else if (i10 == 0) {
            return "";
        } else {
            x xVar = this.f44221a;
            int i11 = xVar.f44273b;
            if (((long) i11) + j10 > ((long) xVar.f44274c)) {
                return new String(d0(j10), charset);
            }
            int i12 = (int) j10;
            String str = new String(xVar.f44272a, i11, i12, charset);
            int i13 = xVar.f44273b + i12;
            xVar.f44273b = i13;
            this.f44222b -= j10;
            if (i13 == xVar.f44274c) {
                this.f44221a = xVar.b();
                y.b(xVar);
            }
            return str;
        }
    }

    @NotNull
    /* renamed from: g1 */
    public e writeInt(int i10) {
        x Y0 = Y0(4);
        byte[] bArr = Y0.f44272a;
        int i11 = Y0.f44274c;
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >>> 16) & 255);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i10 >>> 8) & 255);
        bArr[i14] = (byte) (i10 & 255);
        Y0.f44274c = i14 + 1;
        J0(size() + 4);
        return this;
    }

    @NotNull
    public String h0() {
        return g0(this.f44222b, kotlin.text.b.f43366b);
    }

    @NotNull
    public e h1(long j10) {
        x Y0 = Y0(8);
        byte[] bArr = Y0.f44272a;
        int i10 = Y0.f44274c;
        int i11 = i10 + 1;
        bArr[i10] = (byte) ((int) ((j10 >>> 56) & 255));
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((int) ((j10 >>> 48) & 255));
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((int) ((j10 >>> 40) & 255));
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((int) ((j10 >>> 32) & 255));
        int i15 = i14 + 1;
        bArr[i14] = (byte) ((int) ((j10 >>> 24) & 255));
        int i16 = i15 + 1;
        bArr[i15] = (byte) ((int) ((j10 >>> 16) & 255));
        int i17 = i16 + 1;
        bArr[i16] = (byte) ((int) ((j10 >>> 8) & 255));
        bArr[i17] = (byte) ((int) (j10 & 255));
        Y0.f44274c = i17 + 1;
        J0(size() + 8);
        return this;
    }

    public int hashCode() {
        x xVar = this.f44221a;
        if (xVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = xVar.f44274c;
            for (int i12 = xVar.f44273b; i12 < i11; i12++) {
                i10 = (i10 * 31) + xVar.f44272a[i12];
            }
            xVar = xVar.f44277f;
        } while (xVar != this.f44221a);
        return i10;
    }

    @NotNull
    /* renamed from: i1 */
    public e writeShort(int i10) {
        x Y0 = Y0(2);
        byte[] bArr = Y0.f44272a;
        int i11 = Y0.f44274c;
        int i12 = i11 + 1;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i12] = (byte) (i10 & 255);
        Y0.f44274c = i12 + 1;
        J0(size() + 2);
        return this;
    }

    public boolean isOpen() {
        return true;
    }

    public void j0(long j10) throws EOFException {
        if (this.f44222b < j10) {
            throw new EOFException();
        }
    }

    @NotNull
    public e j1(@NotNull String str, int i10, int i11, @NotNull Charset charset) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 > str.length()) {
                    z12 = false;
                }
                if (!z12) {
                    throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + str.length()).toString());
                } else if (Intrinsics.a(charset, kotlin.text.b.f43366b)) {
                    return S(str, i10, i11);
                } else {
                    byte[] bytes = str.substring(i10, i11).getBytes(charset);
                    return write(bytes, 0, bytes.length);
                }
            } else {
                throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
            }
        } else {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
    }

    @NotNull
    public e k1(@NotNull String str, @NotNull Charset charset) {
        return j1(str, 0, str.length(), charset);
    }

    @NotNull
    /* renamed from: l1 */
    public e O(@NotNull String str) {
        return S(str, 0, str.length());
    }

    public final long m() {
        long size = size();
        if (size == 0) {
            return 0;
        }
        x xVar = this.f44221a.f44278g;
        int i10 = xVar.f44274c;
        if (i10 < 8192 && xVar.f44276e) {
            size -= (long) (i10 - xVar.f44273b);
        }
        return size;
    }

    @NotNull
    /* renamed from: m1 */
    public e S(@NotNull String str, int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        char c10;
        boolean z13;
        char charAt;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 <= str.length()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    while (i10 < i11) {
                        char charAt2 = str.charAt(i10);
                        if (charAt2 < 128) {
                            x Y0 = Y0(1);
                            byte[] bArr = Y0.f44272a;
                            int i12 = Y0.f44274c - i10;
                            int min = Math.min(i11, 8192 - i12);
                            int i13 = i10 + 1;
                            bArr[i10 + i12] = (byte) charAt2;
                            while (true) {
                                i10 = i13;
                                if (i10 >= min || (charAt = str.charAt(i10)) >= 128) {
                                    int i14 = Y0.f44274c;
                                    int i15 = (i12 + i10) - i14;
                                    Y0.f44274c = i14 + i15;
                                    J0(size() + ((long) i15));
                                } else {
                                    i13 = i10 + 1;
                                    bArr[i10 + i12] = (byte) charAt;
                                }
                            }
                            int i142 = Y0.f44274c;
                            int i152 = (i12 + i10) - i142;
                            Y0.f44274c = i142 + i152;
                            J0(size() + ((long) i152));
                        } else {
                            if (charAt2 < 2048) {
                                x Y02 = Y0(2);
                                byte[] bArr2 = Y02.f44272a;
                                int i16 = Y02.f44274c;
                                bArr2[i16] = (byte) ((charAt2 >> 6) | 192);
                                bArr2[i16 + 1] = (byte) ((charAt2 & '?') | 128);
                                Y02.f44274c = i16 + 2;
                                J0(size() + 2);
                            } else if (charAt2 < 55296 || charAt2 > 57343) {
                                x Y03 = Y0(3);
                                byte[] bArr3 = Y03.f44272a;
                                int i17 = Y03.f44274c;
                                bArr3[i17] = (byte) ((charAt2 >> 12) | 224);
                                bArr3[i17 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr3[i17 + 2] = (byte) ((charAt2 & '?') | 128);
                                Y03.f44274c = i17 + 3;
                                J0(size() + 3);
                            } else {
                                int i18 = i10 + 1;
                                if (i18 < i11) {
                                    c10 = str.charAt(i18);
                                } else {
                                    c10 = 0;
                                }
                                if (charAt2 <= 56319) {
                                    if (56320 > c10 || c10 >= 57344) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z13) {
                                        int i19 = (((charAt2 & 1023) << 10) | (c10 & 1023)) + Ascii.MIN;
                                        x Y04 = Y0(4);
                                        byte[] bArr4 = Y04.f44272a;
                                        int i20 = Y04.f44274c;
                                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                                        Y04.f44274c = i20 + 4;
                                        J0(size() + 4);
                                        i10 += 2;
                                    }
                                }
                                writeByte(63);
                                i10 = i18;
                            }
                            i10++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
    }

    @NotNull
    public h n0(long j10) throws EOFException {
        boolean z10;
        if (j10 < 0 || j10 > 2147483647L) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        } else if (size() < j10) {
            throw new EOFException();
        } else if (j10 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new h(d0(j10));
        } else {
            h X0 = X0((int) j10);
            skip(j10);
            return X0;
        }
    }

    @NotNull
    public e n1(int i10) {
        if (i10 < 128) {
            writeByte(i10);
        } else if (i10 < 2048) {
            x Y0 = Y0(2);
            byte[] bArr = Y0.f44272a;
            int i11 = Y0.f44274c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            Y0.f44274c = i11 + 2;
            J0(size() + 2);
        } else {
            boolean z10 = false;
            if (55296 <= i10 && i10 < 57344) {
                z10 = true;
            }
            if (z10) {
                writeByte(63);
            } else if (i10 < 65536) {
                x Y02 = Y0(3);
                byte[] bArr2 = Y02.f44272a;
                int i12 = Y02.f44274c;
                bArr2[i12] = (byte) ((i10 >> 12) | 224);
                bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
                bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
                Y02.f44274c = i12 + 3;
                J0(size() + 3);
            } else if (i10 <= 1114111) {
                x Y03 = Y0(4);
                byte[] bArr3 = Y03.f44272a;
                int i13 = Y03.f44274c;
                bArr3[i13] = (byte) ((i10 >> 18) | 240);
                bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
                Y03.f44274c = i13 + 4;
                J0(size() + 4);
            } else {
                throw new IllegalArgumentException("Unexpected code point: 0x" + b.k(i10));
            }
        }
        return this;
    }

    @NotNull
    public e o() {
        return this;
    }

    @NotNull
    public final e p() {
        e eVar = new e();
        if (size() != 0) {
            x xVar = this.f44221a;
            x d10 = xVar.d();
            eVar.f44221a = d10;
            d10.f44278g = d10;
            d10.f44277f = d10;
            for (x xVar2 = xVar.f44277f; xVar2 != xVar; xVar2 = xVar2.f44277f) {
                d10.f44278g.c(xVar2.d());
            }
            eVar.J0(size());
        }
        return eVar;
    }

    @NotNull
    public g peek() {
        return p.d(new u(this));
    }

    @NotNull
    public String q0(long j10) throws EOFException {
        return g0(j10, kotlin.text.b.f43366b);
    }

    @NotNull
    public byte[] r0() {
        return d0(size());
    }

    public int read(@NotNull ByteBuffer byteBuffer) throws IOException {
        x xVar = this.f44221a;
        if (xVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), xVar.f44274c - xVar.f44273b);
        byteBuffer.put(xVar.f44272a, xVar.f44273b, min);
        int i10 = xVar.f44273b + min;
        xVar.f44273b = i10;
        this.f44222b -= (long) min;
        if (i10 == xVar.f44274c) {
            this.f44221a = xVar.b();
            y.b(xVar);
        }
        return min;
    }

    public byte readByte() throws EOFException {
        if (size() != 0) {
            x xVar = this.f44221a;
            int i10 = xVar.f44273b;
            int i11 = xVar.f44274c;
            int i12 = i10 + 1;
            byte b10 = xVar.f44272a[i10];
            J0(size() - 1);
            if (i12 == i11) {
                this.f44221a = xVar.b();
                y.b(xVar);
            } else {
                xVar.f44273b = i12;
            }
            return b10;
        }
        throw new EOFException();
    }

    public void readFully(@NotNull byte[] bArr) throws EOFException {
        int i10 = 0;
        while (i10 < bArr.length) {
            int read = read(bArr, i10, bArr.length - i10);
            if (read != -1) {
                i10 += read;
            } else {
                throw new EOFException();
            }
        }
    }

    public int readInt() throws EOFException {
        if (size() >= 4) {
            x xVar = this.f44221a;
            int i10 = xVar.f44273b;
            int i11 = xVar.f44274c;
            if (((long) (i11 - i10)) < 4) {
                return ((readByte() & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | ((readByte() & UnsignedBytes.MAX_VALUE) << 16) | ((readByte() & UnsignedBytes.MAX_VALUE) << 8) | (readByte() & UnsignedBytes.MAX_VALUE);
            }
            byte[] bArr = xVar.f44272a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            byte b10 = ((bArr[i10] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | ((bArr[i12] & UnsignedBytes.MAX_VALUE) << 16);
            int i14 = i13 + 1;
            byte b11 = b10 | ((bArr[i13] & UnsignedBytes.MAX_VALUE) << 8);
            int i15 = i14 + 1;
            byte b12 = b11 | (bArr[i14] & UnsignedBytes.MAX_VALUE);
            J0(size() - 4);
            if (i15 == i11) {
                this.f44221a = xVar.b();
                y.b(xVar);
            } else {
                xVar.f44273b = i15;
            }
            return b12;
        }
        throw new EOFException();
    }

    public long readLong() throws EOFException {
        if (size() >= 8) {
            x xVar = this.f44221a;
            int i10 = xVar.f44273b;
            int i11 = xVar.f44274c;
            if (((long) (i11 - i10)) < 8) {
                return ((((long) readInt()) & BodyPartID.bodyIdMax) << 32) | (BodyPartID.bodyIdMax & ((long) readInt()));
            }
            byte[] bArr = xVar.f44272a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i12]) & 255) << 48) | ((((long) bArr[i13]) & 255) << 40);
            int i15 = i14 + 1;
            long j11 = ((((long) bArr[i14]) & 255) << 32) | j10;
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            long j12 = j11 | ((((long) bArr[i15]) & 255) << 24) | ((((long) bArr[i16]) & 255) << 16);
            int i18 = i17 + 1;
            int i19 = i18 + 1;
            long j13 = j12 | ((((long) bArr[i17]) & 255) << 8) | (((long) bArr[i18]) & 255);
            J0(size() - 8);
            if (i19 == i11) {
                this.f44221a = xVar.b();
                y.b(xVar);
            } else {
                xVar.f44273b = i19;
            }
            return j13;
        }
        throw new EOFException();
    }

    public short readShort() throws EOFException {
        if (size() >= 2) {
            x xVar = this.f44221a;
            int i10 = xVar.f44273b;
            int i11 = xVar.f44274c;
            if (i11 - i10 < 2) {
                return (short) (((readByte() & UnsignedBytes.MAX_VALUE) << 8) | (readByte() & UnsignedBytes.MAX_VALUE));
            }
            byte[] bArr = xVar.f44272a;
            int i12 = i10 + 1;
            int i13 = i12 + 1;
            byte b10 = ((bArr[i10] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i12] & UnsignedBytes.MAX_VALUE);
            J0(size() - 2);
            if (i13 == i11) {
                this.f44221a = xVar.b();
                y.b(xVar);
            } else {
                xVar.f44273b = i13;
            }
            return (short) b10;
        }
        throw new EOFException();
    }

    public boolean request(long j10) {
        return this.f44222b >= j10;
    }

    public final long size() {
        return this.f44222b;
    }

    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            x xVar = this.f44221a;
            if (xVar != null) {
                int min = (int) Math.min(j10, (long) (xVar.f44274c - xVar.f44273b));
                long j11 = (long) min;
                J0(size() - j11);
                j10 -= j11;
                int i10 = xVar.f44273b + min;
                xVar.f44273b = i10;
                if (i10 == xVar.f44274c) {
                    this.f44221a = xVar.b();
                    y.b(xVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @NotNull
    public d0 timeout() {
        return d0.NONE;
    }

    @NotNull
    public String toString() {
        return T0().toString();
    }

    @NotNull
    public final e u(@NotNull e eVar, long j10, long j11) {
        b.b(size(), j10, j11);
        if (j11 != 0) {
            eVar.J0(eVar.size() + j11);
            x xVar = this.f44221a;
            while (true) {
                int i10 = xVar.f44274c;
                int i11 = xVar.f44273b;
                if (j10 < ((long) (i10 - i11))) {
                    break;
                }
                j10 -= (long) (i10 - i11);
                xVar = xVar.f44277f;
            }
            while (j11 > 0) {
                x d10 = xVar.d();
                int i12 = d10.f44273b + ((int) j10);
                d10.f44273b = i12;
                d10.f44274c = Math.min(i12 + ((int) j11), d10.f44274c);
                x xVar2 = eVar.f44221a;
                if (xVar2 == null) {
                    d10.f44278g = d10;
                    d10.f44277f = d10;
                    eVar.f44221a = d10;
                } else {
                    xVar2.f44278g.c(d10);
                }
                j11 -= (long) (d10.f44274c - d10.f44273b);
                xVar = xVar.f44277f;
                j10 = 0;
            }
        }
        return this;
    }

    public boolean u0() {
        return this.f44222b == 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00a1, code lost:
        if (r6 == false) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a3, code lost:
        r14 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a5, code lost:
        r14 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a6, code lost:
        if (r5 >= r14) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b0, code lost:
        if (size() == 0) goto L_0x00dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b2, code lost:
        if (r6 == false) goto L_0x00b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b4, code lost:
        r1 = "Expected a digit";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b7, code lost:
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00dc, code lost:
        throw new java.lang.NumberFormatException(r1 + " but was 0x" + okio.b.j(E(0)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e2, code lost:
        throw new java.io.EOFException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e3, code lost:
        if (r6 == false) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        return -r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        return r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long v0() throws java.io.EOFException {
        /*
            r19 = this;
            r0 = r19
            long r1 = r19.size()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00e8
            r1 = -7
            r5 = 0
            r8 = r3
            r6 = 0
            r7 = 0
        L_0x0012:
            okio.x r10 = r0.f44221a
            byte[] r11 = r10.f44272a
            int r12 = r10.f44273b
            int r13 = r10.f44274c
        L_0x001a:
            if (r12 >= r13) goto L_0x007f
            byte r15 = r11[r12]
            r14 = 48
            if (r15 < r14) goto L_0x006d
            r14 = 57
            if (r15 > r14) goto L_0x006d
            int r14 = 48 - r15
            r16 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r18 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r18 < 0) goto L_0x0040
            if (r18 != 0) goto L_0x0039
            long r3 = (long) r14
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 >= 0) goto L_0x0039
            goto L_0x0040
        L_0x0039:
            r3 = 10
            long r8 = r8 * r3
            long r3 = (long) r14
            long r8 = r8 + r3
            goto L_0x0077
        L_0x0040:
            okio.e r1 = new okio.e
            r1.<init>()
            okio.e r1 = r1.k0(r8)
            okio.e r1 = r1.writeByte(r15)
            if (r6 != 0) goto L_0x0052
            r1.readByte()
        L_0x0052:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number too large: "
            r3.append(r4)
            java.lang.String r1 = r1.h0()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L_0x006d:
            r3 = 45
            if (r15 != r3) goto L_0x007e
            if (r5 != 0) goto L_0x007e
            r3 = 1
            long r1 = r1 - r3
            r6 = 1
        L_0x0077:
            int r12 = r12 + 1
            int r5 = r5 + 1
            r3 = 0
            goto L_0x001a
        L_0x007e:
            r7 = 1
        L_0x007f:
            if (r12 != r13) goto L_0x008b
            okio.x r3 = r10.b()
            r0.f44221a = r3
            okio.y.b(r10)
            goto L_0x008d
        L_0x008b:
            r10.f44273b = r12
        L_0x008d:
            if (r7 != 0) goto L_0x0098
            okio.x r3 = r0.f44221a
            if (r3 != 0) goto L_0x0094
            goto L_0x0098
        L_0x0094:
            r3 = 0
            goto L_0x0012
        L_0x0098:
            long r1 = r19.size()
            long r3 = (long) r5
            long r1 = r1 - r3
            r0.J0(r1)
            if (r6 == 0) goto L_0x00a5
            r14 = 2
            goto L_0x00a6
        L_0x00a5:
            r14 = 1
        L_0x00a6:
            if (r5 >= r14) goto L_0x00e3
            long r1 = r19.size()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00dd
            if (r6 == 0) goto L_0x00b7
            java.lang.String r1 = "Expected a digit"
            goto L_0x00b9
        L_0x00b7:
            java.lang.String r1 = "Expected a digit or '-'"
        L_0x00b9:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = " but was 0x"
            r3.append(r1)
            r4 = 0
            byte r1 = r0.E(r4)
            java.lang.String r1 = okio.b.j(r1)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L_0x00dd:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L_0x00e3:
            if (r6 == 0) goto L_0x00e6
            goto L_0x00e7
        L_0x00e6:
            long r8 = -r8
        L_0x00e7:
            return r8
        L_0x00e8:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.e.v0():long");
    }

    public long y(@NotNull h hVar) throws IOException {
        return V(hVar, 0);
    }

    public void z(@NotNull e eVar, long j10) throws EOFException {
        if (size() >= j10) {
            eVar.write(this, j10);
        } else {
            eVar.write(this, size());
            throw new EOFException();
        }
    }

    public int z0() throws EOFException {
        byte b10;
        int i10;
        byte b11;
        if (size() != 0) {
            byte E = E(0);
            boolean z10 = false;
            if ((E & 128) == 0) {
                b11 = E & Ascii.DEL;
                i10 = 1;
                b10 = 0;
            } else if ((E & ISO7816.INS_CREATE_FILE) == 192) {
                b11 = E & Ascii.US;
                i10 = 2;
                b10 = 128;
            } else if ((E & 240) == 224) {
                b11 = E & 15;
                i10 = 3;
                b10 = 2048;
            } else if ((E & 248) == 240) {
                b11 = E & 7;
                i10 = 4;
                b10 = 65536;
            } else {
                skip(1);
                return 65533;
            }
            long j10 = (long) i10;
            if (size() >= j10) {
                int i11 = 1;
                while (i11 < i10) {
                    long j11 = (long) i11;
                    byte E2 = E(j11);
                    if ((E2 & ISO7816.INS_GET_RESPONSE) == 128) {
                        b11 = (b11 << 6) | (E2 & 63);
                        i11++;
                    } else {
                        skip(j11);
                        return 65533;
                    }
                }
                skip(j10);
                if (b11 > 1114111) {
                    return 65533;
                }
                if (55296 <= b11 && b11 < 57344) {
                    z10 = true;
                }
                if (!z10 && b11 >= b10) {
                    return b11;
                }
                return 65533;
            }
            throw new EOFException("size < " + i10 + ": " + size() + " (to read code point prefixed 0x" + b.j(E) + ')');
        }
        throw new EOFException();
    }

    public static final class b extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f44230a;

        b(e eVar) {
            this.f44230a = eVar;
        }

        public int available() {
            return (int) Math.min(this.f44230a.size(), (long) Integer.MAX_VALUE);
        }

        public void close() {
        }

        public int read() {
            if (this.f44230a.size() > 0) {
                return this.f44230a.readByte() & UnsignedBytes.MAX_VALUE;
            }
            return -1;
        }

        @NotNull
        public String toString() {
            return this.f44230a + ".inputStream()";
        }

        public int read(@NotNull byte[] bArr, int i10, int i11) {
            return this.f44230a.read(bArr, i10, i11);
        }
    }

    public int write(@NotNull ByteBuffer byteBuffer) throws IOException {
        int remaining = byteBuffer.remaining();
        int i10 = remaining;
        while (i10 > 0) {
            x Y0 = Y0(1);
            int min = Math.min(i10, 8192 - Y0.f44274c);
            byteBuffer.get(Y0.f44272a, Y0.f44274c, min);
            i10 -= min;
            Y0.f44274c += min;
        }
        this.f44222b += (long) remaining;
        return remaining;
    }

    public int read(@NotNull byte[] bArr, int i10, int i11) {
        b.b((long) bArr.length, (long) i10, (long) i11);
        x xVar = this.f44221a;
        if (xVar == null) {
            return -1;
        }
        int min = Math.min(i11, xVar.f44274c - xVar.f44273b);
        byte[] bArr2 = xVar.f44272a;
        int i12 = xVar.f44273b;
        byte[] unused = l.e(bArr2, bArr, i10, i12, i12 + min);
        xVar.f44273b += min;
        J0(size() - ((long) min));
        if (xVar.f44273b == xVar.f44274c) {
            this.f44221a = xVar.b();
            y.b(xVar);
        }
        return min;
    }

    public void write(@NotNull e eVar, long j10) {
        if (eVar != this) {
            b.b(eVar.size(), 0, j10);
            while (j10 > 0) {
                if (j10 < ((long) (eVar.f44221a.f44274c - eVar.f44221a.f44273b))) {
                    x xVar = this.f44221a;
                    x xVar2 = xVar != null ? xVar.f44278g : null;
                    if (xVar2 != null && xVar2.f44276e) {
                        if ((((long) xVar2.f44274c) + j10) - ((long) (xVar2.f44275d ? 0 : xVar2.f44273b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            eVar.f44221a.g(xVar2, (int) j10);
                            eVar.J0(eVar.size() - j10);
                            J0(size() + j10);
                            return;
                        }
                    }
                    eVar.f44221a = eVar.f44221a.e((int) j10);
                }
                x xVar3 = eVar.f44221a;
                long j11 = (long) (xVar3.f44274c - xVar3.f44273b);
                eVar.f44221a = xVar3.b();
                x xVar4 = this.f44221a;
                if (xVar4 == null) {
                    this.f44221a = xVar3;
                    xVar3.f44278g = xVar3;
                    xVar3.f44277f = xVar3;
                } else {
                    xVar4.f44278g.c(xVar3).a();
                }
                eVar.J0(eVar.size() - j11);
                J0(size() + j11);
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    public long read(@NotNull e eVar, long j10) {
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        } else if (size() == 0) {
            return -1;
        } else {
            if (j10 > size()) {
                j10 = size();
            }
            eVar.write(this, j10);
            return j10;
        }
    }
}
