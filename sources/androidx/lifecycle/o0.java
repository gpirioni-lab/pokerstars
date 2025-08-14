package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.m;
import androidx.lifecycle.x0;
import androidx.savedstate.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class o0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a.b<b3.d> f5968a = new b();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a.b<b1> f5969b = new c();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a.b<Bundle> f5970c = new a();

    public static final class a implements a.b<Bundle> {
        a() {
        }
    }

    public static final class b implements a.b<b3.d> {
        b() {
        }
    }

    public static final class c implements a.b<b1> {
        c() {
        }
    }

    static final class d extends t implements Function1<o2.a, q0> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f5971l = new d();

        d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final q0 invoke(@NotNull o2.a aVar) {
            return new q0();
        }
    }

    private static final n0 a(b3.d dVar, b1 b1Var, String str, Bundle bundle) {
        p0 d10 = d(dVar);
        q0 e10 = e(b1Var);
        n0 n0Var = e10.B().get(str);
        if (n0Var != null) {
            return n0Var;
        }
        n0 a10 = n0.f5955f.a(d10.b(str), bundle);
        e10.B().put(str, a10);
        return a10;
    }

    @NotNull
    public static final n0 b(@NotNull o2.a aVar) {
        b3.d dVar = (b3.d) aVar.a(f5968a);
        if (dVar != null) {
            b1 b1Var = (b1) aVar.a(f5969b);
            if (b1Var != null) {
                Bundle bundle = (Bundle) aVar.a(f5970c);
                String str = (String) aVar.a(x0.c.f6025c);
                if (str != null) {
                    return a(dVar, b1Var, str, bundle);
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final <T extends b3.d & b1> void c(@NotNull T t10) {
        boolean z10;
        m.b b10 = t10.getLifecycle().b();
        if (b10 == m.b.INITIALIZED || b10 == m.b.CREATED) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (t10.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            p0 p0Var = new p0(t10.getSavedStateRegistry(), (b1) t10);
            t10.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", p0Var);
            t10.getLifecycle().a(new SavedStateHandleAttacher(p0Var));
        }
    }

    @NotNull
    public static final p0 d(@NotNull b3.d dVar) {
        p0 p0Var;
        a.c c10 = dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        if (c10 instanceof p0) {
            p0Var = (p0) c10;
        } else {
            p0Var = null;
        }
        if (p0Var != null) {
            return p0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    @NotNull
    public static final q0 e(@NotNull b1 b1Var) {
        Class cls = q0.class;
        o2.c cVar = new o2.c();
        cVar.a(n0.b(cls), d.f5971l);
        return (q0) new x0(b1Var, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", cls);
    }
}
