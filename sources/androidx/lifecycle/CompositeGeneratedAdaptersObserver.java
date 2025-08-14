package androidx.lifecycle;

import androidx.lifecycle.m;
import org.jetbrains.annotations.NotNull;

public final class CompositeGeneratedAdaptersObserver implements s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k[] f5844a;

    public CompositeGeneratedAdaptersObserver(@NotNull k[] kVarArr) {
        this.f5844a = kVarArr;
    }

    public void k(@NotNull v vVar, @NotNull m.a aVar) {
        c0 c0Var = new c0();
        for (k a10 : this.f5844a) {
            a10.a(vVar, aVar, false, c0Var);
        }
        for (k a11 : this.f5844a) {
            a11.a(vVar, aVar, true, c0Var);
        }
    }
}
