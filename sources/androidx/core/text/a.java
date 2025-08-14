package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    static final i f4607d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f4608e = Character.toString(8206);

    /* renamed from: f  reason: collision with root package name */
    private static final String f4609f = Character.toString(8207);

    /* renamed from: g  reason: collision with root package name */
    static final a f4610g;

    /* renamed from: h  reason: collision with root package name */
    static final a f4611h;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4612a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4613b;

    /* renamed from: c  reason: collision with root package name */
    private final i f4614c;

    /* renamed from: androidx.core.text.a$a  reason: collision with other inner class name */
    public static final class C0048a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4615a;

        /* renamed from: b  reason: collision with root package name */
        private int f4616b;

        /* renamed from: c  reason: collision with root package name */
        private i f4617c;

        public C0048a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            return z10 ? a.f4611h : a.f4610g;
        }

        private void c(boolean z10) {
            this.f4615a = z10;
            this.f4617c = a.f4607d;
            this.f4616b = 2;
        }

        public a a() {
            if (this.f4616b == 2 && this.f4617c == a.f4607d) {
                return b(this.f4615a);
            }
            return new a(this.f4615a, this.f4616b, this.f4617c);
        }
    }

    private static class b {

        /* renamed from: f  reason: collision with root package name */
        private static final byte[] f4618f = new byte[1792];

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f4619a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f4620b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4621c;

        /* renamed from: d  reason: collision with root package name */
        private int f4622d;

        /* renamed from: e  reason: collision with root package name */
        private char f4623e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f4618f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f4619a = charSequence;
            this.f4620b = z10;
            this.f4621c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < 1792 ? f4618f[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char charAt;
            int i10 = this.f4622d;
            do {
                int i11 = this.f4622d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4619a;
                int i12 = i11 - 1;
                this.f4622d = i12;
                charAt = charSequence.charAt(i12);
                this.f4623e = charAt;
                if (charAt == '&') {
                    return 12;
                }
            } while (charAt != ';');
            this.f4622d = i10;
            this.f4623e = ';';
            return 13;
        }

        private byte g() {
            char charAt;
            do {
                int i10 = this.f4622d;
                if (i10 >= this.f4621c) {
                    return 12;
                }
                CharSequence charSequence = this.f4619a;
                this.f4622d = i10 + 1;
                charAt = charSequence.charAt(i10);
                this.f4623e = charAt;
            } while (charAt != ';');
            return 12;
        }

        private byte h() {
            char charAt;
            int i10 = this.f4622d;
            while (true) {
                int i11 = this.f4622d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f4619a;
                int i12 = i11 - 1;
                this.f4622d = i12;
                char charAt2 = charSequence.charAt(i12);
                this.f4623e = charAt2;
                if (charAt2 == '<') {
                    return 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i13 = this.f4622d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f4619a;
                        int i14 = i13 - 1;
                        this.f4622d = i14;
                        charAt = charSequence2.charAt(i14);
                        this.f4623e = charAt;
                    } while (charAt != charAt2);
                }
            }
            this.f4622d = i10;
            this.f4623e = '>';
            return 13;
        }

        private byte i() {
            char charAt;
            int i10 = this.f4622d;
            while (true) {
                int i11 = this.f4622d;
                if (i11 < this.f4621c) {
                    CharSequence charSequence = this.f4619a;
                    this.f4622d = i11 + 1;
                    char charAt2 = charSequence.charAt(i11);
                    this.f4623e = charAt2;
                    if (charAt2 == '>') {
                        return 12;
                    }
                    if (charAt2 == '\"' || charAt2 == '\'') {
                        do {
                            int i12 = this.f4622d;
                            if (i12 >= this.f4621c) {
                                break;
                            }
                            CharSequence charSequence2 = this.f4619a;
                            this.f4622d = i12 + 1;
                            charAt = charSequence2.charAt(i12);
                            this.f4623e = charAt;
                        } while (charAt != charAt2);
                    }
                } else {
                    this.f4622d = i10;
                    this.f4623e = '<';
                    return 13;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public byte a() {
            char charAt = this.f4619a.charAt(this.f4622d - 1);
            this.f4623e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f4619a, this.f4622d);
                this.f4622d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f4622d--;
            byte c10 = c(this.f4623e);
            if (!this.f4620b) {
                return c10;
            }
            char c11 = this.f4623e;
            if (c11 == '>') {
                return h();
            }
            if (c11 == ';') {
                return f();
            }
            return c10;
        }

        /* access modifiers changed from: package-private */
        public byte b() {
            char charAt = this.f4619a.charAt(this.f4622d);
            this.f4623e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f4619a, this.f4622d);
                this.f4622d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f4622d++;
            byte c10 = c(this.f4623e);
            if (!this.f4620b) {
                return c10;
            }
            char c11 = this.f4623e;
            if (c11 == '<') {
                return i();
            }
            if (c11 == '&') {
                return g();
            }
            return c10;
        }

        /* access modifiers changed from: package-private */
        public int d() {
            this.f4622d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f4622d < this.f4621c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f4622d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                }
                i12--;
            }
            return 0;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x002b, code lost:
            r1 = r1 - 1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int e() {
            /*
                r7 = this;
                int r0 = r7.f4621c
                r7.f4622d = r0
                r0 = 0
                r1 = 0
                r2 = 0
            L_0x0007:
                int r3 = r7.f4622d
                if (r3 <= 0) goto L_0x003b
                byte r3 = r7.a()
                r4 = -1
                if (r3 == 0) goto L_0x0034
                r5 = 1
                if (r3 == r5) goto L_0x002e
                r6 = 2
                if (r3 == r6) goto L_0x002e
                r6 = 9
                if (r3 == r6) goto L_0x0007
                switch(r3) {
                    case 14: goto L_0x0028;
                    case 15: goto L_0x0028;
                    case 16: goto L_0x0025;
                    case 17: goto L_0x0025;
                    case 18: goto L_0x0022;
                    default: goto L_0x001f;
                }
            L_0x001f:
                if (r2 != 0) goto L_0x0007
                goto L_0x0039
            L_0x0022:
                int r1 = r1 + 1
                goto L_0x0007
            L_0x0025:
                if (r2 != r1) goto L_0x002b
                return r5
            L_0x0028:
                if (r2 != r1) goto L_0x002b
                return r4
            L_0x002b:
                int r1 = r1 + -1
                goto L_0x0007
            L_0x002e:
                if (r1 != 0) goto L_0x0031
                return r5
            L_0x0031:
                if (r2 != 0) goto L_0x0007
                goto L_0x0039
            L_0x0034:
                if (r1 != 0) goto L_0x0037
                return r4
            L_0x0037:
                if (r2 != 0) goto L_0x0007
            L_0x0039:
                r2 = r1
                goto L_0x0007
            L_0x003b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.text.a.b.e():int");
        }
    }

    static {
        i iVar = j.f4640c;
        f4607d = iVar;
        f4610g = new a(false, 2, iVar);
        f4611h = new a(true, 2, iVar);
    }

    a(boolean z10, int i10, i iVar) {
        this.f4612a = z10;
        this.f4613b = i10;
        this.f4614c = iVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0048a().a();
    }

    static boolean e(Locale locale) {
        return k.a(locale) == 1;
    }

    private String f(CharSequence charSequence, i iVar) {
        boolean isRtl = iVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f4612a && (isRtl || b(charSequence) == 1)) {
            return f4608e;
        }
        if (!this.f4612a) {
            return "";
        }
        if (!isRtl || b(charSequence) == -1) {
            return f4609f;
        }
        return "";
    }

    private String g(CharSequence charSequence, i iVar) {
        boolean isRtl = iVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f4612a && (isRtl || a(charSequence) == 1)) {
            return f4608e;
        }
        if (!this.f4612a) {
            return "";
        }
        if (!isRtl || a(charSequence) == -1) {
            return f4609f;
        }
        return "";
    }

    public boolean d() {
        return (this.f4613b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f4614c, true);
    }

    public CharSequence i(CharSequence charSequence, i iVar, boolean z10) {
        i iVar2;
        char c10;
        i iVar3;
        if (charSequence == null) {
            return null;
        }
        boolean isRtl = iVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z10) {
            if (isRtl) {
                iVar3 = j.f4639b;
            } else {
                iVar3 = j.f4638a;
            }
            spannableStringBuilder.append(g(charSequence, iVar3));
        }
        if (isRtl != this.f4612a) {
            if (isRtl) {
                c10 = 8235;
            } else {
                c10 = 8234;
            }
            spannableStringBuilder.append(c10);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            if (isRtl) {
                iVar2 = j.f4639b;
            } else {
                iVar2 = j.f4638a;
            }
            spannableStringBuilder.append(f(charSequence, iVar2));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f4614c, true);
    }

    public String k(String str, i iVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return i(str, iVar, z10).toString();
    }
}
