package io.noties.markwon.html.jsoup.parser;

import hj.b;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final char[] f38872a;

    /* renamed from: b  reason: collision with root package name */
    private final Reader f38873b;

    /* renamed from: c  reason: collision with root package name */
    private int f38874c;

    /* renamed from: d  reason: collision with root package name */
    private int f38875d;

    /* renamed from: e  reason: collision with root package name */
    private int f38876e;

    /* renamed from: f  reason: collision with root package name */
    private int f38877f;

    /* renamed from: g  reason: collision with root package name */
    private int f38878g;

    /* renamed from: h  reason: collision with root package name */
    private final String[] f38879h;

    public a(Reader reader, int i10) {
        this.f38879h = new String[128];
        b.f(reader);
        b.d(reader.markSupported());
        this.f38873b = reader;
        this.f38872a = new char[4096];
        b();
    }

    static boolean G(char[] cArr, int i10, int i11, String str) {
        if (i11 != str.length()) {
            return false;
        }
        int i12 = 0;
        while (true) {
            int i13 = i11 - 1;
            if (i11 == 0) {
                return true;
            }
            int i14 = i10 + 1;
            int i15 = i12 + 1;
            if (cArr[i10] != str.charAt(i12)) {
                return false;
            }
            i10 = i14;
            i11 = i13;
            i12 = i15;
        }
    }

    private void b() {
        int i10 = this.f38876e;
        if (i10 >= this.f38875d) {
            try {
                this.f38873b.skip((long) i10);
                this.f38873b.mark(4096);
                int read = this.f38873b.read(this.f38872a);
                this.f38873b.reset();
                if (read != -1) {
                    this.f38874c = read;
                    this.f38877f += this.f38876e;
                    this.f38876e = 0;
                    this.f38878g = 0;
                    if (read > 3072) {
                        read = 3072;
                    }
                    this.f38875d = read;
                }
            } catch (IOException e10) {
                throw new gj.a(e10);
            }
        }
    }

    private static String c(char[] cArr, String[] strArr, int i10, int i11) {
        if (i11 > 12) {
            return new String(cArr, i10, i11);
        }
        if (i11 < 1) {
            return "";
        }
        int i12 = 0;
        int i13 = i10;
        int i14 = 0;
        while (i12 < i11) {
            i14 = (i14 * 31) + cArr[i13];
            i12++;
            i13++;
        }
        int length = i14 & (strArr.length - 1);
        String str = strArr[length];
        if (str == null) {
            String str2 = new String(cArr, i10, i11);
            strArr[length] = str2;
            return str2;
        } else if (G(cArr, i10, i11, str)) {
            return str;
        } else {
            String str3 = new String(cArr, i10, i11);
            strArr[length] = str3;
            return str3;
        }
    }

    private boolean s() {
        return this.f38876e >= this.f38874c;
    }

    /* access modifiers changed from: package-private */
    public boolean A() {
        char c10;
        if (!r() && (c10 = this.f38872a[this.f38876e]) >= '0' && c10 <= '9') {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean B(String str) {
        b();
        int length = str.length();
        if (length > this.f38874c - this.f38876e) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (Character.toUpperCase(str.charAt(i10)) != Character.toUpperCase(this.f38872a[this.f38876e + i10])) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean C() {
        if (r()) {
            return false;
        }
        char c10 = this.f38872a[this.f38876e];
        if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !Character.isLetter(c10))) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public int D(char c10) {
        b();
        for (int i10 = this.f38876e; i10 < this.f38874c; i10++) {
            if (c10 == this.f38872a[i10]) {
                return i10 - this.f38876e;
            }
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public int E(CharSequence charSequence) {
        b();
        char charAt = charSequence.charAt(0);
        int i10 = this.f38876e;
        while (i10 < this.f38874c) {
            int i11 = 1;
            if (charAt != this.f38872a[i10]) {
                do {
                    i10++;
                    if (i10 >= this.f38874c) {
                        break;
                    }
                } while (charAt == this.f38872a[i10]);
            }
            int i12 = i10 + 1;
            int length = (charSequence.length() + i12) - 1;
            int i13 = this.f38874c;
            if (i10 < i13 && length <= i13) {
                int i14 = i12;
                while (i14 < length && charSequence.charAt(i11) == this.f38872a[i14]) {
                    i14++;
                    i11++;
                }
                if (i14 == length) {
                    return i10 - this.f38876e;
                }
            }
            i10 = i12;
        }
        return -1;
    }

    public int F() {
        return this.f38877f + this.f38876e;
    }

    /* access modifiers changed from: package-private */
    public void H() {
        this.f38876e = this.f38878g;
    }

    /* access modifiers changed from: package-private */
    public void I() {
        this.f38876e--;
    }

    public void a() {
        this.f38876e++;
    }

    /* access modifiers changed from: package-private */
    public char d() {
        char c10;
        b();
        if (s()) {
            c10 = 65535;
        } else {
            c10 = this.f38872a[this.f38876e];
        }
        this.f38876e++;
        return c10;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002b A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String e() {
        /*
            r6 = this;
            r6.b()
            int r0 = r6.f38876e
            int r1 = r6.f38874c
            char[] r2 = r6.f38872a
        L_0x0009:
            int r3 = r6.f38876e
            if (r3 >= r1) goto L_0x001f
            char r4 = r2[r3]
            r5 = 38
            if (r4 == r5) goto L_0x001f
            r5 = 60
            if (r4 == r5) goto L_0x001f
            if (r4 != 0) goto L_0x001a
            goto L_0x001f
        L_0x001a:
            int r3 = r3 + 1
            r6.f38876e = r3
            goto L_0x0009
        L_0x001f:
            if (r3 <= r0) goto L_0x002b
            char[] r1 = r6.f38872a
            java.lang.String[] r2 = r6.f38879h
            int r3 = r3 - r0
            java.lang.String r0 = c(r1, r2, r0, r3)
            goto L_0x002d
        L_0x002b:
            java.lang.String r0 = ""
        L_0x002d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.noties.markwon.html.jsoup.parser.a.e():java.lang.String");
    }

    /* access modifiers changed from: package-private */
    public String f() {
        int i10;
        char c10;
        b();
        int i11 = this.f38876e;
        while (true) {
            i10 = this.f38876e;
            if (i10 < this.f38874c && (c10 = this.f38872a[i10]) >= '0' && c10 <= '9') {
                this.f38876e = i10 + 1;
            }
        }
        return c(this.f38872a, this.f38879h, i11, i10 - i11);
    }

    /* access modifiers changed from: package-private */
    public String g() {
        int i10;
        char c10;
        b();
        int i11 = this.f38876e;
        while (true) {
            i10 = this.f38876e;
            if (i10 < this.f38874c && (((c10 = this.f38872a[i10]) >= '0' && c10 <= '9') || ((c10 >= 'A' && c10 <= 'F') || (c10 >= 'a' && c10 <= 'f')))) {
                this.f38876e = i10 + 1;
            }
        }
        return c(this.f38872a, this.f38879h, i11, i10 - i11);
    }

    /* access modifiers changed from: package-private */
    public String h() {
        char c10;
        b();
        int i10 = this.f38876e;
        while (true) {
            int i11 = this.f38876e;
            if (i11 < this.f38874c && (((c10 = this.f38872a[i11]) >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || Character.isLetter(c10)))) {
                this.f38876e++;
            }
        }
        return c(this.f38872a, this.f38879h, i10, this.f38876e - i10);
    }

    /* access modifiers changed from: package-private */
    public String i() {
        char c10;
        b();
        int i10 = this.f38876e;
        while (true) {
            int i11 = this.f38876e;
            if (i11 < this.f38874c && (((c10 = this.f38872a[i11]) >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || Character.isLetter(c10)))) {
                this.f38876e++;
            }
        }
        while (!s() && (r1 = this.f38872a[r2]) >= '0' && r1 <= '9') {
            this.f38876e = (r2 = this.f38876e) + 1;
        }
        return c(this.f38872a, this.f38879h, i10, this.f38876e - i10);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String j() {
        /*
            r6 = this;
            r6.b()
            int r0 = r6.f38876e
            int r1 = r6.f38874c
            char[] r2 = r6.f38872a
        L_0x0009:
            int r3 = r6.f38876e
            if (r3 >= r1) goto L_0x0033
            char r4 = r2[r3]
            r5 = 9
            if (r4 == r5) goto L_0x0033
            r5 = 10
            if (r4 == r5) goto L_0x0033
            r5 = 13
            if (r4 == r5) goto L_0x0033
            r5 = 12
            if (r4 == r5) goto L_0x0033
            r5 = 32
            if (r4 == r5) goto L_0x0033
            r5 = 47
            if (r4 == r5) goto L_0x0033
            r5 = 62
            if (r4 == r5) goto L_0x0033
            if (r4 != 0) goto L_0x002e
            goto L_0x0033
        L_0x002e:
            int r3 = r3 + 1
            r6.f38876e = r3
            goto L_0x0009
        L_0x0033:
            if (r3 <= r0) goto L_0x003f
            char[] r1 = r6.f38872a
            java.lang.String[] r2 = r6.f38879h
            int r3 = r3 - r0
            java.lang.String r0 = c(r1, r2, r0, r3)
            goto L_0x0041
        L_0x003f:
            java.lang.String r0 = ""
        L_0x0041:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.noties.markwon.html.jsoup.parser.a.j():java.lang.String");
    }

    public String k(char c10) {
        int D = D(c10);
        if (D == -1) {
            return o();
        }
        String c11 = c(this.f38872a, this.f38879h, this.f38876e, D);
        this.f38876e += D;
        return c11;
    }

    /* access modifiers changed from: package-private */
    public String l(String str) {
        int E = E(str);
        if (E == -1) {
            return o();
        }
        String c10 = c(this.f38872a, this.f38879h, this.f38876e, E);
        this.f38876e += E;
        return c10;
    }

    public String m(char... cArr) {
        b();
        int i10 = this.f38876e;
        int i11 = this.f38874c;
        char[] cArr2 = this.f38872a;
        loop0:
        while (this.f38876e < i11) {
            for (char c10 : cArr) {
                if (cArr2[this.f38876e] == c10) {
                    break loop0;
                }
            }
            this.f38876e++;
        }
        int i12 = this.f38876e;
        if (i12 > i10) {
            return c(this.f38872a, this.f38879h, i10, i12 - i10);
        }
        return "";
    }

    /* access modifiers changed from: package-private */
    public String n(char... cArr) {
        b();
        int i10 = this.f38876e;
        int i11 = this.f38874c;
        char[] cArr2 = this.f38872a;
        while (true) {
            int i12 = this.f38876e;
            if (i12 >= i11 || Arrays.binarySearch(cArr, cArr2[i12]) >= 0) {
                int i13 = this.f38876e;
            } else {
                this.f38876e++;
            }
        }
        int i132 = this.f38876e;
        if (i132 > i10) {
            return c(this.f38872a, this.f38879h, i10, i132 - i10);
        }
        return "";
    }

    /* access modifiers changed from: package-private */
    public String o() {
        b();
        char[] cArr = this.f38872a;
        String[] strArr = this.f38879h;
        int i10 = this.f38876e;
        String c10 = c(cArr, strArr, i10, this.f38874c - i10);
        this.f38876e = this.f38874c;
        return c10;
    }

    /* access modifiers changed from: package-private */
    public boolean p(String str) {
        Locale locale = Locale.ENGLISH;
        String lowerCase = str.toLowerCase(locale);
        String upperCase = str.toUpperCase(locale);
        if (E(lowerCase) > -1 || E(upperCase) > -1) {
            return true;
        }
        return false;
    }

    public char q() {
        b();
        if (s()) {
            return 65535;
        }
        return this.f38872a[this.f38876e];
    }

    public boolean r() {
        b();
        if (this.f38876e >= this.f38874c) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void t() {
        this.f38878g = this.f38876e;
    }

    public String toString() {
        char[] cArr = this.f38872a;
        int i10 = this.f38876e;
        return new String(cArr, i10, this.f38874c - i10);
    }

    /* access modifiers changed from: package-private */
    public boolean u(String str) {
        b();
        if (!x(str)) {
            return false;
        }
        this.f38876e += str.length();
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean v(String str) {
        if (!B(str)) {
            return false;
        }
        this.f38876e += str.length();
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean w(char c10) {
        return !r() && this.f38872a[this.f38876e] == c10;
    }

    /* access modifiers changed from: package-private */
    public boolean x(String str) {
        b();
        int length = str.length();
        if (length > this.f38874c - this.f38876e) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) != this.f38872a[this.f38876e + i10]) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean y(char... cArr) {
        if (r()) {
            return false;
        }
        b();
        char c10 = this.f38872a[this.f38876e];
        for (char c11 : cArr) {
            if (c11 == c10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean z(char[] cArr) {
        b();
        if (r() || Arrays.binarySearch(cArr, this.f38872a[this.f38876e]) < 0) {
            return false;
        }
        return true;
    }

    public a(String str) {
        this(new StringReader(str), str.length());
    }
}
