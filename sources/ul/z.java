package ul;

import em.x;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;

public abstract class z implements x {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46634a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z a(@NotNull Type type) {
            z zVar;
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new x(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                zVar = new k(type);
            } else if (type instanceof WildcardType) {
                zVar = new c0((WildcardType) type);
            } else {
                zVar = new n(type);
            }
            return zVar;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Type O();

    public em.a a(c cVar) {
        T t10;
        Iterator<T> it = getAnnotations().iterator();
        while (true) {
            t10 = null;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            b g10 = ((em.a) next).g();
            if (g10 != null) {
                t10 = g10.b();
            }
            if (Intrinsics.a(t10, cVar)) {
                t10 = next;
                break;
            }
        }
        return (em.a) t10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof z) && Intrinsics.a(O(), ((z) obj).O());
    }

    public int hashCode() {
        return O().hashCode();
    }

    @NotNull
    public String toString() {
        return getClass().getName() + ": " + O();
    }
}
