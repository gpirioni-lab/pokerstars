package tn;

import cl.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class g<Q> implements f<Q> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Object f46545a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final n<Object, j<?>, Object, Unit> f46546b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final n<Object, Object, Object, Object> f46547c;

    /* renamed from: d  reason: collision with root package name */
    private final n<j<?>, Object, Object, Function1<Throwable, Unit>> f46548d;

    public g(@NotNull Object obj, @NotNull n<Object, ? super j<?>, Object, Unit> nVar, @NotNull n<Object, Object, Object, ? extends Object> nVar2, n<? super j<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> nVar3) {
        this.f46545a = obj;
        this.f46546b = nVar;
        this.f46547c = nVar2;
        this.f46548d = nVar3;
    }

    @NotNull
    public n<Object, j<?>, Object, Unit> a() {
        return this.f46546b;
    }

    public n<j<?>, Object, Object, Function1<Throwable, Unit>> b() {
        return this.f46548d;
    }

    @NotNull
    public n<Object, Object, Object, Object> c() {
        return this.f46547c;
    }

    @NotNull
    public Object d() {
        return this.f46545a;
    }
}
