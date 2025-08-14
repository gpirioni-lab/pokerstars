package androidx.activity;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    private boolean f433a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f434b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private Function0<Unit> f435c;

    public l(boolean z10) {
        this.f433a = z10;
    }

    public final void a(@NotNull a aVar) {
        this.f434b.add(aVar);
    }

    public abstract void b();

    public final boolean c() {
        return this.f433a;
    }

    public final void d() {
        for (a cancel : this.f434b) {
            cancel.cancel();
        }
    }

    public final void e(@NotNull a aVar) {
        this.f434b.remove(aVar);
    }

    public final void f(boolean z10) {
        this.f433a = z10;
        Function0<Unit> function0 = this.f435c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void g(Function0<Unit> function0) {
        this.f435c = function0;
    }
}
