package q5;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.primitives.UnsignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import q5.a;

public class e implements a {

    /* renamed from: u  reason: collision with root package name */
    private static final String f13947u = "e";

    /* renamed from: a  reason: collision with root package name */
    private int[] f13948a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f13949b;

    /* renamed from: c  reason: collision with root package name */
    private final a.C0192a f13950c;

    /* renamed from: d  reason: collision with root package name */
    private ByteBuffer f13951d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f13952e;

    /* renamed from: f  reason: collision with root package name */
    private short[] f13953f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f13954g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f13955h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f13956i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f13957j;

    /* renamed from: k  reason: collision with root package name */
    private int f13958k;

    /* renamed from: l  reason: collision with root package name */
    private c f13959l;

    /* renamed from: m  reason: collision with root package name */
    private Bitmap f13960m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f13961n;

    /* renamed from: o  reason: collision with root package name */
    private int f13962o;

    /* renamed from: p  reason: collision with root package name */
    private int f13963p;

    /* renamed from: q  reason: collision with root package name */
    private int f13964q;

    /* renamed from: r  reason: collision with root package name */
    private int f13965r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private Boolean f13966s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    private Bitmap.Config f13967t;

    public e(@NonNull a.C0192a aVar, c cVar, ByteBuffer byteBuffer, int i10) {
        this(aVar);
        q(cVar, byteBuffer, i10);
    }

