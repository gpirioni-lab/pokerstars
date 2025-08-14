package sk;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

final class w<T> implements m<T>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private Function0<? extends T> f39797a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f39798b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Object f39799c;

    public w(@NotNull Function0<? extends T> function0, Object obj) {
        this.f39797a = function0;
        this.f39798b = g0.f39772a;
        this.f39799c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new h(getValue());
    }

    public T getValue() {
        T t10;
        T t11 = this.f39798b;
        T t12 = g0.f39772a;
        if (t11 != t12) {
            return t11;
        }
        synchronized (this.f39799c) {
            t10 = this.f39798b;
            if (t10 == t12) {
                t10 = this.f39797a.invoke();
                this.f39798b = t10;
                this.f39797a = null;
            }
        }
        return t10;
    }

    public boolean isInitialized() {
        return this.f39798b != g0.f39772a;
    }

    @NotNull
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Function0 function0, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? null : obj);
    }
}
