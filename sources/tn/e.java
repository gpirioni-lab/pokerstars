package tn;

import cl.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class e implements d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Object f46541a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final n<Object, j<?>, Object, Unit> f46542b;

    /* renamed from: c  reason: collision with root package name */
    private final n<j<?>, Object, Object, Function1<Throwable, Unit>> f46543c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final n<Object, Object, Object, Object> f46544d;

    public e(@NotNull Object obj, @NotNull n<Object, ? super j<?>, Object, Unit> nVar, n<? super j<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> nVar2) {
        this.f46541a = obj;
        this.f46542b = nVar;
        this.f46543c = nVar2;
        this.f46544d = k.f46568a;
    }

    @NotNull
    public n<Object, j<?>, Object, Unit> a() {
        return this.f46542b;
    }

    public n<j<?>, Object, Object, Function1<Throwable, Unit>> b() {
        return this.f46543c;
    }

    @NotNull
    public n<Object, Object, Object, Object> c() {
        return this.f46544d;
    }

    @NotNull
    public Object d() {
        return this.f46541a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, n nVar, n nVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, nVar, (i10 & 4) != 0 ? null : nVar2);
    }
}
