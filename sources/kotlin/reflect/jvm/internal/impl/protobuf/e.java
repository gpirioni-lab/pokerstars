package kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.q;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f42677a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f42678b;

    /* renamed from: c  reason: collision with root package name */
    private int f42679c;

    /* renamed from: d  reason: collision with root package name */
    private int f42680d;

    /* renamed from: e  reason: collision with root package name */
    private int f42681e;

    /* renamed from: f  reason: collision with root package name */
    private final InputStream f42682f;

    /* renamed from: g  reason: collision with root package name */
    private int f42683g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f42684h;

    /* renamed from: i  reason: collision with root package name */
    private int f42685i;

    /* renamed from: j  reason: collision with root package name */
    private int f42686j;

    /* renamed from: k  reason: collision with root package name */
    private int f42687k;

    /* renamed from: l  reason: collision with root package name */
    private int f42688l;

    /* renamed from: m  reason: collision with root package name */
    private int f42689m;

    /* renamed from: n  reason: collision with root package name */
    private a f42690n;

    private interface a {
        void onRefill();
    }

    private e(InputStream inputStream) {
        this.f42684h = false;
        this.f42686j = Integer.MAX_VALUE;
        this.f42688l = 64;
        this.f42689m = 67108864;
        this.f42690n = null;
        this.f42677a = new byte[4096];
        this.f42679c = 0;
        this.f42681e = 0;
        this.f42685i = 0;
        this.f42682f = inputStream;
        this.f42678b = false;
    }

    public static int B(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int read = inputStream.read();
            if (read != -1) {
                i11 |= (read & 127) << i12;
                if ((read & 128) == 0) {
                    return i11;
                }
                i12 += 7;
            } else {
                throw k.k();
            }
        }
        while (i12 < 64) {
            int read2 = inputStream.read();
            if (read2 == -1) {
                throw k.k();
            } else if ((read2 & 128) == 0) {
                return i11;
            } else {
                i12 += 7;
            }
        }
        throw k.f();
    }

    private void N() {
        int i10 = this.f42679c + this.f42680d;
        this.f42679c = i10;
        int i11 = this.f42685i + i10;
        int i12 = this.f42686j;
        if (i11 > i12) {
            int i13 = i11 - i12;
            this.f42680d = i13;
            this.f42679c = i10 - i13;
            return;
        }
        this.f42680d = 0;
    }

    private void O(int i10) throws IOException {
        if (!T(i10)) {
            throw k.k();
        }
    }

    private void S(int i10) throws IOException {
        if (i10 >= 0) {
            int i11 = this.f42685i;
            int i12 = this.f42681e;
            int i13 = i11 + i12 + i10;
            int i14 = this.f42686j;
            if (i13 <= i14) {
                int i15 = this.f42679c;
                int i16 = i15 - i12;
                this.f42681e = i15;
                O(1);
                while (true) {
                    int i17 = i10 - i16;
                    int i18 = this.f42679c;
                    if (i17 > i18) {
                        i16 += i18;
                        this.f42681e = i18;
                        O(1);
                    } else {
                        this.f42681e = i17;
                        return;
                    }
                }
            } else {
                R((i14 - i11) - i12);
                throw k.k();
            }
        } else {
            throw k.g();
        }
    }

    private boolean T(int i10) throws IOException {
        int i11 = this.f42681e;
        if (i11 + i10 <= this.f42679c) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        } else if (this.f42685i + i11 + i10 > this.f42686j) {
            return false;
        } else {
            a aVar = this.f42690n;
            if (aVar != null) {
                aVar.onRefill();
            }
            if (this.f42682f != null) {
                int i12 = this.f42681e;
                if (i12 > 0) {
                    int i13 = this.f42679c;
                    if (i13 > i12) {
                        byte[] bArr = this.f42677a;
                        System.arraycopy(bArr, i12, bArr, 0, i13 - i12);
                    }
                    this.f42685i += i12;
                    this.f42679c -= i12;
                    this.f42681e = 0;
                }
                InputStream inputStream = this.f42682f;
                byte[] bArr2 = this.f42677a;
                int i14 = this.f42679c;
                int read = inputStream.read(bArr2, i14, bArr2.length - i14);
                if (read == 0 || read < -1 || read > this.f42677a.length) {
                    StringBuilder sb3 = new StringBuilder(102);
                    sb3.append("InputStream#read(byte[]) returned invalid result: ");
                    sb3.append(read);
                    sb3.append("\nThe InputStream implementation is buggy.");
                    throw new IllegalStateException(sb3.toString());
                } else if (read > 0) {
                    this.f42679c += read;
                    if ((this.f42685i + i10) - this.f42689m <= 0) {
                        N();
                        if (this.f42679c >= i10) {
                            return true;
                        }
                        return T(i10);
                    }
                    throw k.j();
                }
            }
            return false;
        }
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    private void d(int i10) throws IOException {
        if (this.f42679c - this.f42681e < i10) {
            O(i10);
        }
    }

    public static e g(InputStream inputStream) {
        return new e(inputStream);
    }

    static e h(p pVar) {
        e eVar = new e(pVar);
        try {
            eVar.j(pVar.size());
            return eVar;
        } catch (k e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    private byte[] x(int i10) throws IOException {
        int i11;
        if (i10 > 0) {
            int i12 = this.f42685i;
            int i13 = this.f42681e;
            int i14 = i12 + i13 + i10;
            int i15 = this.f42686j;
            if (i14 > i15) {
                R((i15 - i12) - i13);
                throw k.k();
            } else if (i10 < 4096) {
                byte[] bArr = new byte[i10];
                int i16 = this.f42679c - i13;
                System.arraycopy(this.f42677a, i13, bArr, 0, i16);
                this.f42681e = this.f42679c;
                int i17 = i10 - i16;
                d(i17);
                System.arraycopy(this.f42677a, 0, bArr, i16, i17);
                this.f42681e = i17;
                return bArr;
            } else {
                int i18 = this.f42679c;
                this.f42685i = i12 + i18;
                this.f42681e = 0;
                this.f42679c = 0;
                int i19 = i18 - i13;
                int i20 = i10 - i19;
                ArrayList<byte[]> arrayList = new ArrayList<>();
                while (i20 > 0) {
                    int min = Math.min(i20, 4096);
                    byte[] bArr2 = new byte[min];
                    int i21 = 0;
                    while (i21 < min) {
                        InputStream inputStream = this.f42682f;
                        if (inputStream == null) {
                            i11 = -1;
                        } else {
                            i11 = inputStream.read(bArr2, i21, min - i21);
                        }
                        if (i11 != -1) {
                            this.f42685i += i11;
                            i21 += i11;
                        } else {
                            throw k.k();
                        }
                    }
                    i20 -= min;
                    arrayList.add(bArr2);
                }
                byte[] bArr3 = new byte[i10];
                System.arraycopy(this.f42677a, i13, bArr3, 0, i19);
                for (byte[] bArr4 : arrayList) {
                    System.arraycopy(bArr4, 0, bArr3, i19, bArr4.length);
                    i19 += bArr4.length;
                }
                return bArr3;
            }
        } else if (i10 == 0) {
            return j.f42726a;
        } else {
            throw k.g();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007a, code lost:
        if (r2[r3] < 0) goto L_0x007c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int A() throws java.io.IOException {
        /*
            r9 = this;
            int r0 = r9.f42681e
            int r1 = r9.f42679c
            if (r1 != r0) goto L_0x0008
            goto L_0x007c
        L_0x0008:
            byte[] r2 = r9.f42677a
            int r3 = r0 + 1
            byte r0 = r2[r0]
            if (r0 < 0) goto L_0x0013
            r9.f42681e = r3
            return r0
        L_0x0013:
            int r1 = r1 - r3
            r4 = 9
            if (r1 >= r4) goto L_0x0019
            goto L_0x007c
        L_0x0019:
            int r1 = r3 + 1
            byte r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            long r3 = (long) r0
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x002d
            r5 = -128(0xffffffffffffff80, double:NaN)
        L_0x0029:
            long r2 = r3 ^ r5
            int r0 = (int) r2
            goto L_0x0082
        L_0x002d:
            int r3 = r1 + 1
            byte r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            long r7 = (long) r0
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 < 0) goto L_0x003f
            r0 = 16256(0x3f80, double:8.0315E-320)
            long r0 = r0 ^ r7
            int r0 = (int) r0
        L_0x003d:
            r1 = r3
            goto L_0x0082
        L_0x003f:
            int r1 = r3 + 1
            byte r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            long r3 = (long) r0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x004f
            r5 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L_0x0029
        L_0x004f:
            int r3 = r1 + 1
            byte r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            long r4 = (long) r0
            r6 = 266354560(0xfe03f80, double:1.315966377E-315)
            long r4 = r4 ^ r6
            int r0 = (int) r4
            if (r1 >= 0) goto L_0x003d
            int r1 = r3 + 1
            byte r3 = r2[r3]
            if (r3 >= 0) goto L_0x0082
            int r3 = r1 + 1
            byte r1 = r2[r1]
            if (r1 >= 0) goto L_0x003d
            int r1 = r3 + 1
            byte r3 = r2[r3]
            if (r3 >= 0) goto L_0x0082
            int r3 = r1 + 1
            byte r1 = r2[r1]
            if (r1 >= 0) goto L_0x003d
            int r1 = r3 + 1
            byte r2 = r2[r3]
            if (r2 >= 0) goto L_0x0082
        L_0x007c:
            long r0 = r9.D()
            int r1 = (int) r0
            return r1
        L_0x0082:
            r9.f42681e = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.e.A():int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b6, code lost:
        if (((long) r2[r0]) < 0) goto L_0x00b8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long C() throws java.io.IOException {
        /*
            r9 = this;
            int r0 = r9.f42681e
            int r1 = r9.f42679c
            if (r1 != r0) goto L_0x0008
            goto L_0x00b8
        L_0x0008:
            byte[] r2 = r9.f42677a
            int r3 = r0 + 1
            byte r0 = r2[r0]
            if (r0 < 0) goto L_0x0014
            r9.f42681e = r3
            long r0 = (long) r0
            return r0
        L_0x0014:
            int r1 = r1 - r3
            r4 = 9
            if (r1 >= r4) goto L_0x001b
            goto L_0x00b8
        L_0x001b:
            int r1 = r3 + 1
            byte r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            long r3 = (long) r0
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x002f
            r5 = -128(0xffffffffffffff80, double:NaN)
        L_0x002b:
            long r2 = r3 ^ r5
            goto L_0x00bf
        L_0x002f:
            int r0 = r1 + 1
            byte r1 = r2[r1]
            int r1 = r1 << 14
            long r7 = (long) r1
            long r3 = r3 ^ r7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L_0x0042
            r1 = 16256(0x3f80, double:8.0315E-320)
        L_0x003d:
            long r2 = r3 ^ r1
            r1 = r0
            goto L_0x00bf
        L_0x0042:
            int r1 = r0 + 1
            byte r0 = r2[r0]
            int r0 = r0 << 21
            long r7 = (long) r0
            long r3 = r3 ^ r7
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x0052
            r5 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L_0x002b
        L_0x0052:
            int r0 = r1 + 1
            byte r1 = r2[r1]
            long r7 = (long) r1
            r1 = 28
            long r7 = r7 << r1
            long r3 = r3 ^ r7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L_0x0063
            r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            goto L_0x003d
        L_0x0063:
            int r1 = r0 + 1
            byte r0 = r2[r0]
            long r7 = (long) r0
            r0 = 35
            long r7 = r7 << r0
            long r3 = r3 ^ r7
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x0076
            r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            goto L_0x002b
        L_0x0076:
            int r0 = r1 + 1
            byte r1 = r2[r1]
            long r7 = (long) r1
            r1 = 42
            long r7 = r7 << r1
            long r3 = r3 ^ r7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L_0x0089
            r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L_0x003d
        L_0x0089:
            int r1 = r0 + 1
            byte r0 = r2[r0]
            long r7 = (long) r0
            r0 = 49
            long r7 = r7 << r0
            long r3 = r3 ^ r7
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x009c
            r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L_0x002b
        L_0x009c:
            int r0 = r1 + 1
            byte r1 = r2[r1]
            long r7 = (long) r1
            r1 = 56
            long r7 = r7 << r1
            long r3 = r3 ^ r7
            r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r3 = r3 ^ r7
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x00bd
            int r1 = r0 + 1
            byte r0 = r2[r0]
            long r7 = (long) r0
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x00be
        L_0x00b8:
            long r0 = r9.D()
            return r0
        L_0x00bd:
            r1 = r0
        L_0x00be:
            r2 = r3
        L_0x00bf:
            r9.f42681e = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.e.C():long");
    }

    /* access modifiers changed from: package-private */
    public long D() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte w10 = w();
            j10 |= ((long) (w10 & Ascii.DEL)) << i10;
            if ((w10 & 128) == 0) {
                return j10;
            }
        }
        throw k.f();
    }

    public int E() throws IOException {
        return y();
    }

    public long F() throws IOException {
        return z();
    }

    public int G() throws IOException {
        return b(A());
    }

    public long H() throws IOException {
        return c(C());
    }

    public String I() throws IOException {
        int A = A();
        int i10 = this.f42679c;
        int i11 = this.f42681e;
        if (A <= i10 - i11 && A > 0) {
            String str = new String(this.f42677a, i11, A, WebComponentsConstants.UTF_8);
            this.f42681e += A;
            return str;
        } else if (A == 0) {
            return "";
        } else {
            return new String(x(A), WebComponentsConstants.UTF_8);
        }
    }

    public String J() throws IOException {
        byte[] bArr;
        int A = A();
        int i10 = this.f42681e;
        if (A <= this.f42679c - i10 && A > 0) {
            bArr = this.f42677a;
            this.f42681e = i10 + A;
        } else if (A == 0) {
            return "";
        } else {
            bArr = x(A);
            i10 = 0;
        }
        if (y.f(bArr, i10, i10 + A)) {
            return new String(bArr, i10, A, WebComponentsConstants.UTF_8);
        }
        throw k.d();
    }

    public int K() throws IOException {
        if (f()) {
            this.f42683g = 0;
            return 0;
        }
        int A = A();
        this.f42683g = A;
        if (z.a(A) != 0) {
            return this.f42683g;
        }
        throw k.c();
    }

    public int L() throws IOException {
        return A();
    }

    public long M() throws IOException {
        return C();
    }

    public boolean P(int i10, f fVar) throws IOException {
        int b10 = z.b(i10);
        if (b10 == 0) {
            long t10 = t();
            fVar.o0(i10);
            fVar.z0(t10);
            return true;
        } else if (b10 == 1) {
            long z10 = z();
            fVar.o0(i10);
            fVar.V(z10);
            return true;
        } else if (b10 == 2) {
            d l10 = l();
            fVar.o0(i10);
            fVar.P(l10);
            return true;
        } else if (b10 == 3) {
            fVar.o0(i10);
            Q(fVar);
            int c10 = z.c(z.a(i10), 4);
            a(c10);
            fVar.o0(c10);
            return true;
        } else if (b10 == 4) {
            return false;
        } else {
            if (b10 == 5) {
                int y10 = y();
                fVar.o0(i10);
                fVar.U(y10);
                return true;
            }
            throw k.e();
        }
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public void Q(kotlin.reflect.jvm.internal.impl.protobuf.f r2) throws java.io.IOException {
        /*
            r1 = this;
        L_0x0000:
            int r0 = r1.K()
            if (r0 == 0) goto L_0x000c
            boolean r0 = r1.P(r0, r2)
            if (r0 != 0) goto L_0x0000
        L_0x000c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.e.Q(kotlin.reflect.jvm.internal.impl.protobuf.f):void");
    }

    public void R(int i10) throws IOException {
        int i11 = this.f42679c;
        int i12 = this.f42681e;
        if (i10 > i11 - i12 || i10 < 0) {
            S(i10);
        } else {
            this.f42681e = i12 + i10;
        }
    }

    public void a(int i10) throws k {
        if (this.f42683g != i10) {
            throw k.b();
        }
    }

    public int e() {
        int i10 = this.f42686j;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f42685i + this.f42681e);
    }

    public boolean f() throws IOException {
        return this.f42681e == this.f42679c && !T(1);
    }

    public void i(int i10) {
        this.f42686j = i10;
        N();
    }

    public int j(int i10) throws k {
        if (i10 >= 0) {
            int i11 = i10 + this.f42685i + this.f42681e;
            int i12 = this.f42686j;
            if (i11 <= i12) {
                this.f42686j = i11;
                N();
                return i12;
            }
            throw k.k();
        }
        throw k.g();
    }

    public boolean k() throws IOException {
        return C() != 0;
    }

    public d l() throws IOException {
        d dVar;
        int A = A();
        int i10 = this.f42679c;
        int i11 = this.f42681e;
        if (A <= i10 - i11 && A > 0) {
            if (!this.f42678b || !this.f42684h) {
                dVar = d.f(this.f42677a, i11, A);
            } else {
                dVar = new c(this.f42677a, this.f42681e, A);
            }
            this.f42681e += A;
            return dVar;
        } else if (A == 0) {
            return d.f42670a;
        } else {
            return new p(x(A));
        }
    }

    public double m() throws IOException {
        return Double.longBitsToDouble(z());
    }

    public int n() throws IOException {
        return A();
    }

    public int o() throws IOException {
        return y();
    }

    public long p() throws IOException {
        return z();
    }

    public float q() throws IOException {
        return Float.intBitsToFloat(y());
    }

    public void r(int i10, q.a aVar, g gVar) throws IOException {
        int i11 = this.f42687k;
        if (i11 < this.f42688l) {
            this.f42687k = i11 + 1;
            aVar.g(this, gVar);
            a(z.c(i10, 4));
            this.f42687k--;
            return;
        }
        throw k.h();
    }

    public int s() throws IOException {
        return A();
    }

    public long t() throws IOException {
        return C();
    }

    public <T extends q> T u(s<T> sVar, g gVar) throws IOException {
        int A = A();
        if (this.f42687k < this.f42688l) {
            int j10 = j(A);
            this.f42687k++;
            T t10 = (q) sVar.c(this, gVar);
            a(0);
            this.f42687k--;
            i(j10);
            return t10;
        }
        throw k.h();
    }

    public void v(q.a aVar, g gVar) throws IOException {
        int A = A();
        if (this.f42687k < this.f42688l) {
            int j10 = j(A);
            this.f42687k++;
            aVar.g(this, gVar);
            a(0);
            this.f42687k--;
            i(j10);
            return;
        }
        throw k.h();
    }

    public byte w() throws IOException {
        if (this.f42681e == this.f42679c) {
            O(1);
        }
        byte[] bArr = this.f42677a;
        int i10 = this.f42681e;
        this.f42681e = i10 + 1;
        return bArr[i10];
    }

    public int y() throws IOException {
        int i10 = this.f42681e;
        if (this.f42679c - i10 < 4) {
            O(4);
            i10 = this.f42681e;
        }
        byte[] bArr = this.f42677a;
        this.f42681e = i10 + 4;
        return ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | (bArr[i10] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16);
    }

    public long z() throws IOException {
        int i10 = this.f42681e;
        if (this.f42679c - i10 < 8) {
            O(8);
            i10 = this.f42681e;
        }
        byte[] bArr = this.f42677a;
        this.f42681e = i10 + 8;
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    private e(p pVar) {
        this.f42684h = false;
        this.f42686j = Integer.MAX_VALUE;
        this.f42688l = 64;
        this.f42689m = 67108864;
        this.f42690n = null;
        this.f42677a = pVar.f42738b;
        int C = pVar.C();
        this.f42681e = C;
        this.f42679c = C + pVar.size();
        this.f42685i = -this.f42681e;
        this.f42682f = null;
        this.f42678b = true;
    }
}
