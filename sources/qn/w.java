package qn;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import ln.k2;
import org.jetbrains.annotations.NotNull;

public final class w {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final w f45902a;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f45903b = i0.f("kotlinx.coroutines.fast.service.loader", true);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final k2 f45904c;

    static {
        w wVar = new w();
        f45902a = wVar;
        f45904c = wVar.a();
    }

    private w() {
    }

    private final k2 a() {
        List<v> list;
        T t10;
        k2 e10;
        Class<v> cls = v.class;
        try {
            if (f45903b) {
                list = l.f45863a.c();
            } else {
                list = q.I(o.c(ServiceLoader.load(cls, cls.getClassLoader()).iterator()));
            }
            Iterator<T> it = list.iterator();
            if (!it.hasNext()) {
                t10 = null;
            } else {
                t10 = it.next();
                if (it.hasNext()) {
                    int c10 = ((v) t10).c();
                    do {
                        T next = it.next();
                        int c11 = ((v) next).c();
                        if (c10 < c11) {
                            t10 = next;
                            c10 = c11;
                        }
                    } while (it.hasNext());
                }
            }
            v vVar = (v) t10;
            if (vVar == null || (e10 = x.e(vVar, list)) == null) {
                return x.b((Throwable) null, (String) null, 3, (Object) null);
            }
            return e10;
        } catch (Throwable th2) {
            return x.b(th2, (String) null, 2, (Object) null);
        }
    }
}
