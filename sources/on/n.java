package on;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Function1<Object, Object> f44475a = b.f44478l;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Function2<Object, Object, Boolean> f44476b = a.f44477l;

    static final class a extends t implements Function2<Object, Object, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f44477l = new a();

        a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(Intrinsics.a(obj, obj2));
        }
    }

    static final class b extends t implements Function1<Object, Object> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f44478l = new b();

        b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            return obj;
        }
    }

    @NotNull
    public static final <T> f<T> a(@NotNull f<? extends T> fVar) {
        if (fVar instanceof l0) {
            return fVar;
        }
        return b(fVar, f44475a, f44476b);
    }

    private static final <T> f<T> b(f<? extends T> fVar, Function1<? super T, ? extends Object> function1, Function2<Object, Object, Boolean> function2) {
        if (fVar instanceof e) {
            e eVar = (e) fVar;
            if (eVar.f44399b == function1 && eVar.f44400c == function2) {
                return fVar;
            }
        }
        return new e(fVar, function1, function2);
    }
}
