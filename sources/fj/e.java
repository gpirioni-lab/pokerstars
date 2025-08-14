package fj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.g;
import bj.l;
import fj.k;
import kj.c;
import kj.d;
import kj.f;
import kj.i;
import kj.j;
import kj.m;
import ko.s;

public class e extends bj.a {

    /* renamed from: a  reason: collision with root package name */
    private final k.c f38422a = new k.c();

    /* renamed from: b  reason: collision with root package name */
    private h f38423b;

    /* renamed from: c  reason: collision with root package name */
    private j f38424c;

    /* renamed from: d  reason: collision with root package name */
    private d f38425d = new d();

    class a implements l.c<ko.l> {
        a() {
        }

        /* renamed from: b */
        public void a(@NonNull l lVar, @NonNull ko.l lVar2) {
            e.this.c(lVar, lVar2.m());
        }
    }

    class b implements l.c<ko.k> {
        b() {
        }

        /* renamed from: b */
        public void a(@NonNull l lVar, @NonNull ko.k kVar) {
            e.this.c(lVar, kVar.n());
        }
    }

    e() {
    }

    @NonNull
    public static e b() {
        return new e();
    }

    /* access modifiers changed from: private */
    public void c(@NonNull l lVar, @Nullable String str) {
        if (str != null) {
            this.f38423b.c(lVar.builder(), str);
        }
    }

    public void afterRender(@NonNull s sVar, @NonNull l lVar) {
        j jVar = this.f38424c;
        if (jVar != null) {
            jVar.a(lVar, this.f38423b);
            return;
        }
        throw new IllegalStateException("Unexpected state, html-renderer is not defined");
    }

    public void configureConfiguration(@NonNull g.b bVar) {
        k.c cVar = this.f38422a;
        if (!cVar.d()) {
            cVar.a(d.e());
            cVar.a(new f());
            cVar.a(new kj.a());
            cVar.a(new kj.k());
            cVar.a(new kj.l());
            cVar.a(new j());
            cVar.a(new i());
            cVar.a(new m());
            cVar.a(new kj.g());
            cVar.a(new kj.b());
            cVar.a(new c());
        }
        this.f38423b = i.g(this.f38425d);
        this.f38424c = cVar.b();
    }

    public void configureVisitor(@NonNull l.b bVar) {
        bVar.b(ko.k.class, new b()).b(ko.l.class, new a());
    }
}
