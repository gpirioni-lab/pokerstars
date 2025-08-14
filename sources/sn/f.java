package sn;

import kotlin.coroutines.CoroutineContext;
import ln.o1;
import org.jetbrains.annotations.NotNull;

public class f extends o1 {

    /* renamed from: c  reason: collision with root package name */
    private final int f46449c;

    /* renamed from: d  reason: collision with root package name */
    private final int f46450d;

    /* renamed from: e  reason: collision with root package name */
    private final long f46451e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f46452f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private a f46453g = b1();

    public f(int i10, int i11, long j10, @NotNull String str) {
        this.f46449c = i10;
        this.f46450d = i11;
        this.f46451e = j10;
        this.f46452f = str;
    }

    private final a b1() {
        return new a(this.f46449c, this.f46450d, this.f46451e, this.f46452f);
    }

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        a.A(this.f46453g, runnable, (i) null, false, 6, (Object) null);
    }

    public void Y0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        a.A(this.f46453g, runnable, (i) null, true, 2, (Object) null);
    }

    public final void c1(@NotNull Runnable runnable, @NotNull i iVar, boolean z10) {
        this.f46453g.u(runnable, iVar, z10);
    }
}
