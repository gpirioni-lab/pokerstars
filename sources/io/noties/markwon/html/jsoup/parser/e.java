package io.noties.markwon.html.jsoup.parser;

import com.google.android.gms.wallet.WalletConstants;
import com.plaid.internal.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import hj.b;
import ij.c;
import io.agora.rtc.Constants;
import io.noties.markwon.html.jsoup.parser.d;
import java.util.Arrays;

public final class e {

    /* renamed from: r  reason: collision with root package name */
    private static final char[] f38901r;

    /* renamed from: s  reason: collision with root package name */
    static final int[] f38902s = {8364, 129, 8218, WalletConstants.ERROR_CODE_SERVICE_UNAVAILABLE, 8222, 8230, 8224, 8225, Constants.MEDIA_ENGINE_AUDIO_EVENT_MIXING_PLAY, 8240, 352, 8249, 338, f.SDK_ASSET_CONNECTIVITY_DOWN_ILLUSTRATION_VALUE, 381, f.SDK_ASSET_ICON_ALERT_ERROR_BLACK_VALUE, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* renamed from: a  reason: collision with root package name */
    private final a f38903a;

    /* renamed from: b  reason: collision with root package name */
    private final c f38904b;

    /* renamed from: c  reason: collision with root package name */
    private f f38905c = f.Data;

    /* renamed from: d  reason: collision with root package name */
    private d f38906d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f38907e = false;

    /* renamed from: f  reason: collision with root package name */
    private String f38908f = null;

    /* renamed from: g  reason: collision with root package name */
    private StringBuilder f38909g = new StringBuilder(1024);

    /* renamed from: h  reason: collision with root package name */
    StringBuilder f38910h = new StringBuilder(1024);

    /* renamed from: i  reason: collision with root package name */
    d.h f38911i;

    /* renamed from: j  reason: collision with root package name */
    d.g f38912j = new d.g();

    /* renamed from: k  reason: collision with root package name */
    d.f f38913k = new d.f();

    /* renamed from: l  reason: collision with root package name */
    d.b f38914l = new d.b();

    /* renamed from: m  reason: collision with root package name */
    d.C0672d f38915m = new d.C0672d();

    /* renamed from: n  reason: collision with root package name */
    d.c f38916n = new d.c();

    /* renamed from: o  reason: collision with root package name */
    private String f38917o;

    /* renamed from: p  reason: collision with root package name */
    private final int[] f38918p = new int[1];

    /* renamed from: q  reason: collision with root package name */
    private final int[] f38919q = new int[2];

    static {
        char[] cArr = {9, 10, 13, 12, ' ', '<', '&'};
        f38901r = cArr;
        Arrays.sort(cArr);
    }

    public e(a aVar, c cVar) {
        this.f38903a = aVar;
        this.f38904b = cVar;
    }

    private void c(String str) {
        if (this.f38904b.b()) {
            this.f38904b.add(new b(this.f38903a.F(), "Invalid character reference: %s", str));
        }
    }

    /* access modifiers changed from: package-private */
    public void a(f fVar) {
        this.f38903a.a();
        this.f38905c = fVar;
    }

    /* access modifiers changed from: package-private */
    public String b() {
        return this.f38917o;
    }

    /* access modifiers changed from: package-private */
    public int[] d(Character ch2, boolean z10) {
        boolean z11;
        String str;
        int i10;
        int i11;
        if (this.f38903a.r()) {
            return null;
        }
        if ((ch2 != null && ch2.charValue() == this.f38903a.q()) || this.f38903a.z(f38901r)) {
            return null;
        }
        int[] iArr = this.f38918p;
        this.f38903a.t();
        if (this.f38903a.u(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX)) {
            boolean v10 = this.f38903a.v("X");
            a aVar = this.f38903a;
            if (v10) {
                str = aVar.g();
            } else {
                str = aVar.f();
            }
            if (str.length() == 0) {
                c("numeric reference with no numerals");
                this.f38903a.H();
                return null;
            }
            if (!this.f38903a.u(";")) {
                c("missing semicolon");
            }
            if (v10) {
                i10 = 16;
            } else {
                i10 = 10;
            }
            try {
                i11 = Integer.valueOf(str, i10).intValue();
            } catch (NumberFormatException unused) {
                i11 = -1;
            }
            if (i11 == -1 || ((i11 >= 55296 && i11 <= 57343) || i11 > 1114111)) {
                c("character outside of valid range");
                iArr[0] = 65533;
                return iArr;
            }
            if (i11 >= 128) {
                int[] iArr2 = f38902s;
                if (i11 < iArr2.length + 128) {
                    c("character is not a valid unicode code point");
                    i11 = iArr2[i11 - 128];
                }
            }
            iArr[0] = i11;
            return iArr;
        }
        String i12 = this.f38903a.i();
        boolean w10 = this.f38903a.w(';');
        if (!c.b(i12) || !w10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            this.f38903a.H();
            if (w10) {
                c(String.format("invalid named referenece '%s'", new Object[]{i12}));
            }
            return null;
        } else if (!z10 || (!this.f38903a.C() && !this.f38903a.A() && !this.f38903a.y('=', '-', '_'))) {
            if (!this.f38903a.u(";")) {
                c("missing semicolon");
            }
            int a10 = c.a(i12, this.f38919q);
            if (a10 == 1) {
                iArr[0] = this.f38919q[0];
                return iArr;
            } else if (a10 == 2) {
                return this.f38919q;
            } else {
                b.a("Unexpected characters returned for " + i12);
                return this.f38919q;
            }
        } else {
            this.f38903a.H();
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f38916n.a();
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f38915m.a();
    }

    /* access modifiers changed from: package-private */
    public d.h g(boolean z10) {
        d.h o10 = z10 ? this.f38912j.a() : this.f38913k.a();
        this.f38911i = o10;
        return o10;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        d.b(this.f38910h);
    }

    /* access modifiers changed from: package-private */
    public void i(char c10) {
        k(String.valueOf(c10));
    }

    /* access modifiers changed from: package-private */
    public void j(d dVar) {
        b.c(this.f38907e, "There is an unread token pending!");
        this.f38906d = dVar;
        this.f38907e = true;
        d.i iVar = dVar.f38883a;
        if (iVar == d.i.StartTag) {
            this.f38917o = ((d.g) dVar).f38892b;
        } else if (iVar == d.i.EndTag && ((d.f) dVar).f38900j != null) {
            r("Attributes incorrectly present on end tag");
        }
    }

    /* access modifiers changed from: package-private */
    public void k(String str) {
        if (this.f38908f == null) {
            this.f38908f = str;
            return;
        }
        if (this.f38909g.length() == 0) {
            this.f38909g.append(this.f38908f);
        }
        this.f38909g.append(str);
    }

    /* access modifiers changed from: package-private */
    public void l(int[] iArr) {
        k(new String(iArr, 0, iArr.length));
    }

    /* access modifiers changed from: package-private */
    public void m() {
        j(this.f38916n);
    }

    /* access modifiers changed from: package-private */
    public void n() {
        j(this.f38915m);
    }

    /* access modifiers changed from: package-private */
    public void o() {
        this.f38911i.k();
        j(this.f38911i);
    }

    /* access modifiers changed from: package-private */
    public void p(f fVar) {
        if (this.f38904b.b()) {
            this.f38904b.add(new b(this.f38903a.F(), "Unexpectedly reached end of file (EOF) in input state [%s]", fVar));
        }
    }

    /* access modifiers changed from: package-private */
    public void q(f fVar) {
        if (this.f38904b.b()) {
            this.f38904b.add(new b(this.f38903a.F(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.f38903a.q()), fVar));
        }
    }

    /* access modifiers changed from: package-private */
    public void r(String str) {
        if (this.f38904b.b()) {
            this.f38904b.add(new b(this.f38903a.F(), str));
        }
    }

    /* access modifiers changed from: package-private */
    public boolean s() {
        return this.f38917o != null && this.f38911i.m().equalsIgnoreCase(this.f38917o);
    }

    public d t() {
        while (!this.f38907e) {
            this.f38905c.read(this, this.f38903a);
        }
        if (this.f38909g.length() > 0) {
            String sb2 = this.f38909g.toString();
            StringBuilder sb3 = this.f38909g;
            sb3.delete(0, sb3.length());
            this.f38908f = null;
            return this.f38914l.c(sb2);
        }
        String str = this.f38908f;
        if (str != null) {
            d.b c10 = this.f38914l.c(str);
            this.f38908f = null;
            return c10;
        }
        this.f38907e = false;
        return this.f38906d;
    }

    /* access modifiers changed from: package-private */
    public void u(f fVar) {
        this.f38905c = fVar;
    }
}
