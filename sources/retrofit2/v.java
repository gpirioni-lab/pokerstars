package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.a;
import retrofit2.c;
import retrofit2.f;

public final class v {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Method, w<?>> f46104a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    final Call.Factory f46105b;

    /* renamed from: c  reason: collision with root package name */
    final HttpUrl f46106c;

    /* renamed from: d  reason: collision with root package name */
    final List<f.a> f46107d;

    /* renamed from: e  reason: collision with root package name */
    final List<c.a> f46108e;

    /* renamed from: f  reason: collision with root package name */
    final Executor f46109f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f46110g;

    class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private final r f46111a = r.f();

        /* renamed from: b  reason: collision with root package name */
        private final Object[] f46112b = new Object[0];

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Class f46113c;

        a(Class cls) {
            this.f46113c = cls;
        }

        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f46112b;
            }
            if (this.f46111a.h(method)) {
                return this.f46111a.g(method, this.f46113c, obj, objArr);
            }
            return v.this.c(method).a(objArr);
        }
    }

    v(Call.Factory factory, HttpUrl httpUrl, List<f.a> list, List<c.a> list2, Executor executor, boolean z10) {
        this.f46105b = factory;
        this.f46106c = httpUrl;
        this.f46107d = list;
        this.f46108e = list2;
        this.f46109f = executor;
        this.f46110g = z10;
    }

    private void j(Class<?> cls) {
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<?> cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                    sb2.append(cls2.getName());
                    if (cls2 != cls) {
                        sb2.append(" which is an interface of ");
                        sb2.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb2.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            if (this.f46110g) {
                r f10 = r.f();
                for (Method method : cls.getDeclaredMethods()) {
                    if (!f10.h(method) && !Modifier.isStatic(method.getModifiers())) {
                        c(method);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public c<?, ?> a(Type type, Annotation[] annotationArr) {
        return d((c.a) null, type, annotationArr);
    }

    public <T> T b(Class<T> cls) {
        j(cls);
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* access modifiers changed from: package-private */
    public w<?> c(Method method) {
        w<?> wVar;
        w<?> wVar2 = this.f46104a.get(method);
        if (wVar2 != null) {
            return wVar2;
        }
        synchronized (this.f46104a) {
            wVar = this.f46104a.get(method);
            if (wVar == null) {
                wVar = w.b(this, method);
                this.f46104a.put(method, wVar);
            }
        }
        return wVar;
    }

    public c<?, ?> d(c.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f46108e.indexOf(aVar) + 1;
        int size = this.f46108e.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            c<?, ?> cVar = this.f46108e.get(i10).get(type, annotationArr, this);
            if (cVar != null) {
                return cVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f46108e.get(i11).getClass().getName());
            }
            sb2.append(10);
        }
        sb2.append("  Tried:");
        int size2 = this.f46108e.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f46108e.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> e(f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f46107d.indexOf(aVar) + 1;
        int size = this.f46107d.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            f<?, RequestBody> c10 = this.f46107d.get(i10).c(type, annotationArr, annotationArr2, this);
            if (c10 != null) {
                return c10;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f46107d.get(i11).getClass().getName());
            }
            sb2.append(10);
        }
        sb2.append("  Tried:");
        int size2 = this.f46107d.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f46107d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<ResponseBody, T> f(f.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f46107d.indexOf(aVar) + 1;
        int size = this.f46107d.size();
        for (int i10 = indexOf; i10 < size; i10++) {
            f<ResponseBody, ?> d10 = this.f46107d.get(i10).d(type, annotationArr, this);
            if (d10 != null) {
                return d10;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < indexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f46107d.get(i11).getClass().getName());
            }
            sb2.append(10);
        }
        sb2.append("  Tried:");
        int size2 = this.f46107d.size();
        while (indexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f46107d.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return e((f.a) null, type, annotationArr, annotationArr2);
    }

    public <T> f<ResponseBody, T> h(Type type, Annotation[] annotationArr) {
        return f((f.a) null, type, annotationArr);
    }

    public <T> f<T, String> i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f46107d.size();
        for (int i10 = 0; i10 < size; i10++) {
            f<?, String> e10 = this.f46107d.get(i10).e(type, annotationArr, this);
            if (e10 != null) {
                return e10;
            }
        }
        return a.d.f45935a;
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final r f46115a;

        /* renamed from: b  reason: collision with root package name */
        private Call.Factory f46116b;

        /* renamed from: c  reason: collision with root package name */
        private HttpUrl f46117c;

        /* renamed from: d  reason: collision with root package name */
        private final List<f.a> f46118d;

        /* renamed from: e  reason: collision with root package name */
        private final List<c.a> f46119e;

        /* renamed from: f  reason: collision with root package name */
        private Executor f46120f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f46121g;

        b(r rVar) {
            this.f46118d = new ArrayList();
            this.f46119e = new ArrayList();
            this.f46115a = rVar;
        }

        public b a(c.a aVar) {
            List<c.a> list = this.f46119e;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b b(f.a aVar) {
            List<f.a> list = this.f46118d;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return d(HttpUrl.get(str));
        }

        public b d(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            List<String> pathSegments = httpUrl.pathSegments();
            if ("".equals(pathSegments.get(pathSegments.size() - 1))) {
                this.f46117c = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        public v e() {
            if (this.f46117c != null) {
                Call.Factory factory = this.f46116b;
                if (factory == null) {
                    factory = new OkHttpClient();
                }
                Call.Factory factory2 = factory;
                Executor executor = this.f46120f;
                if (executor == null) {
                    executor = this.f46115a.b();
                }
                Executor executor2 = executor;
                ArrayList arrayList = new ArrayList(this.f46119e);
                arrayList.addAll(this.f46115a.a(executor2));
                ArrayList arrayList2 = new ArrayList(this.f46118d.size() + 1 + this.f46115a.d());
                arrayList2.add(new a());
                arrayList2.addAll(this.f46118d);
                arrayList2.addAll(this.f46115a.c());
                return new v(factory2, this.f46117c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor2, this.f46121g);
            }
            throw new IllegalStateException("Base URL required.");
        }

        public b f(Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.f46116b = factory;
            return this;
        }

        public b g(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return f(okHttpClient);
        }

        public b() {
            this(r.f());
        }
    }
}
