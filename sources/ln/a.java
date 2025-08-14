package ln;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public abstract class a<T> extends g2 implements d<T>, m0 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final CoroutineContext f43715c;

    public a(@NotNull CoroutineContext coroutineContext, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            m0((y1) coroutineContext.get(y1.f43843c0));
        }
        this.f43715c = coroutineContext.plus(this);
    }

    /* access modifiers changed from: protected */
    public final void A0(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            R0(c0Var.f43726a, c0Var.a());
            return;
        }
        S0(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String N() {
        return q0.a(this) + " was cancelled";
    }

    /* access modifiers changed from: protected */
    public void Q0(Object obj) {
        C(obj);
    }

    /* access modifiers changed from: protected */
    public void R0(@NotNull Throwable th2, boolean z10) {
    }

    /* access modifiers changed from: protected */
    public void S0(T t10) {
    }

    public final <R> void U0(@NotNull o0 o0Var, R r10, @NotNull Function2<? super R, ? super d<? super T>, ? extends Object> function2) {
        o0Var.invoke(function2, r10, this);
    }

    @NotNull
    public CoroutineContext W() {
        return this.f43715c;
    }

    @NotNull
    public final CoroutineContext getContext() {
        return this.f43715c;
    }

    public boolean isActive() {
        return super.isActive();
    }

    public final void l0(@NotNull Throwable th2) {
        l0.a(this.f43715c, th2);
    }

    public final void resumeWith(@NotNull Object obj) {
        Object t02 = t0(g0.d(obj, (Function1) null, 1, (Object) null));
        if (t02 != h2.f43777b) {
            Q0(t02);
        }
    }

    @NotNull
    public String v0() {
        String b10 = i0.b(this.f43715c);
        if (b10 == null) {
            return super.v0();
        }
        return '\"' + b10 + "\":" + super.v0();
    }
}
