package retrofit2;

import com.google.firebase.perf.FirebasePerformance;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.d;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.z;

abstract class k<ResponseT, ReturnT> extends w<ReturnT> {

    /* renamed from: a  reason: collision with root package name */
    private final t f45963a;

    /* renamed from: b  reason: collision with root package name */
    private final Call.Factory f45964b;

    /* renamed from: c  reason: collision with root package name */
    private final f<ResponseBody, ResponseT> f45965c;

    static final class a<ResponseT, ReturnT> extends k<ResponseT, ReturnT> {

        /* renamed from: d  reason: collision with root package name */
        private final c<ResponseT, ReturnT> f45966d;

        a(t tVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, c<ResponseT, ReturnT> cVar) {
            super(tVar, factory, fVar);
            this.f45966d = cVar;
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [retrofit2.b, retrofit2.b<ResponseT>] */
        /* access modifiers changed from: protected */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public ReturnT c(retrofit2.b<ResponseT> r1, java.lang.Object[] r2) {
            /*
                r0 = this;
                retrofit2.c<ResponseT, ReturnT> r2 = r0.f45966d
                java.lang.Object r1 = r2.adapt(r1)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.k.a.c(retrofit2.b, java.lang.Object[]):java.lang.Object");
        }
    }

    static final class b<ResponseT> extends k<ResponseT, Object> {

        /* renamed from: d  reason: collision with root package name */
        private final c<ResponseT, b<ResponseT>> f45967d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f45968e;

        b(t tVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, c<ResponseT, b<ResponseT>> cVar, boolean z10) {
            super(tVar, factory, fVar);
            this.f45967d = cVar;
            this.f45968e = z10;
        }

        /* access modifiers changed from: protected */
        public Object c(b<ResponseT> bVar, Object[] objArr) {
            b bVar2 = (b) this.f45967d.adapt(bVar);
            d dVar = objArr[objArr.length - 1];
            try {
                if (this.f45968e) {
                    return m.b(bVar2, dVar);
                }
                return m.a(bVar2, dVar);
            } catch (Exception e10) {
                return m.d(e10, dVar);
            }
        }
    }

    static final class c<ResponseT> extends k<ResponseT, Object> {

        /* renamed from: d  reason: collision with root package name */
        private final c<ResponseT, b<ResponseT>> f45969d;

        c(t tVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, c<ResponseT, b<ResponseT>> cVar) {
            super(tVar, factory, fVar);
            this.f45969d = cVar;
        }

        /* access modifiers changed from: protected */
        public Object c(b<ResponseT> bVar, Object[] objArr) {
            b bVar2 = (b) this.f45969d.adapt(bVar);
            d dVar = objArr[objArr.length - 1];
            try {
                return m.c(bVar2, dVar);
            } catch (Exception e10) {
                return m.d(e10, dVar);
            }
        }
    }

    k(t tVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar) {
        this.f45963a = tVar;
        this.f45964b = factory;
        this.f45965c = fVar;
    }

    private static <ResponseT, ReturnT> c<ResponseT, ReturnT> d(v vVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return vVar.a(type, annotationArr);
        } catch (RuntimeException e10) {
            throw z.n(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> f<ResponseBody, ResponseT> e(v vVar, Method method, Type type) {
        try {
            return vVar.h(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw z.n(method, e10, "Unable to create converter for %s", type);
        }
    }

    static <ResponseT, ReturnT> k<ResponseT, ReturnT> f(v vVar, Method method, t tVar) {
        Type type;
        boolean z10;
        Class<u> cls = u.class;
        boolean z11 = tVar.f46075k;
        Annotation[] annotations = method.getAnnotations();
        if (z11) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type f10 = z.f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (z.h(f10) != cls || !(f10 instanceof ParameterizedType)) {
                z10 = false;
            } else {
                f10 = z.g(0, (ParameterizedType) f10);
                z10 = true;
            }
            type = new z.b((Type) null, b.class, f10);
            annotations = y.a(annotations);
        } else {
            type = method.getGenericReturnType();
            z10 = false;
        }
        c d10 = d(vVar, method, type, annotations);
        Type responseType = d10.responseType();
        if (responseType == Response.class) {
            throw z.m(method, "'" + z.h(responseType).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (responseType == cls) {
            throw z.m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        } else if (!tVar.f46067c.equals(FirebasePerformance.HttpMethod.HEAD) || Void.class.equals(responseType)) {
            f e10 = e(vVar, method, responseType);
            Call.Factory factory = vVar.f46105b;
            if (!z11) {
                return new a(tVar, factory, e10, d10);
            }
            if (z10) {
                return new c(tVar, factory, e10, d10);
            }
            return new b(tVar, factory, e10, d10, false);
        } else {
            throw z.m(method, "HEAD method must use Void as response type.", new Object[0]);
        }
    }

    /* access modifiers changed from: package-private */
    public final ReturnT a(Object[] objArr) {
        return c(new n(this.f45963a, objArr, this.f45964b, this.f45965c), objArr);
    }

    /* access modifiers changed from: protected */
    public abstract ReturnT c(b<ResponseT> bVar, Object[] objArr);
}
