package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.io.NumberInput;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public final class l {

    /* renamed from: l  reason: collision with root package name */
    static final char[] f9371l = new char[0];

    /* renamed from: a  reason: collision with root package name */
    private final a f9372a;

    /* renamed from: b  reason: collision with root package name */
    private char[] f9373b;

    /* renamed from: c  reason: collision with root package name */
    private int f9374c;

    /* renamed from: d  reason: collision with root package name */
    private int f9375d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<char[]> f9376e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f9377f;

    /* renamed from: g  reason: collision with root package name */
    private int f9378g;

    /* renamed from: h  reason: collision with root package name */
    private char[] f9379h;

    /* renamed from: i  reason: collision with root package name */
    private int f9380i;

    /* renamed from: j  reason: collision with root package name */
    private String f9381j;

    /* renamed from: k  reason: collision with root package name */
    private char[] f9382k;

    public l(a aVar) {
        this.f9372a = aVar;
    }

    private char[] C() {
        int i10;
        String str = this.f9381j;
        if (str != null) {
            return str.toCharArray();
        }
        int i11 = this.f9374c;
        if (i11 >= 0) {
            int i12 = this.f9375d;
            if (i12 < 1) {
                return f9371l;
            }
            if (i11 == 0) {
                return Arrays.copyOf(this.f9373b, i12);
            }
            return Arrays.copyOfRange(this.f9373b, i11, i12 + i11);
        }
        int F = F();
        if (F < 1) {
            return f9371l;
        }
        char[] e10 = e(F);
        ArrayList<char[]> arrayList = this.f9376e;
        if (arrayList != null) {
            int size = arrayList.size();
            i10 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                char[] cArr = this.f9376e.get(i13);
                int length = cArr.length;
                System.arraycopy(cArr, 0, e10, i10, length);
                i10 += length;
            }
        } else {
            i10 = 0;
        }
        System.arraycopy(this.f9379h, 0, e10, i10, this.f9380i);
        return e10;
    }

    private void G(int i10) {
        int i11 = this.f9375d;
        this.f9375d = 0;
        char[] cArr = this.f9373b;
        this.f9373b = null;
        int i12 = this.f9374c;
        this.f9374c = -1;
        int i13 = i10 + i11;
        char[] cArr2 = this.f9379h;
        if (cArr2 == null || i13 > cArr2.length) {
            this.f9379h = d(i13);
        }
        if (i11 > 0) {
            System.arraycopy(cArr, i12, this.f9379h, 0, i11);
        }
        this.f9378g = 0;
        this.f9380i = i11;
    }

    private char[] d(int i10) {
        a aVar = this.f9372a;
        if (aVar != null) {
            return aVar.d(2, i10);
        }
        return new char[Math.max(i10, 1000)];
    }

    private char[] e(int i10) {
        return new char[i10];
    }

    private void f() {
        this.f9377f = false;
        this.f9376e.clear();
        this.f9378g = 0;
        this.f9380i = 0;
    }

    private void n(int i10) {
        if (this.f9376e == null) {
            this.f9376e = new ArrayList<>();
        }
        char[] cArr = this.f9379h;
        this.f9377f = true;
        this.f9376e.add(cArr);
        this.f9378g += cArr.length;
        this.f9380i = 0;
        int length = cArr.length;
        int i11 = length + (length >> 1);
        if (i11 < 1000) {
            i11 = 1000;
        } else if (i11 > 262144) {
            i11 = 262144;
        }
        this.f9379h = e(i11);
    }

    public void A(char[] cArr, int i10, int i11) {
        this.f9381j = null;
        this.f9382k = null;
        this.f9373b = cArr;
        this.f9374c = i10;
        this.f9375d = i11;
        if (this.f9377f) {
            f();
        }
    }

    public void B(String str) {
        this.f9373b = null;
        this.f9374c = -1;
        this.f9375d = 0;
        this.f9381j = str;
        this.f9382k = null;
        if (this.f9377f) {
            f();
        }
        this.f9380i = 0;
    }

    public String D(int i10) {
        String str;
        this.f9380i = i10;
        if (this.f9378g > 0) {
            return l();
        }
        if (i10 == 0) {
            str = "";
        } else {
            str = new String(this.f9379h, 0, i10);
        }
        this.f9381j = str;
        return str;
    }

    public void E(int i10) {
        this.f9380i = i10;
    }

    public int F() {
        if (this.f9374c >= 0) {
            return this.f9375d;
        }
        char[] cArr = this.f9382k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f9381j;
        if (str != null) {
            return str.length();
        }
        return this.f9378g + this.f9380i;
    }

    public void a(char c10) {
        if (this.f9374c >= 0) {
            G(16);
        }
        this.f9381j = null;
        this.f9382k = null;
        char[] cArr = this.f9379h;
        if (this.f9380i >= cArr.length) {
            n(1);
            cArr = this.f9379h;
        }
        int i10 = this.f9380i;
        this.f9380i = i10 + 1;
        cArr[i10] = c10;
    }

    public void b(String str, int i10, int i11) {
        if (this.f9374c >= 0) {
            G(i11);
        }
        this.f9381j = null;
        this.f9382k = null;
        char[] cArr = this.f9379h;
        int length = cArr.length;
        int i12 = this.f9380i;
        int i13 = length - i12;
        if (i13 >= i11) {
            str.getChars(i10, i10 + i11, cArr, i12);
            this.f9380i += i11;
            return;
        }
        if (i13 > 0) {
            int i14 = i10 + i13;
            str.getChars(i10, i14, cArr, i12);
            i11 -= i13;
            i10 = i14;
        }
        while (true) {
            n(i11);
            int min = Math.min(this.f9379h.length, i11);
            int i15 = i10 + min;
            str.getChars(i10, i15, this.f9379h, 0);
            this.f9380i += min;
            i11 -= min;
            if (i11 > 0) {
                i10 = i15;
            } else {
                return;
            }
        }
    }

    public void c(char[] cArr, int i10, int i11) {
        if (this.f9374c >= 0) {
            G(i11);
        }
        this.f9381j = null;
        this.f9382k = null;
        char[] cArr2 = this.f9379h;
        int length = cArr2.length;
        int i12 = this.f9380i;
        int i13 = length - i12;
        if (i13 >= i11) {
            System.arraycopy(cArr, i10, cArr2, i12, i11);
            this.f9380i += i11;
            return;
        }
        if (i13 > 0) {
            System.arraycopy(cArr, i10, cArr2, i12, i13);
            i10 += i13;
            i11 -= i13;
        }
        do {
            n(i11);
            int min = Math.min(this.f9379h.length, i11);
            System.arraycopy(cArr, i10, this.f9379h, 0, min);
            this.f9380i += min;
            i10 += min;
            i11 -= min;
        } while (i11 > 0);
    }

    public char[] g() {
        char[] cArr = this.f9382k;
        if (cArr != null) {
            return cArr;
        }
        char[] C = C();
        this.f9382k = C;
        return C;
    }

    public BigDecimal h() throws NumberFormatException {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.f9382k;
        if (cArr3 != null) {
            return NumberInput.f(cArr3);
        }
        int i10 = this.f9374c;
        if (i10 >= 0 && (cArr2 = this.f9373b) != null) {
            return NumberInput.g(cArr2, i10, this.f9375d);
        }
        if (this.f9378g != 0 || (cArr = this.f9379h) == null) {
            return NumberInput.f(g());
        }
        return NumberInput.g(cArr, 0, this.f9380i);
    }

    public double i() throws NumberFormatException {
        return NumberInput.h(l());
    }

    public int j(boolean z10) {
        char[] cArr;
        int i10 = this.f9374c;
        if (i10 < 0 || (cArr = this.f9373b) == null) {
            if (z10) {
                return -NumberInput.j(this.f9379h, 1, this.f9380i - 1);
            }
            return NumberInput.j(this.f9379h, 0, this.f9380i);
        } else if (z10) {
            return -NumberInput.j(cArr, i10 + 1, this.f9375d - 1);
        } else {
            return NumberInput.j(cArr, i10, this.f9375d);
        }
    }

    public long k(boolean z10) {
        char[] cArr;
        int i10 = this.f9374c;
        if (i10 < 0 || (cArr = this.f9373b) == null) {
            if (z10) {
                return -NumberInput.l(this.f9379h, 1, this.f9380i - 1);
            }
            return NumberInput.l(this.f9379h, 0, this.f9380i);
        } else if (z10) {
            return -NumberInput.l(cArr, i10 + 1, this.f9375d - 1);
        } else {
            return NumberInput.l(cArr, i10, this.f9375d);
        }
    }

    public String l() {
        if (this.f9381j == null) {
            char[] cArr = this.f9382k;
            if (cArr != null) {
                this.f9381j = new String(cArr);
            } else {
                int i10 = this.f9374c;
                String str = "";
                if (i10 >= 0) {
                    int i11 = this.f9375d;
                    if (i11 < 1) {
                        this.f9381j = str;
                        return str;
                    }
                    this.f9381j = new String(this.f9373b, i10, i11);
                } else {
                    int i12 = this.f9378g;
                    int i13 = this.f9380i;
                    if (i12 == 0) {
                        if (i13 != 0) {
                            str = new String(this.f9379h, 0, i13);
                        }
                        this.f9381j = str;
                    } else {
                        StringBuilder sb2 = new StringBuilder(i12 + i13);
                        ArrayList<char[]> arrayList = this.f9376e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                char[] cArr2 = this.f9376e.get(i14);
                                sb2.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb2.append(this.f9379h, 0, this.f9380i);
                        this.f9381j = sb2.toString();
                    }
                }
            }
        }
        return this.f9381j;
    }

    public char[] m() {
        this.f9374c = -1;
        this.f9380i = 0;
        this.f9375d = 0;
        this.f9373b = null;
        this.f9381j = null;
        this.f9382k = null;
        if (this.f9377f) {
            f();
        }
        char[] cArr = this.f9379h;
        if (cArr != null) {
            return cArr;
        }
        char[] d10 = d(0);
        this.f9379h = d10;
        return d10;
    }

    public char[] o() {
        char[] cArr = this.f9379h;
        int length = cArr.length;
        int i10 = (length >> 1) + length;
        if (i10 > 262144) {
            i10 = (length >> 2) + length;
        }
        char[] copyOf = Arrays.copyOf(cArr, i10);
        this.f9379h = copyOf;
        return copyOf;
    }

    public char[] p() {
        if (this.f9376e == null) {
            this.f9376e = new ArrayList<>();
        }
        this.f9377f = true;
        this.f9376e.add(this.f9379h);
        int length = this.f9379h.length;
        this.f9378g += length;
        this.f9380i = 0;
        int i10 = length + (length >> 1);
        if (i10 < 1000) {
            i10 = 1000;
        } else if (i10 > 262144) {
            i10 = 262144;
        }
        char[] e10 = e(i10);
        this.f9379h = e10;
        return e10;
    }

    public char[] q() {
        return this.f9379h;
    }

    public char[] r() {
        if (this.f9374c >= 0) {
            G(1);
        } else {
            char[] cArr = this.f9379h;
            if (cArr == null) {
                this.f9379h = d(0);
            } else if (this.f9380i >= cArr.length) {
                n(1);
            }
        }
        return this.f9379h;
    }

    public int s() {
        return this.f9380i;
    }

    public char[] t() {
        if (this.f9374c >= 0) {
            return this.f9373b;
        }
        char[] cArr = this.f9382k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f9381j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f9382k = charArray;
            return charArray;
        } else if (this.f9377f) {
            return g();
        } else {
            char[] cArr2 = this.f9379h;
            if (cArr2 == null) {
                return f9371l;
            }
            return cArr2;
        }
    }

    public String toString() {
        return l();
    }

    public int u() {
        int i10 = this.f9374c;
        if (i10 >= 0) {
            return i10;
        }
        return 0;
    }

    public boolean v() {
        if (this.f9374c >= 0 || this.f9382k != null || this.f9381j == null) {
            return true;
        }
        return false;
    }

    public void w() {
        if (this.f9372a == null) {
            z();
        } else if (this.f9379h != null) {
            z();
            char[] cArr = this.f9379h;
            this.f9379h = null;
            this.f9372a.j(2, cArr);
        }
    }

    public void x(String str, int i10, int i11) {
        this.f9373b = null;
        this.f9374c = -1;
        this.f9375d = 0;
        this.f9381j = null;
        this.f9382k = null;
        if (this.f9377f) {
            f();
        } else if (this.f9379h == null) {
            this.f9379h = d(i11);
        }
        this.f9378g = 0;
        this.f9380i = 0;
        b(str, i10, i11);
    }

    public void y(char[] cArr, int i10, int i11) {
        this.f9373b = null;
        this.f9374c = -1;
        this.f9375d = 0;
        this.f9381j = null;
        this.f9382k = null;
        if (this.f9377f) {
            f();
        } else if (this.f9379h == null) {
            this.f9379h = d(i11);
        }
        this.f9378g = 0;
        this.f9380i = 0;
        c(cArr, i10, i11);
    }

    public void z() {
        this.f9374c = -1;
        this.f9380i = 0;
        this.f9375d = 0;
        this.f9373b = null;
        this.f9381j = null;
        this.f9382k = null;
        if (this.f9377f) {
            f();
        }
    }
}
