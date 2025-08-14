package ho;

import ho.c;
import ho.i;
import ho.j;
import ho.k;
import ho.l;
import ho.p;
import ho.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ko.b;
import ko.f;
import ko.j;
import ko.k;
import ko.n;
import ko.p;
import ko.q;
import ko.u;
import ko.y;
import lo.c;
import mo.d;
import mo.e;
import mo.g;

public class h implements mo.h {

    /* renamed from: p  reason: collision with root package name */
    private static final Set<Class<? extends ko.a>> f41855p;

    /* renamed from: q  reason: collision with root package name */
    private static final Map<Class<? extends ko.a>, e> f41856q;

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f41857a;

    /* renamed from: b  reason: collision with root package name */
    private int f41858b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f41859c = 0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f41860d;

    /* renamed from: e  reason: collision with root package name */
    private int f41861e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f41862f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f41863g = 0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41864h;

    /* renamed from: i  reason: collision with root package name */
    private final List<e> f41865i;

    /* renamed from: j  reason: collision with root package name */
    private final c f41866j;

    /* renamed from: k  reason: collision with root package name */
    private final List<no.a> f41867k;

    /* renamed from: l  reason: collision with root package name */
    private final g f41868l;

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, p> f41869m = new LinkedHashMap();

    /* renamed from: n  reason: collision with root package name */
    private List<d> f41870n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    private Set<d> f41871o = new LinkedHashSet();

    private static class a implements g {

        /* renamed from: a  reason: collision with root package name */
        private final d f41872a;

        public a(d dVar) {
            this.f41872a = dVar;
        }

        public CharSequence a() {
            d dVar = this.f41872a;
            if (!(dVar instanceof r)) {
                return null;
            }
            CharSequence i10 = ((r) dVar).i();
            if (i10.length() == 0) {
                return null;
            }
            return i10;
        }

        public d b() {
            return this.f41872a;
        }
    }

    static {
        Class<n> cls = n.class;
        Class<q> cls2 = q.class;
        Class<y> cls3 = y.class;
        Class<k> cls4 = k.class;
        Class<ko.h> cls5 = ko.h.class;
        Class<j> cls6 = j.class;
        Class<b> cls7 = b.class;
        f41855p = new LinkedHashSet(Arrays.asList(new Class[]{cls7, cls6, cls5, cls4, cls3, cls2, cls}));
        HashMap hashMap = new HashMap();
        hashMap.put(cls7, new c.a());
        hashMap.put(cls6, new j.a());
        hashMap.put(cls5, new i.a());
        hashMap.put(cls4, new k.b());
        hashMap.put(cls3, new t.a());
        hashMap.put(cls2, new p.a());
        hashMap.put(cls, new l.a());
        f41856q = Collections.unmodifiableMap(hashMap);
    }

    public h(List<e> list, lo.c cVar, List<no.a> list2) {
        this.f41865i = list;
        this.f41866j = cVar;
        this.f41867k = list2;
        g gVar = new g();
        this.f41868l = gVar;
        g(gVar);
    }

    private void g(d dVar) {
        this.f41870n.add(dVar);
        this.f41871o.add(dVar);
    }

    private <T extends d> T h(T t10) {
        while (!f().h(t10.e())) {
            n(f());
        }
        f().e().b(t10.e());
        g(t10);
        return t10;
    }

    private void i(r rVar) {
        for (ko.p next : rVar.j()) {
            rVar.e().i(next);
            String n10 = next.n();
            if (!this.f41869m.containsKey(n10)) {
                this.f41869m.put(n10, next);
            }
        }
    }

    private void j() {
        CharSequence charSequence;
        if (this.f41860d) {
            CharSequence charSequence2 = this.f41857a;
            CharSequence subSequence = charSequence2.subSequence(this.f41858b + 1, charSequence2.length());
            int a10 = jo.d.a(this.f41859c);
            StringBuilder sb2 = new StringBuilder(subSequence.length() + a10);
            for (int i10 = 0; i10 < a10; i10++) {
                sb2.append(' ');
            }
            sb2.append(subSequence);
            charSequence = sb2.toString();
        } else {
            CharSequence charSequence3 = this.f41857a;
            charSequence = charSequence3.subSequence(this.f41858b, charSequence3.length());
        }
        f().f(charSequence);
    }

    private void k() {
        if (this.f41857a.charAt(this.f41858b) == 9) {
            this.f41858b++;
            int i10 = this.f41859c;
            this.f41859c = i10 + jo.d.a(i10);
            return;
        }
        this.f41858b++;
        this.f41859c++;
    }

