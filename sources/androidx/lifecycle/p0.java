package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.a;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class p0 implements a.c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final androidx.savedstate.a f5978a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5979b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f5980c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f5981d;

    static final class a extends t implements Function0<q0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ b1 f5982l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(b1 b1Var) {
            super(0);
            this.f5982l = b1Var;
        }

        @NotNull
        /* renamed from: b */
        public final q0 invoke() {
            return o0.e(this.f5982l);
        }
    }

    public p0(@NotNull androidx.savedstate.a aVar, @NotNull b1 b1Var) {
        this.f5978a = aVar;
        this.f5981d = o.a(new a(b1Var));
    }

    private final q0 c() {
        return (q0) this.f5981d.getValue();
    }

    @NotNull
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5980c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry next : c().B().entrySet()) {
            String str = (String) next.getKey();
            Bundle a10 = ((n0) next.getValue()).h().a();
            if (!Intrinsics.a(a10, Bundle.EMPTY)) {
                bundle.putBundle(str, a10);
            }
        }
        this.f5979b = false;
        return bundle;
    }

    public final Bundle b(@NotNull String str) {
        Bundle bundle;
        d();
        Bundle bundle2 = this.f5980c;
        if (bundle2 != null) {
            bundle = bundle2.getBundle(str);
        } else {
            bundle = null;
        }
        Bundle bundle3 = this.f5980c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f5980c;
        boolean z10 = true;
        if (bundle4 == null || !bundle4.isEmpty()) {
            z10 = false;
        }
        if (z10) {
            this.f5980c = null;
        }
        return bundle;
    }

    public final void d() {
        if (!this.f5979b) {
            Bundle b10 = this.f5978a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.f5980c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (b10 != null) {
                bundle.putAll(b10);
            }
            this.f5980c = bundle;
            this.f5979b = true;
            c();
        }
    }
}
