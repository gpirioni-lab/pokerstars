package androidx.lifecycle;

import androidx.lifecycle.m;
import androidx.savedstate.a;
import org.jetbrains.annotations.NotNull;

public final class SavedStateHandleController implements s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f5897a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final n0 f5898b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5899c;

    public SavedStateHandleController(@NotNull String str, @NotNull n0 n0Var) {
        this.f5897a = str;
        this.f5898b = n0Var;
    }

    public final void a(@NotNull a aVar, @NotNull m mVar) {
        if (!this.f5899c) {
            this.f5899c = true;
            mVar.a(this);
            aVar.h(this.f5897a, this.f5898b.h());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner".toString());
    }

    @NotNull
    public final n0 b() {
        return this.f5898b;
    }

    public final boolean c() {
        return this.f5899c;
    }

    public void k(@NotNull v vVar, @NotNull m.a aVar) {
        if (aVar == m.a.ON_DESTROY) {
            this.f5899c = false;
            vVar.getLifecycle().d(this);
        }
    }
}
