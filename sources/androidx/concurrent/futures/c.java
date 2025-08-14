package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class c {

    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        Object f3254a;

        /* renamed from: b  reason: collision with root package name */
        d<T> f3255b;

        /* renamed from: c  reason: collision with root package name */
        private e<Void> f3256c = e.a();

        /* renamed from: d  reason: collision with root package name */
        private boolean f3257d;

        a() {
        }

        private void e() {
            this.f3254a = null;
            this.f3255b = null;
            this.f3256c = null;
        }

        public void a(@NonNull Runnable runnable, @NonNull Executor executor) {
            e<Void> eVar = this.f3256c;
            if (eVar != null) {
                eVar.addListener(runnable, executor);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f3254a = null;
            this.f3255b = null;
            this.f3256c.set(null);
        }

        public boolean c(T t10) {
            boolean z10 = true;
            this.f3257d = true;
            d<T> dVar = this.f3255b;
            if (dVar == null || !dVar.b(t10)) {
                z10 = false;
            }
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean d() {
            boolean z10 = true;
            this.f3257d = true;
            d<T> dVar = this.f3255b;
            if (dVar == null || !dVar.a(true)) {
                z10 = false;
            }
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean f(@NonNull Throwable th2) {
            boolean z10 = true;
            this.f3257d = true;
            d<T> dVar = this.f3255b;
            if (dVar == null || !dVar.c(th2)) {
                z10 = false;
            }
            if (z10) {
                e();
            }
            return z10;
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            e<Void> eVar;
            d<T> dVar = this.f3255b;
            if (dVar != null && !dVar.isDone()) {
                dVar.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f3254a));
            }
            if (!this.f3257d && (eVar = this.f3256c) != null) {
                eVar.set(null);
            }
        }
    }

    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: androidx.concurrent.futures.c$c  reason: collision with other inner class name */
    public interface C0032c<T> {
        @Nullable
        Object a(@NonNull a<T> aVar) throws Exception;
    }

    private static final class d<T> implements ListenableFuture<T> {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<a<T>> f3258a;

        /* renamed from: b  reason: collision with root package name */
        private final a<T> f3259b = new a();

        class a extends a<T> {
            a() {
            }

            /* access modifiers changed from: protected */
            public String pendingToString() {
                a aVar = d.this.f3258a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f3254a + "]";
            }
        }

        d(a<T> aVar) {
            this.f3258a = new WeakReference<>(aVar);
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10) {
            return this.f3259b.cancel(z10);
        }

        public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
            this.f3259b.addListener(runnable, executor);
        }

        /* access modifiers changed from: package-private */
        public boolean b(T t10) {
            return this.f3259b.set(t10);
        }

        /* access modifiers changed from: package-private */
        public boolean c(Throwable th2) {
            return this.f3259b.setException(th2);
        }

        public boolean cancel(boolean z10) {
            a aVar = this.f3258a.get();
            boolean cancel = this.f3259b.cancel(z10);
            if (cancel && aVar != null) {
                aVar.b();
            }
            return cancel;
        }

        public T get() throws InterruptedException, ExecutionException {
            return this.f3259b.get();
        }

        public boolean isCancelled() {
            return this.f3259b.isCancelled();
        }

        public boolean isDone() {
            return this.f3259b.isDone();
        }

        public String toString() {
            return this.f3259b.toString();
        }

        public T get(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
            return this.f3259b.get(j10, timeUnit);
        }
    }

    @NonNull
    public static <T> ListenableFuture<T> a(@NonNull C0032c<T> cVar) {
        a aVar = new a();
        d<T> dVar = new d<>(aVar);
        aVar.f3255b = dVar;
        aVar.f3254a = cVar.getClass();
        try {
            Object a10 = cVar.a(aVar);
            if (a10 != null) {
                aVar.f3254a = a10;
            }
        } catch (Exception e10) {
            dVar.c(e10);
        }
        return dVar;
    }
}