    private int i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f13963p + i10; i18++) {
            byte[] bArr = this.f13956i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f13948a[bArr[i18] & UnsignedBytes.MAX_VALUE];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f13963p + i20; i21++) {
            byte[] bArr2 = this.f13956i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f13948a[bArr2[i21] & UnsignedBytes.MAX_VALUE];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void j(b bVar) {
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        b bVar2 = bVar;
        int[] iArr = this.f13957j;
        int i15 = bVar2.f13922d;
        int i16 = this.f13963p;
        int i17 = i15 / i16;
        int i18 = bVar2.f13920b / i16;
        int i19 = bVar2.f13921c / i16;
        int i20 = bVar2.f13919a / i16;
        if (this.f13958k == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i21 = this.f13965r;
        int i22 = this.f13964q;
        byte[] bArr = this.f13956i;
        int[] iArr2 = this.f13948a;
        Boolean bool = this.f13966s;
        int i23 = 8;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1;
        while (i24 < i17) {
            Boolean bool2 = bool;
            if (bVar2.f13923e) {
                if (i25 >= i17) {
                    i10 = i17;
                    int i27 = i26 + 1;
                    if (i27 == 2) {
                        i26 = i27;
                        i25 = 4;
                    } else if (i27 == 3) {
                        i26 = i27;
                        i25 = 2;
                        i23 = 4;
                    } else if (i27 != 4) {
                        i26 = i27;
                    } else {
                        i26 = i27;
                        i25 = 1;
                        i23 = 2;
                    }
                } else {
                    i10 = i17;
                }
                i11 = i25 + i23;
            } else {
                i10 = i17;
                i11 = i25;
                i25 = i24;
            }
            int i28 = i25 + i18;
            if (i16 == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (i28 < i22) {
                int i29 = i28 * i21;
                int i30 = i29 + i20;
                int i31 = i30 + i19;
                int i32 = i29 + i21;
                if (i32 < i31) {
                    i31 = i32;
                }
                i12 = i11;
                int i33 = i24 * i16 * bVar2.f13921c;
                if (z12) {
                    int i34 = i30;
                    while (i34 < i31) {
                        int i35 = i18;
                        int i36 = iArr2[bArr[i33] & UnsignedBytes.MAX_VALUE];
                        if (i36 != 0) {
                            iArr[i34] = i36;
                        } else if (z10 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i33 += i16;
                        i34++;
                        i18 = i35;
                    }
                } else {
                    i14 = i18;
                    int i37 = ((i31 - i30) * i16) + i33;
                    int i38 = i30;
                    while (true) {
                        i13 = i19;
                        if (i38 >= i31) {
                            break;
                        }
                        int i39 = i(i33, i37, bVar2.f13921c);
                        if (i39 != 0) {
                            iArr[i38] = i39;
                        } else if (z10 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i33 += i16;
                        i38++;
                        i19 = i13;
                    }
                    bool = bool2;
                    i24++;
                    i18 = i14;
                    i19 = i13;
                    i17 = i10;
                    i25 = i12;
                }
            } else {
                i12 = i11;
            }
            i14 = i18;
            i13 = i19;
            bool = bool2;
            i24++;
            i18 = i14;
            i19 = i13;
            i17 = i10;
            i25 = i12;
        }
        Boolean bool3 = bool;
        if (this.f13966s == null) {
            if (bool3 == null) {
                z11 = false;
            } else {
                z11 = bool3.booleanValue();
            }
            this.f13966s = Boolean.valueOf(z11);
        }
    }

    private void k(b bVar) {
        boolean z10;
        boolean z11;
        b bVar2 = bVar;
        int[] iArr = this.f13957j;
        int i10 = bVar2.f13922d;
        int i11 = bVar2.f13920b;
        int i12 = bVar2.f13921c;
        int i13 = bVar2.f13919a;
        if (this.f13958k == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i14 = this.f13965r;
        byte[] bArr = this.f13956i;
        int[] iArr2 = this.f13948a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f13921c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int i22 = i10;
                byte b12 = b11 & UnsignedBytes.MAX_VALUE;
                if (b12 != b10) {
                    int i23 = iArr2[b12];
                    if (i23 != 0) {
                        iArr[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                b bVar3 = bVar;
                i10 = i22;
            }
            int i24 = i10;
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f13966s;
        if ((bool == null || !bool.booleanValue()) && (this.f13966s != null || !z10 || b10 == -1)) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f13966s = Boolean.valueOf(z11);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v14, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=short, code=int, for r7v13, types: [short] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void l(q5.b r29) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            if (r1 == 0) goto L_0x000d
            java.nio.ByteBuffer r2 = r0.f13951d
            int r3 = r1.f13928j
            r2.position(r3)
        L_0x000d:
            if (r1 != 0) goto L_0x0016
            q5.c r1 = r0.f13959l
            int r2 = r1.f13935f
            int r1 = r1.f13936g
            goto L_0x001a
        L_0x0016:
            int r2 = r1.f13921c
            int r1 = r1.f13922d
        L_0x001a:
            int r2 = r2 * r1
            byte[] r1 = r0.f13956i
            if (r1 == 0) goto L_0x0023
            int r1 = r1.length
            if (r1 >= r2) goto L_0x002b
        L_0x0023:
            q5.a$a r1 = r0.f13950c
            byte[] r1 = r1.b(r2)
            r0.f13956i = r1
        L_0x002b:
            byte[] r1 = r0.f13956i
            short[] r3 = r0.f13953f
            r4 = 4096(0x1000, float:5.74E-42)
            if (r3 != 0) goto L_0x0037
            short[] r3 = new short[r4]
            r0.f13953f = r3
        L_0x0037:
            short[] r3 = r0.f13953f
            byte[] r5 = r0.f13954g
            if (r5 != 0) goto L_0x0041
            byte[] r5 = new byte[r4]
            r0.f13954g = r5
        L_0x0041:
            byte[] r5 = r0.f13954g
            byte[] r6 = r0.f13955h
            if (r6 != 0) goto L_0x004d
            r6 = 4097(0x1001, float:5.741E-42)
            byte[] r6 = new byte[r6]
            r0.f13955h = r6
        L_0x004d:
            byte[] r6 = r0.f13955h
            int r7 = r28.p()
            r8 = 1
            int r9 = r8 << r7
            int r10 = r9 + 1
            int r11 = r9 + 2
            int r7 = r7 + r8
            int r12 = r8 << r7
            int r12 = r12 - r8
            r13 = 0
            r14 = 0
        L_0x0060:
            if (r14 >= r9) goto L_0x006a
            r3[r14] = r13
            byte r15 = (byte) r14
            r5[r14] = r15
            int r14 = r14 + 1
            goto L_0x0060
        L_0x006a:
            byte[] r14 = r0.f13952e
            r15 = -1
            r23 = r7
            r21 = r11
            r24 = r12
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = -1
            r25 = 0
            r26 = 0
        L_0x0083:
            if (r13 >= r2) goto L_0x014b
            if (r16 != 0) goto L_0x0094
            int r16 = r28.o()
            if (r16 > 0) goto L_0x0092
            r3 = 3
            r0.f13962o = r3
            goto L_0x014b
        L_0x0092:
            r17 = 0
        L_0x0094:
            byte r4 = r14[r17]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r18
            int r19 = r19 + r4
            int r18 = r18 + 8
            int r17 = r17 + 1
            int r16 = r16 + -1
            r4 = r18
            r8 = r21
            r0 = r22
            r15 = r23
            r22 = r7
            r7 = r26
        L_0x00ae:
            if (r4 < r15) goto L_0x0135
            r23 = r11
            r11 = r19 & r24
            int r19 = r19 >> r15
            int r4 = r4 - r15
            if (r11 != r9) goto L_0x00c2
            r24 = r12
            r15 = r22
            r8 = r23
            r11 = r8
            r0 = -1
            goto L_0x00ae
        L_0x00c2:
            if (r11 != r10) goto L_0x00d8
            r18 = r4
            r26 = r7
            r21 = r8
            r7 = r22
            r11 = r23
            r4 = 4096(0x1000, float:5.74E-42)
            r8 = 1
            r22 = r0
            r23 = r15
            r15 = -1
            goto L_0x0147
        L_0x00d8:
            r26 = r4
            r4 = -1
            if (r0 != r4) goto L_0x00ec
            byte r0 = r5[r11]
            r1[r20] = r0
            int r20 = r20 + 1
            int r13 = r13 + 1
            r0 = r11
            r7 = r0
            r11 = r23
            r4 = r26
            goto L_0x00ae
        L_0x00ec:
            if (r11 < r8) goto L_0x00f5
            byte r7 = (byte) r7
            r6[r25] = r7
            int r25 = r25 + 1
            r7 = r0
            goto L_0x00f6
        L_0x00f5:
            r7 = r11
        L_0x00f6:
            if (r7 < r9) goto L_0x0101
            byte r21 = r5[r7]
            r6[r25] = r21
            int r25 = r25 + 1
            short r7 = r3[r7]
            goto L_0x00f6
        L_0x0101:
            byte r7 = r5[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r7
            r1[r20] = r4
        L_0x0108:
            int r20 = r20 + 1
            int r13 = r13 + 1
            if (r25 <= 0) goto L_0x0115
            int r25 = r25 + -1
            byte r27 = r6[r25]
            r1[r20] = r27
            goto L_0x0108
        L_0x0115:
            r27 = r6
            r6 = 4096(0x1000, float:5.74E-42)
            if (r8 >= r6) goto L_0x012c
            short r0 = (short) r0
            r3[r8] = r0
            r5[r8] = r4
            int r8 = r8 + 1
            r0 = r8 & r24
            if (r0 != 0) goto L_0x012c
            if (r8 >= r6) goto L_0x012c
            int r15 = r15 + 1
            int r24 = r24 + r8
        L_0x012c:
            r0 = r11
            r11 = r23
            r4 = r26
            r6 = r27
            goto L_0x00ae
        L_0x0135:
            r26 = r4
            r21 = r8
            r23 = r15
            r18 = r26
            r4 = 4096(0x1000, float:5.74E-42)
            r8 = 1
            r15 = -1
            r26 = r7
            r7 = r22
            r22 = r0
        L_0x0147:
            r0 = r28
            goto L_0x0083
        L_0x014b:
            r13 = r20
            r0 = 0
            java.util.Arrays.fill(r1, r13, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.e.l(q5.b):void");
    }

    private Bitmap n() {
        Bitmap.Config config;
        Boolean bool = this.f13966s;
        if (bool == null || bool.booleanValue()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = this.f13967t;
        }
        Bitmap c10 = this.f13950c.c(this.f13965r, this.f13964q, config);
        c10.setHasAlpha(true);
        return c10;
    }

    private int o() {
        int p10 = p();
        if (p10 <= 0) {
            return p10;
        }
        ByteBuffer byteBuffer = this.f13951d;
        byteBuffer.get(this.f13952e, 0, Math.min(p10, byteBuffer.remaining()));
        return p10;
    }

    private int p() {
        return this.f13951d.get() & UnsignedBytes.MAX_VALUE;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f13957j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f13960m;
            if (bitmap2 != null) {
                this.f13950c.a(bitmap2);
            }
            this.f13960m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f13925g == 3 && this.f13960m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f13925g) > 0) {
            if (i11 == 2) {
                if (!bVar.f13924f) {
                    c cVar = this.f13959l;
                    int i13 = cVar.f13941l;
                    if (bVar.f13929k == null || cVar.f13939j != bVar.f13926h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f13922d;
                int i15 = this.f13963p;
                int i16 = i14 / i15;
                int i17 = bVar2.f13920b / i15;
                int i18 = bVar2.f13921c / i15;
                int i19 = bVar2.f13919a / i15;
                int i20 = this.f13965r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f13965r;
                }
            } else if (i11 == 3 && (bitmap = this.f13960m) != null) {
                int i25 = this.f13965r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f13964q);
            }
        }
        l(bVar);
        if (bVar.f13923e || this.f13963p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f13961n && ((i10 = bVar.f13925g) == 0 || i10 == 1)) {
            if (this.f13960m == null) {
                this.f13960m = n();
            }
            Bitmap bitmap3 = this.f13960m;
            int i26 = this.f13965r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f13964q);
        }
        Bitmap n10 = n();
        int i27 = this.f13965r;
        n10.setPixels(iArr, 0, i27, 0, 0, i27, this.f13964q);
        return n10;
    }

    public int a() {
        return this.f13951d.limit() + this.f13956i.length + (this.f13957j.length * 4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00e3, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized android.graphics.Bitmap b() {
        /*
            r8 = this;
            monitor-enter(r8)
            q5.c r0 = r8.f13959l     // Catch:{ all -> 0x00e4 }
            int r0 = r0.f13932c     // Catch:{ all -> 0x00e4 }
            r1 = 3
            r2 = 1
            if (r0 <= 0) goto L_0x000d
            int r0 = r8.f13958k     // Catch:{ all -> 0x00e4 }
            if (r0 >= 0) goto L_0x0039
        L_0x000d:
            java.lang.String r0 = f13947u     // Catch:{ all -> 0x00e4 }
            boolean r3 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00e4 }
            if (r3 == 0) goto L_0x0037
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e4 }
            r3.<init>()     // Catch:{ all -> 0x00e4 }
            java.lang.String r4 = "Unable to decode frame, frameCount="
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            q5.c r4 = r8.f13959l     // Catch:{ all -> 0x00e4 }
            int r4 = r4.f13932c     // Catch:{ all -> 0x00e4 }
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            java.lang.String r4 = ", framePointer="
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            int r4 = r8.f13958k     // Catch:{ all -> 0x00e4 }
            r3.append(r4)     // Catch:{ all -> 0x00e4 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00e4 }
            android.util.Log.d(r0, r3)     // Catch:{ all -> 0x00e4 }
        L_0x0037:
            r8.f13962o = r2     // Catch:{ all -> 0x00e4 }
        L_0x0039:
            int r0 = r8.f13962o     // Catch:{ all -> 0x00e4 }
            r3 = 0
            if (r0 == r2) goto L_0x00c4
            r4 = 2
            if (r0 != r4) goto L_0x0043
            goto L_0x00c4
        L_0x0043:
            r0 = 0
            r8.f13962o = r0     // Catch:{ all -> 0x00e4 }
            byte[] r5 = r8.f13952e     // Catch:{ all -> 0x00e4 }
            if (r5 != 0) goto L_0x0054
            q5.a$a r5 = r8.f13950c     // Catch:{ all -> 0x00e4 }
            r6 = 255(0xff, float:3.57E-43)
            byte[] r5 = r5.b(r6)     // Catch:{ all -> 0x00e4 }
            r8.f13952e = r5     // Catch:{ all -> 0x00e4 }
        L_0x0054:
            q5.c r5 = r8.f13959l     // Catch:{ all -> 0x00e4 }
            java.util.List<q5.b> r5 = r5.f13934e     // Catch:{ all -> 0x00e4 }
            int r6 = r8.f13958k     // Catch:{ all -> 0x00e4 }
            java.lang.Object r5 = r5.get(r6)     // Catch:{ all -> 0x00e4 }
            q5.b r5 = (q5.b) r5     // Catch:{ all -> 0x00e4 }
            int r6 = r8.f13958k     // Catch:{ all -> 0x00e4 }
            int r6 = r6 - r2
            if (r6 < 0) goto L_0x0070
            q5.c r7 = r8.f13959l     // Catch:{ all -> 0x00e4 }
            java.util.List<q5.b> r7 = r7.f13934e     // Catch:{ all -> 0x00e4 }
            java.lang.Object r6 = r7.get(r6)     // Catch:{ all -> 0x00e4 }
            q5.b r6 = (q5.b) r6     // Catch:{ all -> 0x00e4 }
            goto L_0x0071
        L_0x0070:
            r6 = r3
        L_0x0071:
            int[] r7 = r5.f13929k     // Catch:{ all -> 0x00e4 }
            if (r7 == 0) goto L_0x0076
            goto L_0x007a
        L_0x0076:
            q5.c r7 = r8.f13959l     // Catch:{ all -> 0x00e4 }
            int[] r7 = r7.f13930a     // Catch:{ all -> 0x00e4 }
        L_0x007a:
            r8.f13948a = r7     // Catch:{ all -> 0x00e4 }
            if (r7 != 0) goto L_0x00a0
            java.lang.String r0 = f13947u     // Catch:{ all -> 0x00e4 }
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00e4 }
            if (r1 == 0) goto L_0x009c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e4 }
            r1.<init>()     // Catch:{ all -> 0x00e4 }
            java.lang.String r4 = "No valid color table found for frame #"
            r1.append(r4)     // Catch:{ all -> 0x00e4 }
            int r4 = r8.f13958k     // Catch:{ all -> 0x00e4 }
            r1.append(r4)     // Catch:{ all -> 0x00e4 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00e4 }
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x00e4 }
        L_0x009c:
            r8.f13962o = r2     // Catch:{ all -> 0x00e4 }
            monitor-exit(r8)
            return r3
        L_0x00a0:
            boolean r1 = r5.f13924f     // Catch:{ all -> 0x00e4 }
            if (r1 == 0) goto L_0x00be
            int[] r1 = r8.f13949b     // Catch:{ all -> 0x00e4 }
            int r2 = r7.length     // Catch:{ all -> 0x00e4 }
            java.lang.System.arraycopy(r7, r0, r1, r0, r2)     // Catch:{ all -> 0x00e4 }
            int[] r1 = r8.f13949b     // Catch:{ all -> 0x00e4 }
            r8.f13948a = r1     // Catch:{ all -> 0x00e4 }
            int r2 = r5.f13926h     // Catch:{ all -> 0x00e4 }
            r1[r2] = r0     // Catch:{ all -> 0x00e4 }
            int r0 = r5.f13925g     // Catch:{ all -> 0x00e4 }
            if (r0 != r4) goto L_0x00be
            int r0 = r8.f13958k     // Catch:{ all -> 0x00e4 }
            if (r0 != 0) goto L_0x00be
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x00e4 }
            r8.f13966s = r0     // Catch:{ all -> 0x00e4 }
        L_0x00be:
            android.graphics.Bitmap r0 = r8.r(r5, r6)     // Catch:{ all -> 0x00e4 }
            monitor-exit(r8)
            return r0
        L_0x00c4:
            java.lang.String r0 = f13947u     // Catch:{ all -> 0x00e4 }
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00e4 }
            if (r1 == 0) goto L_0x00e2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e4 }
            r1.<init>()     // Catch:{ all -> 0x00e4 }
            java.lang.String r2 = "Unable to decode frame, status="
            r1.append(r2)     // Catch:{ all -> 0x00e4 }
            int r2 = r8.f13962o     // Catch:{ all -> 0x00e4 }
            r1.append(r2)     // Catch:{ all -> 0x00e4 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00e4 }
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x00e4 }
        L_0x00e2:
            monitor-exit(r8)
            return r3
        L_0x00e4:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.e.b():android.graphics.Bitmap");
    }

    public void c() {
        this.f13958k = (this.f13958k + 1) % this.f13959l.f13932c;
    }

    public void clear() {
        this.f13959l = null;
        byte[] bArr = this.f13956i;
        if (bArr != null) {
            this.f13950c.e(bArr);
        }
        int[] iArr = this.f13957j;
        if (iArr != null) {
            this.f13950c.f(iArr);
        }
        Bitmap bitmap = this.f13960m;
        if (bitmap != null) {
            this.f13950c.a(bitmap);
        }
        this.f13960m = null;
        this.f13951d = null;
        this.f13966s = null;
        byte[] bArr2 = this.f13952e;
        if (bArr2 != null) {
            this.f13950c.e(bArr2);
        }
    }

    public int d() {
        return this.f13959l.f13932c;
    }

    public void e(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.f13967t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    public int f() {
        int i10;
        if (this.f13959l.f13932c <= 0 || (i10 = this.f13958k) < 0) {
            return 0;
        }
        return m(i10);
    }

    public void g() {
        this.f13958k = -1;
    }

    @NonNull
    public ByteBuffer getData() {
        return this.f13951d;
    }

    public int h() {
        return this.f13958k;
    }

    public int m(int i10) {
        if (i10 >= 0) {
            c cVar = this.f13959l;
            if (i10 < cVar.f13932c) {
                return cVar.f13934e.get(i10).f13927i;
            }
        }
        return -1;
    }

    public synchronized void q(@NonNull c cVar, @NonNull ByteBuffer byteBuffer, int i10) {
        if (i10 > 0) {
            int highestOneBit = Integer.highestOneBit(i10);
            this.f13962o = 0;
            this.f13959l = cVar;
            this.f13958k = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f13951d = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.f13951d.order(ByteOrder.LITTLE_ENDIAN);
            this.f13961n = false;
            Iterator<b> it = cVar.f13934e.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().f13925g == 3) {
                        this.f13961n = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f13963p = highestOneBit;
            int i11 = cVar.f13935f;
            this.f13965r = i11 / highestOneBit;
            int i12 = cVar.f13936g;
            this.f13964q = i12 / highestOneBit;
            this.f13956i = this.f13950c.b(i11 * i12);
            this.f13957j = this.f13950c.d(this.f13965r * this.f13964q);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
        }
    }

    public e(@NonNull a.C0192a aVar) {
        this.f13949b = new int[256];
        this.f13967t = Bitmap.Config.ARGB_8888;
        this.f13950c = aVar;
        this.f13959l = new c();
    }
}
