package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import java.util.List;

public final class o extends n {

    /* renamed from: a  reason: collision with root package name */
    private final List<n> f2353a;

    public void a() {
        for (n a10 : this.f2353a) {
            a10.a();
        }
    }

    public void b(@NonNull w wVar) {
        for (n b10 : this.f2353a) {
            b10.b(wVar);
        }
    }

    public void c(@NonNull p pVar) {
        for (n c10 : this.f2353a) {
            c10.c(pVar);
        }
    }

    @NonNull
    public List<n> d() {
        return this.f2353a;
    }
}
