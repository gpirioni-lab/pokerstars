package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.concurrent.atomic.AtomicInteger;
import u0.f;

@RequiresApi
public abstract class z0 {

    /* renamed from: i  reason: collision with root package name */
    public static final Size f2490i = new Size(0, 0);

    /* renamed from: j  reason: collision with root package name */
    private static final boolean f2491j = e2.f("DeferrableSurface");

    /* renamed from: k  reason: collision with root package name */
    private static final AtomicInteger f2492k = new AtomicInteger(0);

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicInteger f2493l = new AtomicInteger(0);

    /* renamed from: a  reason: collision with root package name */
    private final Object f2494a;

    /* renamed from: b  reason: collision with root package name */
    private int f2495b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2496c;

    /* renamed from: d  reason: collision with root package name */
    private c.a<Void> f2497d;

    /* renamed from: e  reason: collision with root package name */
    private final ListenableFuture<Void> f2498e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final Size f2499f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2500g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    Class<?> f2501h;

    public static final class a extends Exception {

        /* renamed from: a  reason: collision with root package name */
        z0 f2502a;

        public a(@NonNull String str, @NonNull z0 z0Var) {
            super(str);
            this.f2502a = z0Var;
        }

        @NonNull
        public z0 a() {
            return this.f2502a;
        }
    }

    public static final class b extends Exception {
        public b(@NonNull String str) {
            super(str);
        }
    }

    public z0() {
        this(f2490i, 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object k(c.a aVar) throws Exception {
        synchronized (this.f2494a) {
            this.f2497d = aVar;
        }
        return "DeferrableSurface-termination(" + this + ")";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(String str) {
        try {
            this.f2498e.get();
            m("Surface terminated", f2493l.decrementAndGet(), f2492k.get());
        } catch (Exception e10) {
            e2.c("DeferrableSurface", "Unexpected surface termination for " + this + "\nStack Trace:\n" + str);
            synchronized (this.f2494a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", new Object[]{this, Boolean.valueOf(this.f2496c), Integer.valueOf(this.f2495b)}), e10);
            }
        }
    }

    private void m(@NonNull String str, int i10, int i11) {
        if (!f2491j && e2.f("DeferrableSurface")) {
            e2.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        e2.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + StyleConstants.SpecialSymbols.PLACEHOLDER_END);
    }

    public void c() {
        c.a<Void> aVar;
        synchronized (this.f2494a) {
            if (!this.f2496c) {
                this.f2496c = true;
                if (this.f2495b == 0) {
                    aVar = this.f2497d;
                    this.f2497d = null;
                } else {
                    aVar = null;
                }
                if (e2.f("DeferrableSurface")) {
                    e2.a("DeferrableSurface", "surface closed,  useCount=" + this.f2495b + " closed=true " + this);
                }
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void d() {
        c.a<Void> aVar;
        synchronized (this.f2494a) {
            int i10 = this.f2495b;
            if (i10 != 0) {
                int i11 = i10 - 1;
                this.f2495b = i11;
                if (i11 != 0 || !this.f2496c) {
                    aVar = null;
                } else {
                    aVar = this.f2497d;
                    this.f2497d = null;
                }
                if (e2.f("DeferrableSurface")) {
                    e2.a("DeferrableSurface", "use count-1,  useCount=" + this.f2495b + " closed=" + this.f2496c + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this);
                    if (this.f2495b == 0) {
                        m("Surface no longer in use", f2493l.get(), f2492k.decrementAndGet());
                    }
                }
            } else {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    @Nullable
    public Class<?> e() {
        return this.f2501h;
    }

    @NonNull
    public Size f() {
        return this.f2499f;
    }

    public int g() {
        return this.f2500g;
    }

    @NonNull
    public final ListenableFuture<Surface> h() {
        synchronized (this.f2494a) {
            if (this.f2496c) {
                ListenableFuture<Surface> f10 = f.f(new a("DeferrableSurface already closed.", this));
                return f10;
            }
            ListenableFuture<Surface> n10 = n();
            return n10;
        }
    }

    @NonNull
    public ListenableFuture<Void> i() {
        return f.j(this.f2498e);
    }

    public void j() throws a {
        synchronized (this.f2494a) {
            int i10 = this.f2495b;
            if (i10 == 0) {
                if (this.f2496c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
            }
            this.f2495b = i10 + 1;
            if (e2.f("DeferrableSurface")) {
                if (this.f2495b == 1) {
                    m("New surface in use", f2493l.get(), f2492k.incrementAndGet());
                }
                e2.a("DeferrableSurface", "use count+1, useCount=" + this.f2495b + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this);
            }
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract ListenableFuture<Surface> n();

    public void o(@NonNull Class<?> cls) {
        this.f2501h = cls;
    }

    public z0(@NonNull Size size, int i10) {
        this.f2494a = new Object();
        this.f2495b = 0;
        this.f2496c = false;
        this.f2499f = size;
        this.f2500g = i10;
        ListenableFuture<Void> a10 = c.a(new x0(this));
        this.f2498e = a10;
        if (e2.f("DeferrableSurface")) {
            m("Surface created", f2493l.incrementAndGet(), f2492k.get());
            a10.addListener(new y0(this, Log.getStackTraceString(new Exception())), t0.a.a());
        }
    }
}
