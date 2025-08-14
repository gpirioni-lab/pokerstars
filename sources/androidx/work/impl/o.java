package androidx.work.impl;

import androidx.annotation.NonNull;
import androidx.lifecycle.d0;
import androidx.work.impl.utils.futures.c;
import androidx.work.s;

public class o implements s {

    /* renamed from: c  reason: collision with root package name */
    private final d0<s.b> f7639c = new d0<>();

    /* renamed from: d  reason: collision with root package name */
    private final c<s.b.c> f7640d = c.s();

    public o() {
        a(s.f7734b);
    }

    public void a(@NonNull s.b bVar) {
        this.f7639c.postValue(bVar);
        if (bVar instanceof s.b.c) {
            this.f7640d.o((s.b.c) bVar);
        } else if (bVar instanceof s.b.a) {
            this.f7640d.p(((s.b.a) bVar).a());
        }
    }
}
