package org.joda.time.format;

import java.util.Arrays;
import java.util.Locale;
import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.f;
import org.joda.time.h;
import org.joda.time.i;
import org.joda.time.j;
import org.joda.time.k;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final org.joda.time.a f45328a;

    /* renamed from: b  reason: collision with root package name */
    private final long f45329b;

    /* renamed from: c  reason: collision with root package name */
    private final Locale f45330c;

    /* renamed from: d  reason: collision with root package name */
    private final int f45331d;

    /* renamed from: e  reason: collision with root package name */
    private final f f45332e;

    /* renamed from: f  reason: collision with root package name */
    private final Integer f45333f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public f f45334g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Integer f45335h;

    /* renamed from: i  reason: collision with root package name */
    private Integer f45336i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public a[] f45337j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f45338k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f45339l;

    /* renamed from: m  reason: collision with root package name */
    private Object f45340m;

    static class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        c f45341a;

        /* renamed from: b  reason: collision with root package name */
        int f45342b;

        /* renamed from: c  reason: collision with root package name */
        String f45343c;

        /* renamed from: d  reason: collision with root package name */
        Locale f45344d;

        a() {
        }

        /* renamed from: a */
        public int compareTo(a aVar) {
            c cVar = aVar.f45341a;
            int j10 = e.j(this.f45341a.r(), cVar.r());
            if (j10 != 0) {
                return j10;
            }
            return e.j(this.f45341a.l(), cVar.l());
        }

        /* access modifiers changed from: package-private */
        public void c(c cVar, int i10) {
            this.f45341a = cVar;
            this.f45342b = i10;
            this.f45343c = null;
            this.f45344d = null;
        }

        /* access modifiers changed from: package-private */
        public void d(c cVar, String str, Locale locale) {
            this.f45341a = cVar;
            this.f45342b = 0;
            this.f45343c = str;
            this.f45344d = locale;
        }

        /* access modifiers changed from: package-private */
        public long g(long j10, boolean z10) {
            long j11;
            String str = this.f45343c;
            if (str == null) {
                j11 = this.f45341a.E(j10, this.f45342b);
            } else {
                j11 = this.f45341a.D(j10, str, this.f45344d);
            }
            if (z10) {
                return this.f45341a.y(j11);
            }
            return j11;
        }
    }

    class b {

        /* renamed from: a  reason: collision with root package name */
        final f f45345a;

        /* renamed from: b  reason: collision with root package name */
        final Integer f45346b;

        /* renamed from: c  reason: collision with root package name */
        final a[] f45347c;

        /* renamed from: d  reason: collision with root package name */
        final int f45348d;

        b() {
            this.f45345a = e.this.f45334g;
            this.f45346b = e.this.f45335h;
            this.f45347c = e.this.f45337j;
            this.f45348d = e.this.f45338k;
        }

        /* access modifiers changed from: package-private */
        public boolean a(e eVar) {
            if (eVar != e.this) {
                return false;
            }
            f unused = eVar.f45334g = this.f45345a;
            Integer unused2 = eVar.f45335h = this.f45346b;
            a[] unused3 = eVar.f45337j = this.f45347c;
            if (this.f45348d < eVar.f45338k) {
                boolean unused4 = eVar.f45339l = true;
            }
            int unused5 = eVar.f45338k = this.f45348d;
            return true;
        }
    }

    public e(long j10, org.joda.time.a aVar, Locale locale, Integer num, int i10) {
        org.joda.time.a c10 = org.joda.time.e.c(aVar);
        this.f45329b = j10;
        f o10 = c10.o();
        this.f45332e = o10;
        this.f45328a = c10.L();
        this.f45330c = locale == null ? Locale.getDefault() : locale;
        this.f45331d = i10;
        this.f45333f = num;
        this.f45334g = o10;
        this.f45336i = num;
        this.f45337j = new a[8];
    }

    static int j(h hVar, h hVar2) {
        if (hVar == null || !hVar.o()) {
            if (hVar2 == null || !hVar2.o()) {
                return 0;
            }
            return -1;
        } else if (hVar2 == null || !hVar2.o()) {
            return 1;
        } else {
            return -hVar.compareTo(hVar2);
        }
    }

    private a p() {
        int i10;
        a[] aVarArr = this.f45337j;
        int i11 = this.f45338k;
        if (i11 == aVarArr.length || this.f45339l) {
            if (i11 == aVarArr.length) {
                i10 = i11 * 2;
            } else {
                i10 = aVarArr.length;
            }
            a[] aVarArr2 = new a[i10];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, i11);
            this.f45337j = aVarArr2;
            this.f45339l = false;
            aVarArr = aVarArr2;
        }
        this.f45340m = null;
        a aVar = aVarArr[i11];
        if (aVar == null) {
            aVar = new a();
            aVarArr[i11] = aVar;
        }
        this.f45338k = i11 + 1;
        return aVar;
    }

    private static void x(a[] aVarArr, int i10) {
        if (i10 > 10) {
            Arrays.sort(aVarArr, 0, i10);
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = i11; i12 > 0; i12--) {
                int i13 = i12 - 1;
                if (aVarArr[i13].compareTo(aVarArr[i12]) <= 0) {
                    break;
                }
                a aVar = aVarArr[i12];
                aVarArr[i12] = aVarArr[i13];
                aVarArr[i13] = aVar;
            }
        }
    }

    public long k(boolean z10, CharSequence charSequence) {
        boolean z11;
        a[] aVarArr = this.f45337j;
        int i10 = this.f45338k;
        if (this.f45339l) {
            aVarArr = (a[]) aVarArr.clone();
            this.f45337j = aVarArr;
            this.f45339l = false;
        }
        x(aVarArr, i10);
        if (i10 > 0) {
            h d10 = i.j().d(this.f45328a);
            h d11 = i.b().d(this.f45328a);
            h l10 = aVarArr[0].f45341a.l();
            if (j(l10, d10) >= 0 && j(l10, d11) <= 0) {
                s(d.U(), this.f45331d);
                return k(z10, charSequence);
            }
        }
        long j10 = this.f45329b;
        int i11 = 0;
        while (i11 < i10) {
            try {
                j10 = aVarArr[i11].g(j10, z10);
                i11++;
            } catch (j e10) {
                if (charSequence != null) {
                    e10.c("Cannot parse \"" + charSequence + '\"');
                }
                throw e10;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < i10; i12++) {
                if (!aVarArr[i12].f45341a.u()) {
                    a aVar = aVarArr[i12];
                    if (i12 == i10 - 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    j10 = aVar.g(j10, z11);
                }
            }
        }
        Integer num = this.f45335h;
        if (num != null) {
            return j10 - ((long) num.intValue());
        }
        f fVar = this.f45334g;
        if (fVar == null) {
            return j10;
        }
        int u10 = fVar.u(j10);
        long j11 = j10 - ((long) u10);
        if (u10 == this.f45334g.s(j11)) {
            return j11;
        }
        String str = "Illegal instant due to time zone offset transition (" + this.f45334g + ')';
        if (charSequence != null) {
            str = "Cannot parse \"" + charSequence + "\": " + str;
        }
        throw new k(str);
    }

    /* access modifiers changed from: package-private */
    public long l(l lVar, CharSequence charSequence) {
        int parseInto = lVar.parseInto(this, charSequence, 0);
        if (parseInto < 0) {
            parseInto = ~parseInto;
        } else if (parseInto >= charSequence.length()) {
            return k(true, charSequence);
        }
        throw new IllegalArgumentException(i.h(charSequence.toString(), parseInto));
    }

    public org.joda.time.a m() {
        return this.f45328a;
    }

    public Locale n() {
        return this.f45330c;
    }

    public Integer o() {
        return this.f45336i;
    }

    public boolean q(Object obj) {
        if (!(obj instanceof b) || !((b) obj).a(this)) {
            return false;
        }
        this.f45340m = obj;
        return true;
    }

    public void r(c cVar, int i10) {
        p().c(cVar, i10);
    }

    public void s(d dVar, int i10) {
        p().c(dVar.F(this.f45328a), i10);
    }

    public void t(d dVar, String str, Locale locale) {
        p().d(dVar.F(this.f45328a), str, locale);
    }

    public Object u() {
        if (this.f45340m == null) {
            this.f45340m = new b();
        }
        return this.f45340m;
    }

    public void v(Integer num) {
        this.f45340m = null;
        this.f45335h = num;
    }

    public void w(f fVar) {
        this.f45340m = null;
        this.f45334g = fVar;
    }
}
