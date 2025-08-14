package com.fasterxml.jackson.core.sym;

import androidx.camera.view.h;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.e;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

public final class ByteQuadsCanonicalizer {

    /* renamed from: a  reason: collision with root package name */
    private final ByteQuadsCanonicalizer f9281a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<a> f9282b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9283c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9284d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f9285e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int[] f9286f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f9287g;

    /* renamed from: h  reason: collision with root package name */
    private int f9288h;

    /* renamed from: i  reason: collision with root package name */
    private int f9289i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f9290j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f9291k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String[] f9292l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public int f9293m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f9294n;

    /* renamed from: o  reason: collision with root package name */
    private transient boolean f9295o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f9296p;

    private ByteQuadsCanonicalizer(int i10, boolean z10, int i11, boolean z11) {
        this.f9281a = null;
        this.f9283c = i11;
        this.f9284d = z10;
        this.f9285e = z11;
        int i12 = 16;
        if (i10 < 16) {
            i10 = 16;
        } else if (((i10 - 1) & i10) != 0) {
            while (i12 < i10) {
                i12 += i12;
            }
            i10 = i12;
        }
        this.f9282b = new AtomicReference<>(a.a(i10));
    }

    private int _appendLongName(int[] iArr, int i10) {
        int i11 = this.f9294n;
        int i12 = i11 + i10;
        int[] iArr2 = this.f9286f;
        if (i12 > iArr2.length) {
            this.f9286f = Arrays.copyOf(this.f9286f, this.f9286f.length + Math.max(i12 - iArr2.length, Math.min(4096, this.f9287g)));
        }
        System.arraycopy(iArr, 0, this.f9286f, i11, i10);
        this.f9294n += i10;
        return i11;
    }

    private final int _calcOffset(int i10) {
        return (i10 & (this.f9287g - 1)) << 2;
    }

    static int _calcTertiaryShift(int i10) {
        int i11 = i10 >> 2;
        if (i11 < 64) {
            return 4;
        }
        if (i11 <= 256) {
            return 5;
        }
        return i11 <= 1024 ? 6 : 7;
    }

    private int _findOffsetForAdd(int i10) {
        int _calcOffset = _calcOffset(i10);
        int[] iArr = this.f9286f;
        if (iArr[_calcOffset + 3] == 0) {
            return _calcOffset;
        }
        int i11 = this.f9288h + ((_calcOffset >> 3) << 2);
        if (iArr[i11 + 3] == 0) {
            return i11;
        }
        int i12 = this.f9289i;
        int i13 = this.f9290j;
        int i14 = i12 + ((_calcOffset >> (i13 + 2)) << i13);
        int i15 = (1 << i13) + i14;
        while (i14 < i15) {
            if (iArr[i14 + 3] == 0) {
                return i14;
            }
            i14 += 4;
        }
        int i16 = this.f9293m;
        int i17 = i16 + 4;
        this.f9293m = i17;
        if (i17 >= (this.f9287g << 3)) {
            if (this.f9285e) {
                _reportTooManyCollisions();
            }
            this.f9295o = true;
        }
        return i16;
    }

    private String _findSecondary(int i10, int i11) {
        int i12 = this.f9289i;
        int i13 = this.f9290j;
        int i14 = i12 + ((i10 >> (i13 + 2)) << i13);
        int[] iArr = this.f9286f;
        int i15 = (1 << i13) + i14;
        while (i14 < i15) {
            int i16 = iArr[i14 + 3];
            if (i11 == iArr[i14] && 1 == i16) {
                return this.f9292l[i14 >> 2];
            }
            if (i16 == 0) {
                return null;
            }
            i14 += 4;
        }
        for (int _spilloverStart = _spilloverStart(); _spilloverStart < this.f9293m; _spilloverStart += 4) {
            if (i11 == iArr[_spilloverStart] && 1 == iArr[_spilloverStart + 3]) {
                return this.f9292l[_spilloverStart >> 2];
            }
        }
        return null;
    }

