package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.d2;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi
public final class x1<T> implements d2<T> {

    /* renamed from: a  reason: collision with root package name */
    final d0<b<T>> f2475a = new d0<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<d2.a<? super T>, a<T>> f2476b = new HashMap();

    private static final class a<T> implements e0<b<T>> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicBoolean f2477a = new AtomicBoolean(true);

        /* renamed from: b  reason: collision with root package name */
        final d2.a<? super T> f2478b;

        /* renamed from: c  reason: collision with root package name */
        final Executor f2479c;

        a(@NonNull Executor executor, @NonNull d2.a<? super T> aVar) {
            this.f2479c = executor;
            this.f2478b = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(b bVar) {
            if (this.f2477a.get()) {
                if (bVar.a()) {
                    this.f2478b.a(bVar.d());
                    return;
                }
                i.g(bVar.c());
                this.f2478b.onError(bVar.c());
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f2477a.set(false);
        }

        /* renamed from: d */
        public void onChanged(@NonNull b<T> bVar) {
            this.f2479c.execute(new w1(this, bVar));
        }
    }

    public static final class b<T> {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final T f2480a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f2481b;

        private b(@Nullable T t10, @Nullable Throwable th2) {
            this.f2480a = t10;
            this.f2481b = th2;
        }

        static <T> b<T> b(@Nullable T t10) {
            return new b<>(t10, (Throwable) null);
        }

        public boolean a() {
            return this.f2481b == null;
        }

        @Nullable
        public Throwable c() {
            return this.f2481b;
        }

        @Nullable
        public T d() {
            if (a()) {
                return this.f2480a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        @NonNull
        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (a()) {
                str = "Value: " + this.f2480a;
            } else {
                str = "Error: " + this.f2481b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(a aVar, a aVar2) {
        if (aVar != null) {
            this.f2475a.removeObserver(aVar);
        }
        this.f2475a.observeForever(aVar2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(c.a aVar) {
        b value = this.f2475a.getValue();
        if (value == null) {
            aVar.f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (value.a()) {
            aVar.c(value.d());
        } else {
            i.g(value.c());
            aVar.f(value.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object k(c.a aVar) throws Exception {
        t0.a.d().execute(new v1(this, aVar));
        return this + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(a aVar) {
        this.f2475a.removeObserver(aVar);
    }

    @NonNull
    public ListenableFuture<T> b() {
        return c.a(new s1(this));
    }

    public void c(@NonNull Executor executor, @NonNull d2.a<? super T> aVar) {
        synchronized (this.f2476b) {
            a aVar2 = this.f2476b.get(aVar);
            if (aVar2 != null) {
                aVar2.b();
            }
            a aVar3 = new a(executor, aVar);
            this.f2476b.put(aVar, aVar3);
            t0.a.d().execute(new u1(this, aVar2, aVar3));
        }
    }

    public void d(@NonNull d2.a<? super T> aVar) {
        synchronized (this.f2476b) {
            a remove = this.f2476b.remove(aVar);
            if (remove != null) {
                remove.b();
                t0.a.d().execute(new t1(this, remove));
            }
        }
    }

    public void m(@Nullable T t10) {
        this.f2475a.postValue(b.b(t10));
    }
}
