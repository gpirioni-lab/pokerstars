package oj;

import androidx.annotation.NonNull;
import bj.l;
import bj.s;
import bj.t;
import lo.d;

public class d extends bj.a {

    /* renamed from: a  reason: collision with root package name */
    private final a f39416a = new a();

    class a implements l.c<c> {
        a() {
        }

        /* renamed from: b */
        public void a(@NonNull l lVar, @NonNull c cVar) {
            int length = lVar.length();
            lVar.s(cVar);
            t.j(lVar.builder(), cVar.m().a(lVar.v(), lVar.n()), length, lVar.length());
        }
    }

    d() {
    }

    @NonNull
    public static d b() {
        return new d();
    }

    @NonNull
    public d a(int i10, char c10, char c11, @NonNull s sVar) {
        this.f39416a.a(i10, c10, c11, sVar);
        return this;
    }

    public void configureParser(@NonNull d.b bVar) {
        for (no.a g10 : this.f39416a.b()) {
            bVar.g(g10);
        }
    }

    public void configureVisitor(@NonNull l.b bVar) {
        bVar.b(c.class, new a());
    }
}
