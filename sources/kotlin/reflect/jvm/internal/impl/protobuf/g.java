package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.i;

public class g {

    /* renamed from: b  reason: collision with root package name */
    private static final g f42696b = new g(true);

    /* renamed from: a  reason: collision with root package name */
    private final Map<a, i.f<?, ?>> f42697a;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Object f42698a;

        /* renamed from: b  reason: collision with root package name */
        private final int f42699b;

        a(Object obj, int i10) {
            this.f42698a = obj;
            this.f42699b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f42698a == aVar.f42698a && this.f42699b == aVar.f42699b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f42698a) * 65535) + this.f42699b;
        }
    }

    g() {
        this.f42697a = new HashMap();
    }

    public static g c() {
        return f42696b;
    }

    public static g d() {
        return new g();
    }

    public final void a(i.f<?, ?> fVar) {
        this.f42697a.put(new a(fVar.b(), fVar.d()), fVar);
    }

    public <ContainingType extends q> i.f<ContainingType, ?> b(ContainingType containingtype, int i10) {
        return this.f42697a.get(new a(containingtype, i10));
    }

    private g(boolean z10) {
        this.f42697a = Collections.emptyMap();
    }
}
