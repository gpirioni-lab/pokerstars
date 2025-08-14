package ho;

import java.util.ArrayList;
import java.util.List;
import jo.c;
import jo.d;
import ko.p;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private b f41910a = b.START_DEFINITION;

    /* renamed from: b  reason: collision with root package name */
    private final StringBuilder f41911b = new StringBuilder();

    /* renamed from: c  reason: collision with root package name */
    private final List<p> f41912c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private StringBuilder f41913d;

    /* renamed from: e  reason: collision with root package name */
    private String f41914e;

    /* renamed from: f  reason: collision with root package name */
    private String f41915f;

    /* renamed from: g  reason: collision with root package name */
    private char f41916g;

    /* renamed from: h  reason: collision with root package name */
    private StringBuilder f41917h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f41918i = false;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41919a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                ho.o$b[] r0 = ho.o.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f41919a = r0
                ho.o$b r1 = ho.o.b.PARAGRAPH     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f41919a     // Catch:{ NoSuchFieldError -> 0x001d }
                ho.o$b r1 = ho.o.b.START_DEFINITION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f41919a     // Catch:{ NoSuchFieldError -> 0x0028 }
                ho.o$b r1 = ho.o.b.LABEL     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f41919a     // Catch:{ NoSuchFieldError -> 0x0033 }
                ho.o$b r1 = ho.o.b.DESTINATION     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f41919a     // Catch:{ NoSuchFieldError -> 0x003e }
                ho.o$b r1 = ho.o.b.START_TITLE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f41919a     // Catch:{ NoSuchFieldError -> 0x0049 }
                ho.o$b r1 = ho.o.b.TITLE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ho.o.a.<clinit>():void");
        }
    }

    enum b {
        START_DEFINITION,
        LABEL,
        DESTINATION,
        START_TITLE,
        TITLE,
        PARAGRAPH
    }

    private int a(CharSequence charSequence, int i10) {
        String str;
        int m10 = d.m(charSequence, i10, charSequence.length());
        int a10 = c.a(charSequence, m10);
        if (a10 == -1) {
            return -1;
        }
        if (charSequence.charAt(m10) == '<') {
            str = charSequence.subSequence(m10 + 1, a10 - 1).toString();
        } else {
            str = charSequence.subSequence(m10, a10).toString();
        }
        this.f41915f = str;
        int m11 = d.m(charSequence, a10, charSequence.length());
        if (m11 >= charSequence.length()) {
            this.f41918i = true;
            this.f41911b.setLength(0);
        } else if (m11 == a10) {
            return -1;
        }
        this.f41910a = b.START_TITLE;
        return m11;
    }

    private void b() {
        String str;
        if (this.f41918i) {
            String e10 = jo.a.e(this.f41915f);
            StringBuilder sb2 = this.f41917h;
            if (sb2 != null) {
                str = jo.a.e(sb2.toString());
            } else {
                str = null;
            }
            this.f41912c.add(new p(this.f41914e, e10, str));
            this.f41913d = null;
            this.f41918i = false;
            this.f41914e = null;
            this.f41915f = null;
            this.f41917h = null;
        }
    }

    private int e(CharSequence charSequence, int i10) {
        int i11;
        int c10 = c.c(charSequence, i10);
        if (c10 == -1) {
            return -1;
        }
        this.f41913d.append(charSequence, i10, c10);
        if (c10 >= charSequence.length()) {
            this.f41913d.append(10);
            return c10;
        } else if (charSequence.charAt(c10) != ']' || (i11 = c10 + 1) >= charSequence.length() || charSequence.charAt(i11) != ':' || this.f41913d.length() > 999) {
            return -1;
        } else {
            String b10 = jo.a.b(this.f41913d.toString());
            if (b10.isEmpty()) {
                return -1;
            }
            this.f41914e = b10;
            this.f41910a = b.DESTINATION;
            return d.m(charSequence, i11 + 1, charSequence.length());
        }
    }

    private int g(CharSequence charSequence, int i10) {
        int m10 = d.m(charSequence, i10, charSequence.length());
        if (m10 >= charSequence.length() || charSequence.charAt(m10) != '[') {
            return -1;
        }
        this.f41910a = b.LABEL;
        this.f41913d = new StringBuilder();
        int i11 = m10 + 1;
        if (i11 >= charSequence.length()) {
            this.f41913d.append(10);
        }
        return i11;
    }

    private int h(CharSequence charSequence, int i10) {
        int m10 = d.m(charSequence, i10, charSequence.length());
        if (m10 >= charSequence.length()) {
            this.f41910a = b.START_DEFINITION;
            return m10;
        }
        this.f41916g = 0;
        char charAt = charSequence.charAt(m10);
        if (charAt == '\"' || charAt == '\'') {
            this.f41916g = charAt;
        } else if (charAt == '(') {
            this.f41916g = ')';
        }
        if (this.f41916g != 0) {
            this.f41910a = b.TITLE;
            this.f41917h = new StringBuilder();
            m10++;
            if (m10 == charSequence.length()) {
                this.f41917h.append(10);
            }
        } else {
            b();
            this.f41910a = b.START_DEFINITION;
        }
        return m10;
    }

    private int i(CharSequence charSequence, int i10) {
        int e10 = c.e(charSequence, i10, this.f41916g);
        if (e10 == -1) {
            return -1;
        }
        this.f41917h.append(charSequence.subSequence(i10, e10));
        if (e10 >= charSequence.length()) {
            this.f41917h.append(10);
            return e10;
        }
        int m10 = d.m(charSequence, e10 + 1, charSequence.length());
        if (m10 != charSequence.length()) {
            return -1;
        }
        this.f41918i = true;
        b();
        this.f41911b.setLength(0);
        this.f41910a = b.START_DEFINITION;
        return m10;
    }

    /* access modifiers changed from: package-private */
    public List<p> c() {
        b();
        return this.f41912c;
    }

    /* access modifiers changed from: package-private */
    public CharSequence d() {
        return this.f41911b;
    }

    public void f(CharSequence charSequence) {
        if (this.f41911b.length() != 0) {
            this.f41911b.append(10);
        }
        this.f41911b.append(charSequence);
        int i10 = 0;
        while (i10 < charSequence.length()) {
            switch (a.f41919a[this.f41910a.ordinal()]) {
                case 1:
                    return;
                case 2:
                    i10 = g(charSequence, i10);
                    break;
                case 3:
                    i10 = e(charSequence, i10);
                    break;
                case 4:
                    i10 = a(charSequence, i10);
                    break;
                case 5:
                    i10 = h(charSequence, i10);
                    break;
                case 6:
                    i10 = i(charSequence, i10);
                    break;
            }
            if (i10 == -1) {
                this.f41910a = b.PARAGRAPH;
                return;
            }
        }
    }
}
