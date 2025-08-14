package ho;

import ko.q;
import ko.r;
import ko.t;
import mo.d;
import mo.f;
import mo.g;
import mo.h;

public class p extends mo.a {

    /* renamed from: a  reason: collision with root package name */
    private final q f41920a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f41921b;

    /* renamed from: c  reason: collision with root package name */
    private int f41922c;

    public static class a extends mo.b {
        public f a(h hVar, g gVar) {
            boolean z10;
            d b10 = gVar.b();
            if (hVar.d() >= jo.d.f42438a) {
                return f.c();
            }
            int e10 = hVar.e();
            int c10 = hVar.c() + hVar.d();
            if (gVar.a() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            b i10 = p.n(hVar.b(), e10, c10, z10);
            if (i10 == null) {
                return f.c();
            }
            int i11 = i10.f41924b;
            q qVar = new q(i11 - hVar.c());
            if (!(b10 instanceof p) || !p.m((q) b10.e(), i10.f41923a)) {
                p pVar = new p(i10.f41923a);
                i10.f41923a.o(true);
                return f.d(pVar, qVar).a(i11);
            }
            return f.d(qVar).a(i11);
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final q f41923a;

        /* renamed from: b  reason: collision with root package name */
        final int f41924b;

        b(q qVar, int i10) {
            this.f41923a = qVar;
            this.f41924b = i10;
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        final q f41925a;

        /* renamed from: b  reason: collision with root package name */
        final int f41926b;

        c(q qVar, int i10) {
            this.f41925a = qVar;
            this.f41926b = i10;
        }
    }

    public p(q qVar) {
        this.f41920a = qVar;
    }

    private static boolean k(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static boolean l(CharSequence charSequence, int i10) {
        char charAt;
        if (i10 >= charSequence.length() || (charAt = charSequence.charAt(i10)) == 9 || charAt == ' ') {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static boolean m(q qVar, q qVar2) {
        if ((qVar instanceof ko.c) && (qVar2 instanceof ko.c)) {
            return k(Character.valueOf(((ko.c) qVar).p()), Character.valueOf(((ko.c) qVar2).p()));
        }
        if (!(qVar instanceof t) || !(qVar2 instanceof t)) {
            return false;
        }
        return k(Character.valueOf(((t) qVar).p()), Character.valueOf(((t) qVar2).p()));
    }

    /* access modifiers changed from: private */
    public static b n(CharSequence charSequence, int i10, int i11, boolean z10) {
        c o10 = o(charSequence, i10);
        if (o10 == null) {
            return null;
        }
        q qVar = o10.f41925a;
        int i12 = o10.f41926b;
        int i13 = i11 + (i12 - i10);
        boolean z11 = false;
        int length = charSequence.length();
        int i14 = i13;
        while (true) {
            if (i12 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i12);
            if (charAt != 9) {
                if (charAt != ' ') {
                    z11 = true;
                    break;
                }
                i14++;
            } else {
                i14 += jo.d.a(i14);
            }
            i12++;
        }
        if (z10 && (((qVar instanceof t) && ((t) qVar).q() != 1) || !z11)) {
            return null;
        }
        if (!z11 || i14 - i13 > jo.d.f42438a) {
            i14 = i13 + 1;
        }
        return new b(qVar, i14);
    }

    private static c o(CharSequence charSequence, int i10) {
        char charAt = charSequence.charAt(i10);
        if (charAt != '*' && charAt != '+' && charAt != '-') {
            return p(charSequence, i10);
        }
        int i11 = i10 + 1;
        if (!l(charSequence, i11)) {
            return null;
        }
        ko.c cVar = new ko.c();
        cVar.q(charAt);
        return new c(cVar, i11);
    }

    private static c p(CharSequence charSequence, int i10) {
        char charAt;
        int length = charSequence.length();
        int i11 = 0;
        int i12 = i10;
        while (true) {
            if (i12 < length) {
                charAt = charSequence.charAt(i12);
                if (charAt != ')' && charAt != '.') {
                    switch (charAt) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            i11++;
                            if (i11 > 9) {
                                return null;
                            }
                            i12++;
                        default:
                            return null;
                    }
                }
            }
        }
        if (i11 >= 1) {
            int i13 = i12 + 1;
            if (l(charSequence, i13)) {
                String charSequence2 = charSequence.subSequence(i10, i12).toString();
                t tVar = new t();
                tVar.s(Integer.parseInt(charSequence2));
                tVar.r(charAt);
                return new c(tVar, i13);
            }
        }
        return null;
    }

    public boolean a() {
        return true;
    }

    public mo.c b(h hVar) {
        if (hVar.a()) {
            this.f41921b = true;
            this.f41922c = 0;
        } else if (this.f41921b) {
            this.f41922c++;
        }
        return mo.c.b(hVar.getIndex());
    }

    public ko.a e() {
        return this.f41920a;
    }

    public boolean h(ko.a aVar) {
        if (!(aVar instanceof r)) {
            return false;
        }
        if (this.f41921b && this.f41922c == 1) {
            this.f41920a.o(false);
            this.f41921b = false;
        }
        return true;
    }
}
