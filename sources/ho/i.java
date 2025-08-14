package ho;

import jo.d;
import ko.h;
import mo.b;
import mo.c;
import mo.f;
import mo.g;

public class i extends mo.a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final h f41873a;

    /* renamed from: b  reason: collision with root package name */
    private String f41874b;

    /* renamed from: c  reason: collision with root package name */
    private StringBuilder f41875c = new StringBuilder();

    public static class a extends b {
        public f a(mo.h hVar, g gVar) {
            int d10 = hVar.d();
            if (d10 >= d.f42438a) {
                return f.c();
            }
            int e10 = hVar.e();
            i i10 = i.k(hVar.b(), e10, d10);
            if (i10 == null) {
                return f.c();
            }
            return f.d(i10).b(e10 + i10.f41873a.p());
        }
    }

    public i(char c10, int i10, int i11) {
        h hVar = new h();
        this.f41873a = hVar;
        hVar.s(c10);
        hVar.u(i10);
        hVar.t(i11);
    }

    /* access modifiers changed from: private */
    public static i k(CharSequence charSequence, int i10, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i10; i14 < length; i14++) {
            char charAt = charSequence.charAt(i14);
            if (charAt == '`') {
                i12++;
            } else if (charAt != '~') {
                break;
            } else {
                i13++;
            }
        }
        if (i12 < 3 || i13 != 0) {
            if (i13 < 3 || i12 != 0) {
                return null;
            }
            return new i('~', i13, i11);
        } else if (d.b('`', charSequence, i10 + i12) != -1) {
            return null;
        } else {
            return new i('`', i12, i11);
        }
    }

    private boolean l(CharSequence charSequence, int i10) {
        char n10 = this.f41873a.n();
        int p10 = this.f41873a.p();
        int k10 = d.k(n10, charSequence, i10, charSequence.length()) - i10;
        if (k10 >= p10 && d.m(charSequence, i10 + k10, charSequence.length()) == charSequence.length()) {
            return true;
        }
        return false;
    }

    public c b(mo.h hVar) {
        boolean z10;
        int e10 = hVar.e();
        int index = hVar.getIndex();
        CharSequence b10 = hVar.b();
        if (hVar.d() >= d.f42438a || !l(b10, e10)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return c.c();
        }
        int length = b10.length();
        for (int o10 = this.f41873a.o(); o10 > 0 && index < length && b10.charAt(index) == ' '; o10--) {
            index++;
        }
        return c.b(index);
    }

    public ko.a e() {
        return this.f41873a;
    }

    public void f(CharSequence charSequence) {
        if (this.f41874b == null) {
            this.f41874b = charSequence.toString();
            return;
        }
        this.f41875c.append(charSequence);
        this.f41875c.append(10);
    }

    public void g() {
        this.f41873a.v(jo.a.e(this.f41874b.trim()));
        this.f41873a.w(this.f41875c.toString());
    }
}
