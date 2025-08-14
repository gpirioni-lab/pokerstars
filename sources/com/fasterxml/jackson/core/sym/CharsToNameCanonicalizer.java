package com.fasterxml.jackson.core.sym;

import androidx.camera.view.h;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.e;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;

public final class CharsToNameCanonicalizer {

    /* renamed from: a  reason: collision with root package name */
    private final CharsToNameCanonicalizer f9304a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<b> f9305b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9306c;

    /* renamed from: d  reason: collision with root package name */
    private final int f9307d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f9308e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String[] f9309f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public a[] f9310g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f9311h;

    /* renamed from: i  reason: collision with root package name */
    private int f9312i;

    /* renamed from: j  reason: collision with root package name */
    private int f9313j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f9314k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f9315l;

    /* renamed from: m  reason: collision with root package name */
    private BitSet f9316m;

    static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f9317a;

        /* renamed from: b  reason: collision with root package name */
        public final a f9318b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9319c;

        public a(String str, a aVar) {
            this.f9317a = str;
            this.f9318b = aVar;
            this.f9319c = aVar != null ? 1 + aVar.f9319c : 1;
        }

        public String a(char[] cArr, int i10, int i11) {
            if (this.f9317a.length() != i11) {
                return null;
            }
            int i12 = 0;
            while (this.f9317a.charAt(i12) == cArr[i10 + i12]) {
                i12++;
                if (i12 >= i11) {
                    return this.f9317a;
                }
            }
            return null;
        }
    }

    private CharsToNameCanonicalizer(int i10) {
        this.f9304a = null;
        this.f9306c = i10;
        this.f9308e = true;
        this.f9307d = -1;
        this.f9315l = false;
        this.f9314k = 0;
        this.f9305b = new AtomicReference<>(b.a(64));
    }

    private String _addSymbol(char[] cArr, int i10, int i11, int i12, int i13) {
        if (this.f9315l) {
            g();
            this.f9315l = false;
        } else if (this.f9311h >= this.f9312i) {
            o();
            i13 = _hashToIndex(f(cArr, i10, i11));
        }
        String str = new String(cArr, i10, i11);
        if (JsonFactory.a.INTERN_FIELD_NAMES.enabledIn(this.f9307d)) {
            str = e.f9357b.a(str);
        }
        this.f9311h++;
        String[] strArr = this.f9309f;
        if (strArr[i13] == null) {
            strArr[i13] = str;
        } else {
            int i14 = i13 >> 1;
            a aVar = new a(str, this.f9310g[i14]);
            int i15 = aVar.f9319c;
            if (i15 > 100) {
                _handleSpillOverflow(i14, aVar);
            } else {
                this.f9310g[i14] = aVar;
                this.f9314k = Math.max(i15, this.f9314k);
            }
        }
        return str;
    }

    private String _findSymbol2(char[] cArr, int i10, int i11, a aVar) {
        while (aVar != null) {
            String a10 = aVar.a(cArr, i10, i11);
            if (a10 != null) {
                return a10;
            }
            aVar = aVar.f9318b;
        }
        return null;
    }

    private void _handleSpillOverflow(int i10, a aVar) {
        BitSet bitSet = this.f9316m;
        if (bitSet == null) {
            BitSet bitSet2 = new BitSet();
            this.f9316m = bitSet2;
            bitSet2.set(i10);
        } else if (bitSet.get(i10)) {
            if (JsonFactory.a.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(this.f9307d)) {
                q(100);
            }
            this.f9308e = false;
        } else {
            this.f9316m.set(i10);
        }
        this.f9309f[i10 + i10] = aVar.f9317a;
        this.f9310g[i10] = null;
        this.f9311h -= aVar.f9319c;
        this.f9314k = -1;
    }

    private static int _thresholdSize(int i10) {
        return i10 - (i10 >> 2);
    }

    private void g() {
        String[] strArr = this.f9309f;
        this.f9309f = (String[]) Arrays.copyOf(strArr, strArr.length);
        a[] aVarArr = this.f9310g;
        this.f9310g = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
    }

    public static CharsToNameCanonicalizer h() {
        long currentTimeMillis = System.currentTimeMillis();
        return i((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
    }

    protected static CharsToNameCanonicalizer i(int i10) {
        return new CharsToNameCanonicalizer(i10);
    }

    private void n(b bVar) {
        int i10 = bVar.f9320a;
        b bVar2 = this.f9305b.get();
        if (i10 != bVar2.f9320a) {
            if (i10 > 12000) {
                bVar = b.a(64);
            }
            h.a(this.f9305b, bVar2, bVar);
        }
    }

    private void o() {
        int i10 = r1 + r1;
        if (i10 > 65536) {
            this.f9311h = 0;
            this.f9308e = false;
            this.f9309f = new String[64];
            this.f9310g = new a[32];
            this.f9313j = 63;
            this.f9315l = false;
            return;
        }
        a[] aVarArr = this.f9310g;
        this.f9309f = new String[i10];
        this.f9310g = new a[(i10 >> 1)];
        this.f9313j = i10 - 1;
        this.f9312i = _thresholdSize(i10);
        int i11 = 0;
        int i12 = 0;
        for (String str : this.f9309f) {
            if (str != null) {
                i11++;
                int _hashToIndex = _hashToIndex(e(str));
                String[] strArr = this.f9309f;
                if (strArr[_hashToIndex] == null) {
                    strArr[_hashToIndex] = str;
                } else {
                    int i13 = _hashToIndex >> 1;
                    a aVar = new a(str, this.f9310g[i13]);
                    this.f9310g[i13] = aVar;
                    i12 = Math.max(i12, aVar.f9319c);
                }
            }
        }
        int i14 = r1 >> 1;
        for (int i15 = 0; i15 < i14; i15++) {
            for (a aVar2 = aVarArr[i15]; aVar2 != null; aVar2 = aVar2.f9318b) {
                i11++;
                String str2 = aVar2.f9317a;
                int _hashToIndex2 = _hashToIndex(e(str2));
                String[] strArr2 = this.f9309f;
                if (strArr2[_hashToIndex2] == null) {
                    strArr2[_hashToIndex2] = str2;
                } else {
                    int i16 = _hashToIndex2 >> 1;
                    a aVar3 = new a(str2, this.f9310g[i16]);
                    this.f9310g[i16] = aVar3;
                    i12 = Math.max(i12, aVar3.f9319c);
                }
            }
        }
        this.f9314k = i12;
        this.f9316m = null;
        if (i11 != this.f9311h) {
            throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", new Object[]{Integer.valueOf(this.f9311h), Integer.valueOf(i11)}));
        }
    }

    public int _hashToIndex(int i10) {
        int i11 = i10 + (i10 >>> 15);
        int i12 = i11 ^ (i11 << 7);
        return (i12 + (i12 >>> 3)) & this.f9313j;
    }

    public int e(String str) {
        int length = str.length();
        int i10 = this.f9306c;
        for (int i11 = 0; i11 < length; i11++) {
            i10 = (i10 * 33) + str.charAt(i11);
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public int f(char[] cArr, int i10, int i11) {
        int i12 = this.f9306c;
        int i13 = i11 + i10;
        while (i10 < i13) {
            i12 = (i12 * 33) + cArr[i10];
            i10++;
        }
        if (i12 == 0) {
            return 1;
        }
        return i12;
    }

    public String j(char[] cArr, int i10, int i11, int i12) {
        if (i11 < 1) {
            return "";
        }
        if (!this.f9308e) {
            return new String(cArr, i10, i11);
        }
        int _hashToIndex = _hashToIndex(i12);
        String str = this.f9309f[_hashToIndex];
        if (str != null) {
            if (str.length() == i11) {
                int i13 = 0;
                while (str.charAt(i13) == cArr[i10 + i13]) {
                    i13++;
                    if (i13 == i11) {
                        return str;
                    }
                }
            }
            a aVar = this.f9310g[_hashToIndex >> 1];
            if (aVar != null) {
                String a10 = aVar.a(cArr, i10, i11);
                if (a10 != null) {
                    return a10;
                }
                String _findSymbol2 = _findSymbol2(cArr, i10, i11, aVar.f9318b);
                if (_findSymbol2 != null) {
                    return _findSymbol2;
                }
            }
        }
        return _addSymbol(cArr, i10, i11, i12, _hashToIndex);
    }

    public int k() {
        return this.f9306c;
    }

    public CharsToNameCanonicalizer l(int i10) {
        return new CharsToNameCanonicalizer(this, i10, this.f9306c, this.f9305b.get());
    }

    public boolean m() {
        return !this.f9315l;
    }

    public void p() {
        CharsToNameCanonicalizer charsToNameCanonicalizer;
        if (m() && (charsToNameCanonicalizer = this.f9304a) != null && this.f9308e) {
            charsToNameCanonicalizer.n(new b(this));
            this.f9315l = true;
        }
    }

    /* access modifiers changed from: protected */
    public void q(int i10) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.f9311h + ") now exceeds maximum, " + i10 + " -- suspect a DoS attack based on hash collisions");
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        final int f9320a;

        /* renamed from: b  reason: collision with root package name */
        final int f9321b;

        /* renamed from: c  reason: collision with root package name */
        final String[] f9322c;

        /* renamed from: d  reason: collision with root package name */
        final a[] f9323d;

        public b(int i10, int i11, String[] strArr, a[] aVarArr) {
            this.f9320a = i10;
            this.f9321b = i11;
            this.f9322c = strArr;
            this.f9323d = aVarArr;
        }

        public static b a(int i10) {
            return new b(0, 0, new String[i10], new a[(i10 >> 1)]);
        }

        public b(CharsToNameCanonicalizer charsToNameCanonicalizer) {
            this.f9320a = charsToNameCanonicalizer.f9311h;
            this.f9321b = charsToNameCanonicalizer.f9314k;
            this.f9322c = charsToNameCanonicalizer.f9309f;
            this.f9323d = charsToNameCanonicalizer.f9310g;
        }
    }

    private CharsToNameCanonicalizer(CharsToNameCanonicalizer charsToNameCanonicalizer, int i10, int i11, b bVar) {
        this.f9304a = charsToNameCanonicalizer;
        this.f9306c = i11;
        this.f9305b = null;
        this.f9307d = i10;
        this.f9308e = JsonFactory.a.CANONICALIZE_FIELD_NAMES.enabledIn(i10);
        String[] strArr = bVar.f9322c;
        this.f9309f = strArr;
        this.f9310g = bVar.f9323d;
        this.f9311h = bVar.f9320a;
        this.f9314k = bVar.f9321b;
        int length = strArr.length;
        this.f9312i = _thresholdSize(length);
        this.f9313j = length - 1;
        this.f9315l = true;
    }
}
