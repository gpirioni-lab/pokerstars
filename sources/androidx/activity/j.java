package androidx.activity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public final class j {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Executor f425a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<Unit> f426b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Object f427c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private int f428d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f429e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f430f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<Function0<Unit>> f431g = new ArrayList();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f432h = new i(this);

    public j(@NotNull Executor executor, @NotNull Function0<Unit> function0) {
        this.f425a = executor;
        this.f426b = function0;
    }

    /* access modifiers changed from: private */
    public static final void d(j jVar) {
        synchronized (jVar.f427c) {
            jVar.f429e = false;
            if (jVar.f428d == 0 && !jVar.f430f) {
                jVar.f426b.invoke();
                jVar.b();
            }
            Unit unit = Unit.f39065a;
        }
    }

    public final void b() {
        synchronized (this.f427c) {
            this.f430f = true;
            for (Function0 invoke : this.f431g) {
                invoke.invoke();
            }
            this.f431g.clear();
            Unit unit = Unit.f39065a;
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f427c) {
            z10 = this.f430f;
        }
        return z10;
    }
}
