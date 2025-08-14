package b3;

import android.os.Bundle;
import androidx.lifecycle.m;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f7985d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f7986a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final androidx.savedstate.a f7987b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7988c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a(@NotNull d dVar) {
            return new c(dVar, (DefaultConstructorMarker) null);
        }
    }

    private c(d dVar) {
        this.f7986a = dVar;
        this.f7987b = new androidx.savedstate.a();
    }

    public /* synthetic */ c(d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar);
    }

    @NotNull
    public static final c a(@NotNull d dVar) {
        return f7985d.a(dVar);
    }

    @NotNull
    public final androidx.savedstate.a b() {
        return this.f7987b;
    }

    public final void c() {
        boolean z10;
        m lifecycle = this.f7986a.getLifecycle();
        if (lifecycle.b() == m.b.INITIALIZED) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            lifecycle.a(new Recreator(this.f7986a));
            this.f7987b.e(lifecycle);
            this.f7988c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    public final void d(Bundle bundle) {
        if (!this.f7988c) {
            c();
        }
        m lifecycle = this.f7986a.getLifecycle();
        if (!lifecycle.b().isAtLeast(m.b.STARTED)) {
            this.f7987b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(@NotNull Bundle bundle) {
        this.f7987b.g(bundle);
    }
}
