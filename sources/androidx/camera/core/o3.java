package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.z0;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.auto.value.AutoValue;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi
public final class o3 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2642a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f2643b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Range<Integer> f2644c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f2645d;

    /* renamed from: e  reason: collision with root package name */
    private final j0 f2646e;

    /* renamed from: f  reason: collision with root package name */
    final ListenableFuture<Surface> f2647f;

    /* renamed from: g  reason: collision with root package name */
    private final c.a<Surface> f2648g;

    /* renamed from: h  reason: collision with root package name */
    private final ListenableFuture<Void> f2649h;

    /* renamed from: i  reason: collision with root package name */
    private final c.a<Void> f2650i;

    /* renamed from: j  reason: collision with root package name */
    private final z0 f2651j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private g f2652k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private h f2653l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Executor f2654m;

    class a implements u0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f2655a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ListenableFuture f2656b;

        a(c.a aVar, ListenableFuture listenableFuture) {
            this.f2655a = aVar;
            this.f2656b = listenableFuture;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            i.i(this.f2655a.c(null));
        }

        public void onFailure(@NonNull Throwable th2) {
            if (th2 instanceof e) {
                i.i(this.f2656b.cancel(false));
            } else {
                i.i(this.f2655a.c(null));
            }
        }
    }

    class b extends z0 {
        b(Size size, int i10) {
            super(size, i10);
        }

        /* access modifiers changed from: protected */
        @NonNull
        public ListenableFuture<Surface> n() {
            return o3.this.f2647f;
        }
    }

    class c implements u0.c<Surface> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ListenableFuture f2659a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f2660b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f2661c;

        c(ListenableFuture listenableFuture, c.a aVar, String str) {
            this.f2659a = listenableFuture;
            this.f2660b = aVar;
            this.f2661c = str;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Surface surface) {
            u0.f.k(this.f2659a, this.f2660b);
        }

        public void onFailure(@NonNull Throwable th2) {
            if (th2 instanceof CancellationException) {
                c.a aVar = this.f2660b;
                i.i(aVar.f(new e(this.f2661c + " cancelled.", th2)));
                return;
            }
            this.f2660b.c(null);
        }
    }

    class d implements u0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.a f2663a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Surface f2664b;

        d(androidx.core.util.a aVar, Surface surface) {
            this.f2663a = aVar;
            this.f2664b = surface;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            this.f2663a.accept(f.c(0, this.f2664b));
        }

        public void onFailure(@NonNull Throwable th2) {
            i.j(th2 instanceof e, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f2663a.accept(f.c(1, this.f2664b));
        }
    }

    private static final class e extends RuntimeException {
        e(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    @AutoValue
    public static abstract class f {
        f() {
        }

        @NonNull
        static f c(int i10, @NonNull Surface surface) {
            return new j(i10, surface);
        }

        public abstract int a();

        @NonNull
        public abstract Surface b();
    }

    @AutoValue
    public static abstract class g {
        g() {
        }

        @NonNull
        public static g d(@NonNull Rect rect, int i10, int i11) {
            return new k(rect, i10, i11);
        }

        @NonNull
        public abstract Rect a();

        public abstract int b();

        public abstract int c();
    }

    public interface h {
        void a(@NonNull g gVar);
    }

    public o3(@NonNull Size size, @NonNull j0 j0Var, boolean z10) {
        this(size, j0Var, z10, (Range<Integer>) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() {
        this.f2647f.cancel(true);
    }

    @SuppressLint({"PairedRegistration"})
    public void i(@NonNull Executor executor, @NonNull Runnable runnable) {
        this.f2650i.a(runnable, executor);
    }

    @NonNull
    public j0 j() {
        return this.f2646e;
    }

    @NonNull
    public z0 k() {
        return this.f2651j;
    }

    @Nullable
    public Range<Integer> l() {
        return this.f2644c;
    }

    @NonNull
    public Size m() {
        return this.f2643b;
    }

    public boolean n() {
        return this.f2645d;
    }

    public void w(@NonNull Surface surface, @NonNull Executor executor, @NonNull androidx.core.util.a<f> aVar) {
        if (this.f2648g.c(surface) || this.f2647f.isCancelled()) {
            u0.f.b(this.f2649h, new d(aVar, surface), executor);
            return;
        }
        i.i(this.f2647f.isDone());
        try {
            this.f2647f.get();
            executor.execute(new m3(aVar, surface));
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new n3(aVar, surface));
        }
    }

    public void x(@NonNull Executor executor, @NonNull h hVar) {
        g gVar;
        synchronized (this.f2642a) {
            this.f2653l = hVar;
            this.f2654m = executor;
            gVar = this.f2652k;
        }
        if (gVar != null) {
            executor.execute(new l3(hVar, gVar));
        }
    }

    public void y(@NonNull g gVar) {
        h hVar;
        Executor executor;
        synchronized (this.f2642a) {
            this.f2652k = gVar;
            hVar = this.f2653l;
            executor = this.f2654m;
        }
        if (hVar != null && executor != null) {
            executor.execute(new k3(hVar, gVar));
        }
    }

    public boolean z() {
        return this.f2648g.f(new z0.b("Surface request will not complete."));
    }

    public o3(@NonNull Size size, @NonNull j0 j0Var, boolean z10, @Nullable Range<Integer> range) {
        this.f2642a = new Object();
        this.f2643b = size;
        this.f2646e = j0Var;
        this.f2645d = z10;
        this.f2644c = range;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference((Object) null);
        ListenableFuture a10 = androidx.concurrent.futures.c.a(new g3(atomicReference, str));
        c.a<Void> aVar = (c.a) i.g((c.a) atomicReference.get());
        this.f2650i = aVar;
        AtomicReference atomicReference2 = new AtomicReference((Object) null);
        ListenableFuture<Void> a11 = androidx.concurrent.futures.c.a(new h3(atomicReference2, str));
        this.f2649h = a11;
        u0.f.b(a11, new a(aVar, a10), t0.a.a());
        AtomicReference atomicReference3 = new AtomicReference((Object) null);
        ListenableFuture<Surface> a12 = androidx.concurrent.futures.c.a(new i3(atomicReference3, str));
        this.f2647f = a12;
        this.f2648g = (c.a) i.g((c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f2651j = bVar;
        ListenableFuture<Void> i10 = bVar.i();
        u0.f.b(a12, new c(i10, (c.a) i.g((c.a) atomicReference2.get()), str), t0.a.a());
        i10.addListener(new j3(this), t0.a.a());
    }
}
