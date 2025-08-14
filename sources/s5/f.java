package s5;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import n6.j;
import s5.e;

public class f {

    /* renamed from: b  reason: collision with root package name */
    private static final e.a<?> f14890b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f14891a = new HashMap();

    class a implements e.a<Object> {
        a() {
        }

        @NonNull
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @NonNull
        public e<Object> b(@NonNull Object obj) {
            return new b(obj);
        }
    }

    private static final class b implements e<Object> {

        /* renamed from: a  reason: collision with root package name */
        private final Object f14892a;

        b(@NonNull Object obj) {
            this.f14892a = obj;
        }

        @NonNull
        public Object a() {
            return this.f14892a;
        }

        public void b() {
        }
    }

    @NonNull
    public synchronized <T> e<T> a(@NonNull T t10) {
        e.a<?> aVar;
        j.d(t10);
        aVar = this.f14891a.get(t10.getClass());
        if (aVar == null) {
            Iterator<e.a<?>> it = this.f14891a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e.a<?> next = it.next();
                if (next.a().isAssignableFrom(t10.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f14890b;
        }
        return aVar.b(t10);
    }

    public synchronized void b(@NonNull e.a<?> aVar) {
        this.f14891a.put(aVar.a(), aVar);
    }
}
