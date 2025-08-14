package sk;

import androidx.concurrent.futures.b;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

final class v<T> implements m<T>, Serializable {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f39792d = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater<v<?>, Object> f39793e = AtomicReferenceFieldUpdater.newUpdater(v.class, Object.class, "b");

    /* renamed from: a  reason: collision with root package name */
    private volatile Function0<? extends T> f39794a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f39795b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Object f39796c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public v(@NotNull Function0<? extends T> function0) {
        this.f39794a = function0;
        g0 g0Var = g0.f39772a;
        this.f39795b = g0Var;
        this.f39796c = g0Var;
    }

    private final Object writeReplace() {
        return new h(getValue());
    }

    public T getValue() {
        T t10 = this.f39795b;
        T t11 = g0.f39772a;
        if (t10 != t11) {
            return t10;
        }
        Function0<? extends T> function0 = this.f39794a;
        if (function0 != null) {
            T invoke = function0.invoke();
            if (b.a(f39793e, this, t11, invoke)) {
                this.f39794a = null;
                return invoke;
            }
        }
        return this.f39795b;
    }

    public boolean isInitialized() {
        return this.f39795b != g0.f39772a;
    }

    @NotNull
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
