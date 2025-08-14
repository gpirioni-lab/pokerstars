package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class p {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f5150b = true;

    /* renamed from: c  reason: collision with root package name */
    private static final Class<?> f5151c = c();

    /* renamed from: d  reason: collision with root package name */
    private static volatile p f5152d;

    /* renamed from: e  reason: collision with root package name */
    static final p f5153e = new p(true);

    /* renamed from: a  reason: collision with root package name */
    private final Map<a, y.e<?, ?>> f5154a;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Object f5155a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5156b;

        a(Object obj, int i10) {
            this.f5155a = obj;
            this.f5156b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f5155a == aVar.f5155a && this.f5156b == aVar.f5156b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f5155a) * 65535) + this.f5156b;
        }
    }

    p() {
        this.f5154a = new HashMap();
    }

    public static p b() {
        p pVar = f5152d;
        if (pVar == null) {
            synchronized (p.class) {
                pVar = f5152d;
                if (pVar == null) {
                    if (f5150b) {
                        pVar = o.a();
                    } else {
                        pVar = f5153e;
                    }
                    f5152d = pVar;
                }
            }
        }
        return pVar;
    }

    static Class<?> c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public <ContainingType extends r0> y.e<ContainingType, ?> a(ContainingType containingtype, int i10) {
        return this.f5154a.get(new a(containingtype, i10));
    }

    p(boolean z10) {
        this.f5154a = Collections.emptyMap();
    }
}
