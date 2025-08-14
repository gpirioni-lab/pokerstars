package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;
import okio.d0;
import retrofit2.c;

final class g extends c.a {

    /* renamed from: b  reason: collision with root package name */
    private final Executor f45946b;

    class a implements c<Object, b<?>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f45947a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Executor f45948b;

        a(Type type, Executor executor) {
            this.f45947a = type;
            this.f45948b = executor;
        }

        /* renamed from: a */
        public b<Object> adapt(b<Object> bVar) {
            Executor executor = this.f45948b;
            return executor == null ? bVar : new b(executor, bVar);
        }

        public Type responseType() {
            return this.f45947a;
        }
    }

    static final class b<T> implements b<T> {

        /* renamed from: a  reason: collision with root package name */
        final Executor f45950a;

        /* renamed from: b  reason: collision with root package name */
        final b<T> f45951b;

        class a implements d<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f45952a;

            a(d dVar) {
                this.f45952a = dVar;
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void c(d dVar, Throwable th2) {
                dVar.onFailure(b.this, th2);
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void d(d dVar, u uVar) {
                if (b.this.f45951b.isCanceled()) {
                    dVar.onFailure(b.this, new IOException("Canceled"));
                } else {
                    dVar.onResponse(b.this, uVar);
                }
            }

            public void onFailure(b<T> bVar, Throwable th2) {
                b.this.f45950a.execute(new i(this, this.f45952a, th2));
            }

            public void onResponse(b<T> bVar, u<T> uVar) {
                b.this.f45950a.execute(new h(this, this.f45952a, uVar));
            }
        }

        b(Executor executor, b<T> bVar) {
            this.f45950a = executor;
            this.f45951b = bVar;
        }

        public void cancel() {
            this.f45951b.cancel();
        }

        public void enqueue(d<T> dVar) {
            Objects.requireNonNull(dVar, "callback == null");
            this.f45951b.enqueue(new a(dVar));
        }

        public u<T> execute() throws IOException {
            return this.f45951b.execute();
        }

        public boolean isCanceled() {
            return this.f45951b.isCanceled();
        }

        public boolean isExecuted() {
            return this.f45951b.isExecuted();
        }

        public Request request() {
            return this.f45951b.request();
        }

        public d0 timeout() {
            return this.f45951b.timeout();
        }

        public b<T> clone() {
            return new b(this.f45950a, this.f45951b.clone());
        }
    }

    g(Executor executor) {
        this.f45946b = executor;
    }

    public c<?, ?> get(Type type, Annotation[] annotationArr, v vVar) {
        Executor executor = null;
        if (c.a.getRawType(type) != b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type g10 = z.g(0, (ParameterizedType) type);
            if (!z.l(annotationArr, x.class)) {
                executor = this.f45946b;
            }
            return new a(g10, executor);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
