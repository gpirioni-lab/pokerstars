package kotlinx.serialization.internal;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.d;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;
import wn.c;

@Metadata(bv = {}, d1 = {"\u00009\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0003\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012,\u0010\u0012\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r0\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r0\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000e\u0010\u000fR:\u0010\u0012\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r0\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/internal/t;", "T", "Lkotlinx/serialization/internal/m1;", "kotlinx/serialization/internal/t$a", "b", "()Lkotlinx/serialization/internal/t$a;", "Lkotlin/reflect/d;", "", "key", "", "Lkotlin/reflect/p;", "types", "Lsk/t;", "Lwn/c;", "a", "(Lkotlin/reflect/d;Ljava/util/List;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "compute", "Lkotlinx/serialization/internal/t$a;", "classValue", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
final class t<T> implements m1<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function2<d<Object>, List<? extends p>, c<T>> f43587a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f43588b = b();

    @Metadata(bv = {}, d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001¨\u0006\u0003"}, d2 = {"kotlinx/serialization/internal/t$a", "Ljava/lang/ClassValue;", "Lkotlinx/serialization/internal/l1;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ClassValue<l1<T>> {
        a() {
        }
    }

    public t(@NotNull Function2<? super d<Object>, ? super List<? extends p>, ? extends c<T>> function2) {
        this.f43587a = function2;
    }

    private final a b() {
        return new a();
    }

    @NotNull
    public Object a(@NotNull d<Object> dVar, @NotNull List<? extends p> list) {
        Object obj;
        ConcurrentHashMap a10 = ((l1) this.f43588b.get(bl.a.b(dVar))).f43552a;
        Object obj2 = a10.get(list);
        if (obj2 == null) {
            try {
                t.a aVar = sk.t.f39789b;
                obj = sk.t.b(this.f43587a.invoke(dVar, list));
            } catch (Throwable th2) {
                t.a aVar2 = sk.t.f39789b;
                obj = sk.t.b(u.a(th2));
            }
            sk.t a11 = sk.t.a(obj);
            Object putIfAbsent = a10.putIfAbsent(list, a11);
            if (putIfAbsent == null) {
                obj2 = a11;
            } else {
                obj2 = putIfAbsent;
            }
        }
        return ((sk.t) obj2).j();
    }
}