    public static List<e> l(List<e> list, Set<Class<? extends ko.a>> set) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        for (Class<? extends ko.a> cls : set) {
            arrayList.add(f41856q.get(cls));
        }
        return arrayList;
    }

    private void m() {
        List<d> list = this.f41870n;
        list.remove(list.size() - 1);
    }

    private void n(d dVar) {
        if (f() == dVar) {
            m();
        }
        if (dVar instanceof r) {
            i((r) dVar);
        }
        dVar.g();
    }

    private f o() {
        p(this.f41870n);
        w();
        return this.f41868l.e();
    }

    private void p(List<d> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            n(list.get(size));
        }
    }

    private d q(d dVar) {
        a aVar = new a(dVar);
        for (e a10 : this.f41865i) {
            mo.f a11 = a10.a(this, aVar);
            if (a11 instanceof d) {
                return (d) a11;
            }
        }
        return null;
    }

    private void r() {
        int i10 = this.f41858b;
        int i11 = this.f41859c;
        this.f41864h = true;
        int length = this.f41857a.length();
        while (true) {
            if (i10 >= length) {
                break;
            }
            char charAt = this.f41857a.charAt(i10);
            if (charAt == 9) {
                i10++;
                i11 += 4 - (i11 % 4);
            } else if (charAt != ' ') {
                this.f41864h = false;
                break;
            } else {
                i10++;
                i11++;
            }
        }
        this.f41861e = i10;
        this.f41862f = i11;
        this.f41863g = i11 - this.f41859c;
    }

    public static Set<Class<? extends ko.a>> s() {
        return f41855p;
    }

    private void t(CharSequence charSequence) {
        boolean z10;
        this.f41857a = jo.d.j(charSequence);
        this.f41858b = 0;
        this.f41859c = 0;
        this.f41860d = false;
        List<d> list = this.f41870n;
        int i10 = 1;
        for (d next : list.subList(1, list.size())) {
            r();
            mo.c b10 = next.b(this);
            if (!(b10 instanceof b)) {
                break;
            }
            b bVar = (b) b10;
            if (bVar.g()) {
                n(next);
                return;
            }
            if (bVar.f() != -1) {
                y(bVar.f());
            } else if (bVar.e() != -1) {
                x(bVar.e());
            }
            i10++;
        }
        List<d> list2 = this.f41870n;
        ArrayList arrayList = new ArrayList(list2.subList(i10, list2.size()));
        d dVar = this.f41870n.get(i10 - 1);
        boolean isEmpty = arrayList.isEmpty();
        if ((dVar.e() instanceof u) || dVar.a()) {
            z10 = true;
        } else {
            z10 = false;
        }
        while (true) {
            if (!z10) {
                break;
            }
            r();
            if (a() || (this.f41863g < jo.d.f42438a && jo.d.h(this.f41857a, this.f41861e))) {
                y(this.f41861e);
            } else {
                d q10 = q(dVar);
                if (q10 == null) {
                    y(this.f41861e);
                    break;
                }
                if (!isEmpty) {
                    p(arrayList);
                    isEmpty = true;
                }
                if (q10.h() != -1) {
                    y(q10.h());
                } else if (q10.g() != -1) {
                    x(q10.g());
                }
                if (q10.i()) {
                    v();
                }
                d[] f10 = q10.f();
                int length = f10.length;
                int i11 = 0;
                while (i11 < length) {
                    d dVar2 = f10[i11];
                    i11++;
                    d h10 = h(dVar2);
                    z10 = dVar2.a();
                    dVar = h10;
                }
            }
        }
        if (isEmpty || a() || !f().d()) {
            if (!isEmpty) {
                p(arrayList);
            }
            if (!dVar.a()) {
                j();
            } else if (!a()) {
                h(new r());
                j();
            }
        } else {
            j();
        }
    }

    private void v() {
        d f10 = f();
        m();
        this.f41871o.remove(f10);
        if (f10 instanceof r) {
            i((r) f10);
        }
        f10.e().l();
    }

    private void w() {
        lo.a a10 = this.f41866j.a(new m(this.f41867k, this.f41869m));
        for (d c10 : this.f41871o) {
            c10.c(a10);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void x(int r4) {
        /*
            r3 = this;
            int r0 = r3.f41862f
            if (r4 < r0) goto L_0x000a
            int r1 = r3.f41861e
            r3.f41858b = r1
            r3.f41859c = r0
        L_0x000a:
            java.lang.CharSequence r0 = r3.f41857a
            int r0 = r0.length()
        L_0x0010:
            int r1 = r3.f41859c
            if (r1 >= r4) goto L_0x001c
            int r2 = r3.f41858b
            if (r2 == r0) goto L_0x001c
            r3.k()
            goto L_0x0010
        L_0x001c:
            if (r1 <= r4) goto L_0x0029
            int r0 = r3.f41858b
            r1 = 1
            int r0 = r0 - r1
            r3.f41858b = r0
            r3.f41859c = r4
            r3.f41860d = r1
            goto L_0x002c
        L_0x0029:
            r4 = 0
            r3.f41860d = r4
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ho.h.x(int):void");
    }

    private void y(int i10) {
        int i11 = this.f41861e;
        if (i10 >= i11) {
            this.f41858b = i11;
            this.f41859c = this.f41862f;
        }
        int length = this.f41857a.length();
        while (true) {
            int i12 = this.f41858b;
            if (i12 >= i10 || i12 == length) {
                this.f41860d = false;
            } else {
                k();
            }
        }
        this.f41860d = false;
    }

    public boolean a() {
        return this.f41864h;
    }

    public CharSequence b() {
        return this.f41857a;
    }

    public int c() {
        return this.f41859c;
    }

    public int d() {
        return this.f41863g;
    }

    public int e() {
        return this.f41861e;
    }

    public d f() {
        List<d> list = this.f41870n;
        return list.get(list.size() - 1);
    }

    public int getIndex() {
        return this.f41858b;
    }

    public f u(String str) {
        int i10 = 0;
        while (true) {
            int c10 = jo.d.c(str, i10);
            if (c10 == -1) {
                break;
            }
            t(str.substring(i10, c10));
            i10 = c10 + 1;
            if (i10 < str.length() && str.charAt(c10) == 13 && str.charAt(i10) == 10) {
                i10 = c10 + 2;
            }
        }
        if (str.length() > 0 && (i10 == 0 || i10 < str.length())) {
            t(str.substring(i10));
        }
        return o();
    }
}
