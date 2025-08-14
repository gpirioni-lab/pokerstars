package androidx.lifecycle;

import androidx.lifecycle.m;
import org.jetbrains.annotations.NotNull;

public final class SavedStateHandleAttacher implements s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final p0 f5896a;

    public SavedStateHandleAttacher(@NotNull p0 p0Var) {
        this.f5896a = p0Var;
    }

    public void k(@NotNull v vVar, @NotNull m.a aVar) {
        boolean z10;
        if (aVar == m.a.ON_CREATE) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            vVar.getLifecycle().d(this);
            this.f5896a.d();
            return;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
    }
}