    private final int _spilloverStart() {
        int i10 = this.f9287g;
        return (i10 << 3) - i10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r6[r7] == r0[r8]) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        r8 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        r7 = r3 + 1;
        r4 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002f, code lost:
        if (r6[r3] == r0[r8]) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0032, code lost:
        r8 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0035, code lost:
        r3 = r7 + 1;
        r4 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003d, code lost:
        if (r6[r7] == r0[r8]) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003f, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0040, code lost:
        r8 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0043, code lost:
        r7 = r3 + 1;
        r4 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004b, code lost:
        if (r6[r3] == r0[r8]) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004d, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004e, code lost:
        r8 = r7 + 1;
        r3 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0056, code lost:
        if (r6[r7] == r0[r4]) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0058, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0059, code lost:
        r7 = r8 + 1;
        r4 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0061, code lost:
        if (r6[r8] == r0[r3]) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0063, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0068, code lost:
        if (r6[r7] == r0[r4]) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006a, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x006b, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        r3 = r7 + 1;
        r4 = r8 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean _verifyLongName(int[] r6, int r7, int r8) {
        /*
            r5 = this;
            int[] r0 = r5.f9286f
            r1 = 0
            r2 = 1
            switch(r7) {
                case 4: goto L_0x0042;
                case 5: goto L_0x0034;
                case 6: goto L_0x0026;
                case 7: goto L_0x0018;
                case 8: goto L_0x000c;
                default: goto L_0x0007;
            }
        L_0x0007:
            boolean r6 = r5._verifyLongName2(r6, r7, r8)
            return r6
        L_0x000c:
            r7 = r6[r1]
            int r3 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L_0x0015
            return r1
        L_0x0015:
            r8 = r3
            r7 = 1
            goto L_0x0019
        L_0x0018:
            r7 = 0
        L_0x0019:
            int r3 = r7 + 1
            r7 = r6[r7]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L_0x0024
            return r1
        L_0x0024:
            r8 = r4
            goto L_0x0027
        L_0x0026:
            r3 = 0
        L_0x0027:
            int r7 = r3 + 1
            r3 = r6[r3]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r3 == r8) goto L_0x0032
            return r1
        L_0x0032:
            r8 = r4
            goto L_0x0035
        L_0x0034:
            r7 = 0
        L_0x0035:
            int r3 = r7 + 1
            r7 = r6[r7]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L_0x0040
            return r1
        L_0x0040:
            r8 = r4
            goto L_0x0043
        L_0x0042:
            r3 = 0
        L_0x0043:
            int r7 = r3 + 1
            r3 = r6[r3]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r3 == r8) goto L_0x004e
            return r1
        L_0x004e:
            int r8 = r7 + 1
            r7 = r6[r7]
            int r3 = r4 + 1
            r4 = r0[r4]
            if (r7 == r4) goto L_0x0059
            return r1
        L_0x0059:
            int r7 = r8 + 1
            r8 = r6[r8]
            int r4 = r3 + 1
            r3 = r0[r3]
            if (r8 == r3) goto L_0x0064
            return r1
        L_0x0064:
            r6 = r6[r7]
            r7 = r0[r4]
            if (r6 == r7) goto L_0x006b
            return r1
        L_0x006b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer._verifyLongName(int[], int, int):boolean");
    }

    private boolean _verifyLongName2(int[] iArr, int i10, int i11) {
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            int i14 = i11 + 1;
            if (iArr[i12] != this.f9286f[i11]) {
                return false;
            }
            if (i13 >= i10) {
                return true;
            }
            i12 = i13;
            i11 = i14;
        }
    }

    private void _verifyNeedForRehash() {
        if (this.f9291k > (this.f9287g >> 1)) {
            int _spilloverStart = (this.f9293m - _spilloverStart()) >> 2;
            int i10 = this.f9291k;
            if (_spilloverStart > ((i10 + 1) >> 7) || ((double) i10) > ((double) this.f9287g) * 0.8d) {
                this.f9295o = true;
            }
        }
    }

    private void _verifySharing() {
        if (this.f9296p) {
            int[] iArr = this.f9286f;
            this.f9286f = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = this.f9292l;
            this.f9292l = (String[]) Arrays.copyOf(strArr, strArr.length);
            this.f9296p = false;
            _verifyNeedForRehash();
        }
        if (this.f9295o) {
            x();
        }
    }

    public static ByteQuadsCanonicalizer m() {
        long currentTimeMillis = System.currentTimeMillis();
        return n((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
    }

    protected static ByteQuadsCanonicalizer n(int i10) {
        return new ByteQuadsCanonicalizer(64, true, i10, true);
    }

    private void u(a aVar) {
        int i10 = aVar.f9298b;
        a aVar2 = this.f9282b.get();
        if (i10 != aVar2.f9298b) {
            if (i10 > 6000) {
                aVar = a.a(64);
            }
            h.a(this.f9282b, aVar2, aVar);
        }
    }

    private void v(boolean z10) {
        this.f9291k = 0;
        this.f9293m = _spilloverStart();
        this.f9294n = this.f9287g << 3;
        if (z10) {
            Arrays.fill(this.f9286f, 0);
            Arrays.fill(this.f9292l, (Object) null);
        }
    }

    private void x() {
        this.f9295o = false;
        this.f9296p = false;
        int[] iArr = this.f9286f;
        String[] strArr = this.f9292l;
        int i10 = this.f9287g;
        int i11 = this.f9291k;
        int i12 = i10 + i10;
        int i13 = this.f9293m;
        if (i12 > 65536) {
            v(true);
            return;
        }
        this.f9286f = new int[(iArr.length + (i10 << 3))];
        this.f9287g = i12;
        int i14 = i12 << 2;
        this.f9288h = i14;
        this.f9289i = i14 + (i14 >> 1);
        this.f9290j = _calcTertiaryShift(i12);
        this.f9292l = new String[(strArr.length << 1)];
        v(false);
        int[] iArr2 = new int[16];
        int i15 = 0;
        for (int i16 = 0; i16 < i13; i16 += 4) {
            int i17 = iArr[i16 + 3];
            if (i17 != 0) {
                i15++;
                String str = strArr[i16 >> 2];
                if (i17 == 1) {
                    iArr2[0] = iArr[i16];
                    h(str, iArr2, 1);
                } else if (i17 == 2) {
                    iArr2[0] = iArr[i16];
                    iArr2[1] = iArr[i16 + 1];
                    h(str, iArr2, 2);
                } else if (i17 != 3) {
                    if (i17 > iArr2.length) {
                        iArr2 = new int[i17];
                    }
                    System.arraycopy(iArr, iArr[i16 + 1], iArr2, 0, i17);
                    h(str, iArr2, i17);
                } else {
                    iArr2[0] = iArr[i16];
                    iArr2[1] = iArr[i16 + 1];
                    iArr2[2] = iArr[i16 + 2];
                    h(str, iArr2, 3);
                }
            }
        }
        if (i15 != i11) {
            throw new IllegalStateException("Failed rehash(): old count=" + i11 + ", copyCount=" + i15);
        }
    }

    public int A() {
        return (this.f9293m - _spilloverStart()) >> 2;
    }

    public int B() {
        int i10 = this.f9289i + 3;
        int i11 = this.f9287g + i10;
        int i12 = 0;
        while (i10 < i11) {
            if (this.f9286f[i10] != 0) {
                i12++;
            }
            i10 += 4;
        }
        return i12;
    }

    public int C() {
        int i10 = this.f9287g << 3;
        int i11 = 0;
        for (int i12 = 3; i12 < i10; i12 += 4) {
            if (this.f9286f[i12] != 0) {
                i11++;
            }
        }
        return i11;
    }

    /* access modifiers changed from: protected */
    public void _reportTooManyCollisions() {
        if (this.f9287g > 1024) {
            throw new IllegalStateException("Spill-over slots in symbol table with " + this.f9291k + " entries, hash area of " + this.f9287g + " slots is now full (all " + (this.f9287g >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
        }
    }

    public String h(String str, int[] iArr, int i10) {
        int i11;
        _verifySharing();
        if (this.f9284d) {
            str = e.f9357b.a(str);
        }
        if (i10 == 1) {
            i11 = _findOffsetForAdd(i(iArr[0]));
            int[] iArr2 = this.f9286f;
            iArr2[i11] = iArr[0];
            iArr2[i11 + 3] = 1;
        } else if (i10 == 2) {
            i11 = _findOffsetForAdd(j(iArr[0], iArr[1]));
            int[] iArr3 = this.f9286f;
            iArr3[i11] = iArr[0];
            iArr3[i11 + 1] = iArr[1];
            iArr3[i11 + 3] = 2;
        } else if (i10 != 3) {
            int l10 = l(iArr, i10);
            i11 = _findOffsetForAdd(l10);
            this.f9286f[i11] = l10;
            int _appendLongName = _appendLongName(iArr, i10);
            int[] iArr4 = this.f9286f;
            iArr4[i11 + 1] = _appendLongName;
            iArr4[i11 + 3] = i10;
        } else {
            int _findOffsetForAdd = _findOffsetForAdd(k(iArr[0], iArr[1], iArr[2]));
            int[] iArr5 = this.f9286f;
            iArr5[_findOffsetForAdd] = iArr[0];
            iArr5[_findOffsetForAdd + 1] = iArr[1];
            iArr5[_findOffsetForAdd + 2] = iArr[2];
            iArr5[_findOffsetForAdd + 3] = 3;
            i11 = _findOffsetForAdd;
        }
        this.f9292l[i11 >> 2] = str;
        this.f9291k++;
        _verifyNeedForRehash();
        return str;
    }

    public int i(int i10) {
        int i11 = i10 ^ this.f9283c;
        int i12 = i11 + (i11 >>> 16);
        int i13 = i12 ^ (i12 << 3);
        return i13 + (i13 >>> 12);
    }

    public int j(int i10, int i11) {
        int i12 = i10 + (i10 >>> 15);
        int i13 = ((i12 ^ (i12 >>> 9)) + (i11 * 33)) ^ this.f9283c;
        int i14 = i13 + (i13 >>> 16);
        int i15 = i14 ^ (i14 >>> 4);
        return i15 + (i15 << 3);
    }

    public int k(int i10, int i11, int i12) {
        int i13 = i10 ^ this.f9283c;
        int i14 = (((i13 + (i13 >>> 9)) * 31) + i11) * 33;
        int i15 = (i14 + (i14 >>> 15)) ^ i12;
        int i16 = i15 + (i15 >>> 4);
        int i17 = i16 + (i16 >>> 15);
        return i17 ^ (i17 << 9);
    }

    public int l(int[] iArr, int i10) {
        if (i10 >= 4) {
            int i11 = iArr[0] ^ this.f9283c;
            int i12 = i11 + (i11 >>> 9) + iArr[1];
            int i13 = ((i12 + (i12 >>> 15)) * 33) ^ iArr[2];
            int i14 = i13 + (i13 >>> 4);
            for (int i15 = 3; i15 < i10; i15++) {
                int i16 = iArr[i15];
                i14 += i16 ^ (i16 >> 21);
            }
            int i17 = i14 * 65599;
            int i18 = i17 + (i17 >>> 19);
            return (i18 << 5) ^ i18;
        }
        throw new IllegalArgumentException();
    }

    public String o(int i10) {
        int _calcOffset = _calcOffset(i(i10));
        int[] iArr = this.f9286f;
        int i11 = iArr[_calcOffset + 3];
        if (i11 == 1) {
            if (iArr[_calcOffset] == i10) {
                return this.f9292l[_calcOffset >> 2];
            }
        } else if (i11 == 0) {
            return null;
        }
        int i12 = this.f9288h + ((_calcOffset >> 3) << 2);
        int i13 = iArr[i12 + 3];
        if (i13 == 1) {
            if (iArr[i12] == i10) {
                return this.f9292l[i12 >> 2];
            }
        } else if (i13 == 0) {
            return null;
        }
        return _findSecondary(_calcOffset, i10);
    }

    public String p(int i10, int i11) {
        int _calcOffset = _calcOffset(j(i10, i11));
        int[] iArr = this.f9286f;
        int i12 = iArr[_calcOffset + 3];
        if (i12 == 2) {
            if (i10 == iArr[_calcOffset] && i11 == iArr[_calcOffset + 1]) {
                return this.f9292l[_calcOffset >> 2];
            }
        } else if (i12 == 0) {
            return null;
        }
        int i13 = this.f9288h + ((_calcOffset >> 3) << 2);
        int i14 = iArr[i13 + 3];
        if (i14 == 2) {
            if (i10 == iArr[i13] && i11 == iArr[i13 + 1]) {
                return this.f9292l[i13 >> 2];
            }
        } else if (i14 == 0) {
            return null;
        }
        return _findSecondary(_calcOffset, i10, i11);
    }

    public String q(int i10, int i11, int i12) {
        int _calcOffset = _calcOffset(k(i10, i11, i12));
        int[] iArr = this.f9286f;
        int i13 = iArr[_calcOffset + 3];
        if (i13 == 3) {
            if (i10 == iArr[_calcOffset] && iArr[_calcOffset + 1] == i11 && iArr[_calcOffset + 2] == i12) {
                return this.f9292l[_calcOffset >> 2];
            }
        } else if (i13 == 0) {
            return null;
        }
        int i14 = this.f9288h + ((_calcOffset >> 3) << 2);
        int i15 = iArr[i14 + 3];
        if (i15 == 3) {
            if (i10 == iArr[i14] && iArr[i14 + 1] == i11 && iArr[i14 + 2] == i12) {
                return this.f9292l[i14 >> 2];
            }
        } else if (i15 == 0) {
            return null;
        }
        return _findSecondary(_calcOffset, i10, i11, i12);
    }

    public String r(int[] iArr, int i10) {
        if (i10 >= 4) {
            int l10 = l(iArr, i10);
            int _calcOffset = _calcOffset(l10);
            int[] iArr2 = this.f9286f;
            int i11 = iArr2[_calcOffset + 3];
            if (l10 == iArr2[_calcOffset] && i11 == i10 && _verifyLongName(iArr, i10, iArr2[_calcOffset + 1])) {
                return this.f9292l[_calcOffset >> 2];
            }
            if (i11 == 0) {
                return null;
            }
            int i12 = this.f9288h + ((_calcOffset >> 3) << 2);
            int i13 = iArr2[i12 + 3];
            if (l10 == iArr2[i12] && i13 == i10 && _verifyLongName(iArr, i10, iArr2[i12 + 1])) {
                return this.f9292l[i12 >> 2];
            }
            return _findSecondary(_calcOffset, l10, iArr, i10);
        } else if (i10 == 1) {
            return o(iArr[0]);
        } else {
            if (i10 == 2) {
                return p(iArr[0], iArr[1]);
            }
            if (i10 != 3) {
                return "";
            }
            return q(iArr[0], iArr[1], iArr[2]);
        }
    }

    public ByteQuadsCanonicalizer s(int i10) {
        return new ByteQuadsCanonicalizer(this, JsonFactory.a.INTERN_FIELD_NAMES.enabledIn(i10), this.f9283c, JsonFactory.a.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(i10), this.f9282b.get());
    }

    public boolean t() {
        return !this.f9296p;
    }

    public String toString() {
        int w10 = w();
        int z10 = z();
        int B = B();
        int A = A();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", new Object[]{ByteQuadsCanonicalizer.class.getName(), Integer.valueOf(this.f9291k), Integer.valueOf(this.f9287g), Integer.valueOf(w10), Integer.valueOf(z10), Integer.valueOf(B), Integer.valueOf(A), Integer.valueOf(w10 + z10 + B + A), Integer.valueOf(C())});
    }

    public int w() {
        int i10 = this.f9288h;
        int i11 = 0;
        for (int i12 = 3; i12 < i10; i12 += 4) {
            if (this.f9286f[i12] != 0) {
                i11++;
            }
        }
        return i11;
    }

    public void y() {
        if (this.f9281a != null && t()) {
            this.f9281a.u(new a(this));
            this.f9296p = true;
        }
    }

    public int z() {
        int i10 = this.f9289i;
        int i11 = 0;
        for (int i12 = this.f9288h + 3; i12 < i10; i12 += 4) {
            if (this.f9286f[i12] != 0) {
                i11++;
            }
        }
        return i11;
    }

    private ByteQuadsCanonicalizer(ByteQuadsCanonicalizer byteQuadsCanonicalizer, boolean z10, int i10, boolean z11, a aVar) {
        this.f9281a = byteQuadsCanonicalizer;
        this.f9283c = i10;
        this.f9284d = z10;
        this.f9285e = z11;
        this.f9282b = null;
        this.f9291k = aVar.f9298b;
        int i11 = aVar.f9297a;
        this.f9287g = i11;
        int i12 = i11 << 2;
        this.f9288h = i12;
        this.f9289i = i12 + (i12 >> 1);
        this.f9290j = aVar.f9299c;
        this.f9286f = aVar.f9300d;
        this.f9292l = aVar.f9301e;
        this.f9293m = aVar.f9302f;
        this.f9294n = aVar.f9303g;
        this.f9295o = false;
        this.f9296p = true;
    }

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f9297a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9298b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9299c;

        /* renamed from: d  reason: collision with root package name */
        public final int[] f9300d;

        /* renamed from: e  reason: collision with root package name */
        public final String[] f9301e;

        /* renamed from: f  reason: collision with root package name */
        public final int f9302f;

        /* renamed from: g  reason: collision with root package name */
        public final int f9303g;

        public a(int i10, int i11, int i12, int[] iArr, String[] strArr, int i13, int i14) {
            this.f9297a = i10;
            this.f9298b = i11;
            this.f9299c = i12;
            this.f9300d = iArr;
            this.f9301e = strArr;
            this.f9302f = i13;
            this.f9303g = i14;
        }

        public static a a(int i10) {
            int i11 = i10 << 3;
            return new a(i10, 0, ByteQuadsCanonicalizer._calcTertiaryShift(i10), new int[i11], new String[(i10 << 1)], i11 - i10, i11);
        }

        public a(ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
            this.f9297a = byteQuadsCanonicalizer.f9287g;
            this.f9298b = byteQuadsCanonicalizer.f9291k;
            this.f9299c = byteQuadsCanonicalizer.f9290j;
            this.f9300d = byteQuadsCanonicalizer.f9286f;
            this.f9301e = byteQuadsCanonicalizer.f9292l;
            this.f9302f = byteQuadsCanonicalizer.f9293m;
            this.f9303g = byteQuadsCanonicalizer.f9294n;
        }
    }

    private String _findSecondary(int i10, int i11, int i12) {
        int i13 = this.f9289i;
        int i14 = this.f9290j;
        int i15 = i13 + ((i10 >> (i14 + 2)) << i14);
        int[] iArr = this.f9286f;
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            int i17 = iArr[i15 + 3];
            if (i11 == iArr[i15] && i12 == iArr[i15 + 1] && 2 == i17) {
                return this.f9292l[i15 >> 2];
            }
            if (i17 == 0) {
                return null;
            }
            i15 += 4;
        }
        for (int _spilloverStart = _spilloverStart(); _spilloverStart < this.f9293m; _spilloverStart += 4) {
            if (i11 == iArr[_spilloverStart] && i12 == iArr[_spilloverStart + 1] && 2 == iArr[_spilloverStart + 3]) {
                return this.f9292l[_spilloverStart >> 2];
            }
        }
        return null;
    }

    private String _findSecondary(int i10, int i11, int i12, int i13) {
        int i14 = this.f9289i;
        int i15 = this.f9290j;
        int i16 = i14 + ((i10 >> (i15 + 2)) << i15);
        int[] iArr = this.f9286f;
        int i17 = (1 << i15) + i16;
        while (i16 < i17) {
            int i18 = iArr[i16 + 3];
            if (i11 == iArr[i16] && i12 == iArr[i16 + 1] && i13 == iArr[i16 + 2] && 3 == i18) {
                return this.f9292l[i16 >> 2];
            }
            if (i18 == 0) {
                return null;
            }
            i16 += 4;
        }
        for (int _spilloverStart = _spilloverStart(); _spilloverStart < this.f9293m; _spilloverStart += 4) {
            if (i11 == iArr[_spilloverStart] && i12 == iArr[_spilloverStart + 1] && i13 == iArr[_spilloverStart + 2] && 3 == iArr[_spilloverStart + 3]) {
                return this.f9292l[_spilloverStart >> 2];
            }
        }
        return null;
    }

    private String _findSecondary(int i10, int i11, int[] iArr, int i12) {
        int i13 = this.f9289i;
        int i14 = this.f9290j;
        int i15 = i13 + ((i10 >> (i14 + 2)) << i14);
        int[] iArr2 = this.f9286f;
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            int i17 = iArr2[i15 + 3];
            if (i11 == iArr2[i15] && i12 == i17 && _verifyLongName(iArr, i12, iArr2[i15 + 1])) {
                return this.f9292l[i15 >> 2];
            }
            if (i17 == 0) {
                return null;
            }
            i15 += 4;
        }
        for (int _spilloverStart = _spilloverStart(); _spilloverStart < this.f9293m; _spilloverStart += 4) {
            if (i11 == iArr2[_spilloverStart] && i12 == iArr2[_spilloverStart + 3] && _verifyLongName(iArr, i12, iArr2[_spilloverStart + 1])) {
                return this.f9292l[_spilloverStart >> 2];
            }
        }
        return null;
    }
}
