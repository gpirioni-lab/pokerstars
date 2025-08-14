package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.c;

@IgnoreJRERequirement
final class e extends c.a {

    /* renamed from: b  reason: collision with root package name */
    static final c.a f45938b = new e();

    @IgnoreJRERequirement
    private static final class a<R> implements c<R, CompletableFuture<R>> {

        /* renamed from: a  reason: collision with root package name */
        private final Type f45939a;

        @IgnoreJRERequirement
        /* renamed from: retrofit2.e$a$a  reason: collision with other inner class name */
        private class C0852a implements d<R> {

            /* renamed from: a  reason: collision with root package name */
            private final CompletableFuture<R> f45940a;

            public C0852a(CompletableFuture<R> completableFuture) {
                this.f45940a = completableFuture;
            }

            public void onFailure(b<R> bVar, Throwable th2) {
                this.f45940a.completeExceptionally(th2);
            }

            public void onResponse(b<R> bVar, u<R> uVar) {
                if (uVar.f()) {
                    this.f45940a.complete(uVar.a());
                } else {
                    this.f45940a.completeExceptionally(new j(uVar));
                }
            }
        }

        a(Type type) {
            this.f45939a = type;
        }

        /* renamed from: a */
        public CompletableFuture<R> adapt(b<R> bVar) {
            b bVar2 = new b(bVar);
            bVar.enqueue(new C0852a(bVar2));
            return bVar2;
        }

        public Type responseType() {
            return this.f45939a;
        }
    }

    @IgnoreJRERequirement
    private static final class b<T> extends CompletableFuture<T> {

        /* renamed from: a  reason: collision with root package name */
        private final b<?> f45942a;

        b(b<?> bVar) {
            this.f45942a = bVar;
        }

        public boolean cancel(boolean z10) {
            if (z10) {
                this.f45942a.cancel();
            }
            return super.cancel(z10);
        }
    }

    @IgnoreJRERequirement
    private static final class c<R> implements c<R, CompletableFuture<u<R>>> {

        /* renamed from: a  reason: collision with root package name */
        private final Type f45943a;

        @IgnoreJRERequirement
        private class a implements d<R> {

            /* renamed from: a  reason: collision with root package name */
            private final CompletableFuture<u<R>> f45944a;

            public a(CompletableFuture<u<R>> completableFuture) {
                this.f45944a = completableFuture;
            }

            public void onFailure(b<R> bVar, Throwable th2) {
                this.f45944a.completeExceptionally(th2);
            }

            public void onResponse(b<R> bVar, u<R> uVar) {
                this.f45944a.complete(uVar);
            }
        }

        c(Type type) {
            this.f45943a = type;
        }

        /* renamed from: a */
        public CompletableFuture<u<R>> adapt(b<R> bVar) {
            b bVar2 = new b(bVar);
            bVar.enqueue(new a(bVar2));
            return bVar2;
        }

        public Type responseType() {
            return this.f45943a;
        }
    }

    e() {
    }

    public c<?, ?> get(Type type, Annotation[] annotationArr, v vVar) {
        if (c.a.getRawType(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type parameterUpperBound = c.a.getParameterUpperBound(0, (ParameterizedType) type);
            if (c.a.getRawType(parameterUpperBound) != u.class) {
                return new a(parameterUpperBound);
            }
            if (parameterUpperBound instanceof ParameterizedType) {
                return new c(c.a.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
