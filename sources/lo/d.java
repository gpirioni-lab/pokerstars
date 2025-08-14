package lo;

import ho.h;
import ho.m;
import ho.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ko.s;
import mo.e;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f43850a;

    /* renamed from: b  reason: collision with root package name */
    private final List<no.a> f43851b;

    /* renamed from: c  reason: collision with root package name */
    private final c f43852c;

    /* renamed from: d  reason: collision with root package name */
    private final List<e> f43853d;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final List<e> f43854a = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final List<no.a> f43855b = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public final List<e> f43856c = new ArrayList();
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public Set<Class<? extends ko.a>> f43857d = h.s();

        /* renamed from: e  reason: collision with root package name */
        private c f43858e;

        class a implements c {
            a() {
            }

            public a a(b bVar) {
                return new n(bVar);
            }
        }

        /* access modifiers changed from: private */
        public c h() {
            c cVar = this.f43858e;
            if (cVar != null) {
                return cVar;
            }
            return new a();
        }

        public d f() {
            return new d(this);
        }

        public b g(no.a aVar) {
            if (aVar != null) {
                this.f43855b.add(aVar);
                return this;
            }
            throw new NullPointerException("delimiterProcessor must not be null");
        }
    }

    private h a() {
        return new h(this.f43850a, this.f43852c, this.f43851b);
    }

    private s c(s sVar) {
        for (e a10 : this.f43853d) {
            sVar = a10.a(sVar);
        }
        return sVar;
    }

    public s b(String str) {
        if (str != null) {
            return c(a().u(str));
        }
        throw new NullPointerException("input must not be null");
    }

    private d(b bVar) {
        this.f43850a = h.l(bVar.f43854a, bVar.f43857d);
        c c10 = bVar.h();
        this.f43852c = c10;
        this.f43853d = bVar.f43856c;
        List<no.a> e10 = bVar.f43855b;
        this.f43851b = e10;
        c10.a(new m(e10, Collections.emptyMap()));
    }
}
