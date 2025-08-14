package kotlinx.serialization.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.d;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;
import wn.c;

@Metadata(bv = {}, d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a4\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0004\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0001H\u0000\u001aB\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002,\u0010\u0004\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0007H\u0000\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u0010"}, d2 = {"T", "Lkotlin/Function1;", "Lkotlin/reflect/d;", "Lwn/c;", "factory", "Lkotlinx/serialization/internal/a2;", "a", "Lkotlin/Function2;", "", "", "Lkotlin/reflect/p;", "Lkotlinx/serialization/internal/m1;", "b", "", "Z", "useClassValue", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f43561a;

    static {
        Object obj;
        try {
            t.a aVar = t.f39789b;
            obj = t.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            t.a aVar2 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        if (t.h(obj)) {
            Class cls = (Class) obj;
            obj = Boolean.TRUE;
        }
        Object b10 = t.b(obj);
        Boolean bool = Boolean.FALSE;
        if (t.g(b10)) {
            b10 = bool;
        }
        f43561a = ((Boolean) b10).booleanValue();
    }

    @NotNull
    public static final <T> a2<T> a(@NotNull Function1<? super d<?>, ? extends c<T>> function1) {
        return f43561a ? new s(function1) : new w(function1);
    }

    @NotNull
    public static final <T> m1<T> b(@NotNull Function2<? super d<Object>, ? super List<? extends p>, ? extends c<T>> function2) {
        return f43561a ? new t(function2) : new x(function2);
    }
}
