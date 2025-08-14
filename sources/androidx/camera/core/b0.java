package androidx.camera.core;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.c0;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.k0;
import androidx.camera.core.impl.n0;
import androidx.camera.core.impl.o0;
import androidx.camera.core.impl.utils.h;
import androidx.concurrent.futures.c;
import androidx.core.os.j;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import u0.f;

@RequiresApi
public final class b0 {

    /* renamed from: o  reason: collision with root package name */
    private static final Object f2137o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private static final SparseArray<Integer> f2138p = new SparseArray<>();

    /* renamed from: a  reason: collision with root package name */
    final k0 f2139a = new k0();

    /* renamed from: b  reason: collision with root package name */
    private final Object f2140b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final c0 f2141c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f2142d;

    /* renamed from: e  reason: collision with root package name */
    private final Handler f2143e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final HandlerThread f2144f;

    /* renamed from: g  reason: collision with root package name */
    private g0 f2145g;

    /* renamed from: h  reason: collision with root package name */
    private f0 f2146h;

    /* renamed from: i  reason: collision with root package name */
    private d3 f2147i;

    /* renamed from: j  reason: collision with root package name */
    private Context f2148j;

    /* renamed from: k  reason: collision with root package name */
    private final ListenableFuture<Void> f2149k;

    /* renamed from: l  reason: collision with root package name */
    private a f2150l = a.UNINITIALIZED;

    /* renamed from: m  reason: collision with root package name */
    private ListenableFuture<Void> f2151m = f.h(null);

    /* renamed from: n  reason: collision with root package name */
    private final Integer f2152n;

    private enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public b0(@NonNull Context context, @Nullable c0.b bVar) {
        if (bVar != null) {
            this.f2141c = bVar.getCameraXConfig();
        } else {
            c0.b f10 = f(context);
            if (f10 != null) {
                this.f2141c = f10.getCameraXConfig();
            } else {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
        }
        Executor I = this.f2141c.I((Executor) null);
        Handler L = this.f2141c.L((Handler) null);
        this.f2142d = I == null ? new q() : I;
        if (L == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f2144f = handlerThread;
            handlerThread.start();
            this.f2143e = j.a(handlerThread.getLooper());
        } else {
            this.f2144f = null;
            this.f2143e = L;
        }
        Integer num = (Integer) this.f2141c.d(c0.G, (Object) null);
        this.f2152n = num;
        i(num);
        this.f2149k = k(context);
    }

    @Nullable
    private static c0.b f(@NonNull Context context) {
        String str;
        Application b10 = h.b(context);
        if (b10 instanceof c0.b) {
            return (c0.b) b10;
        }
        try {
            Context a10 = h.a(context);
            Bundle bundle = a10.getPackageManager().getServiceInfo(new ComponentName(a10, MetadataHolderService.class), 640).metaData;
            if (bundle != null) {
                str = bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER");
            } else {
                str = null;
            }
            if (str != null) {
                return (c0.b) Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            e2.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            e2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e10);
            return null;
        }
    }

    private static void i(@Nullable Integer num) {
        synchronized (f2137o) {
            if (num != null) {
                i.c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f2138p;
                int i10 = 1;
                if (sparseArray.get(num.intValue()) != null) {
                    i10 = 1 + sparseArray.get(num.intValue()).intValue();
                }
                sparseArray.put(num.intValue(), Integer.valueOf(i10));
                p();
            }
        }
    }

    private void j(@NonNull Executor executor, long j10, @NonNull Context context, @NonNull c.a<Void> aVar) {
        executor.execute(new z(this, context, executor, aVar, j10));
    }

    private ListenableFuture<Void> k(@NonNull Context context) {
        boolean z10;
        ListenableFuture<Void> a10;
        synchronized (this.f2140b) {
            if (this.f2150l == a.UNINITIALIZED) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "CameraX.initInternal() should only be called once per instance");
            this.f2150l = a.INITIALIZING;
            a10 = c.a(new y(this, context));
        }
        return a10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Executor executor, long j10, c.a aVar) {
        j(executor, j10, this.f2148j, aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(Context context, Executor executor, c.a aVar, long j10) {
        try {
            Application b10 = h.b(context);
            this.f2148j = b10;
            if (b10 == null) {
                this.f2148j = h.a(context);
            }
            g0.a J = this.f2141c.J((g0.a) null);
            if (J != null) {
                n0 a10 = n0.a(this.f2142d, this.f2143e);
                v H = this.f2141c.H((v) null);
                this.f2145g = J.a(this.f2148j, a10, H);
                f0.a K = this.f2141c.K((f0.a) null);
                if (K != null) {
                    this.f2146h = K.a(this.f2148j, this.f2145g.c(), this.f2145g.b());
                    d3.c M = this.f2141c.M((d3.c) null);
                    if (M != null) {
                        this.f2147i = M.a(this.f2148j);
                        if (executor instanceof q) {
                            ((q) executor).c(this.f2145g);
                        }
                        this.f2139a.b(this.f2145g);
                        o0.a(this.f2148j, this.f2139a, H);
                        o();
                        aVar.c(null);
                        return;
                    }
                    throw new d2(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                throw new d2(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
            }
            throw new d2(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
        } catch (d2 | o0.a | RuntimeException e10) {
            if (SystemClock.elapsedRealtime() - j10 < 2500) {
                e2.m("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e10);
                j.b(this.f2143e, new a0(this, executor, j10, aVar), "retry_token", 500);
                return;
            }
            synchronized (this.f2140b) {
                this.f2150l = a.INITIALIZING_ERROR;
                if (e10 instanceof o0.a) {
                    e2.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    aVar.c(null);
                } else if (e10 instanceof d2) {
                    aVar.f(e10);
                } else {
                    aVar.f(new d2(e10));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object n(Context context, c.a aVar) throws Exception {
        j(this.f2142d, SystemClock.elapsedRealtime(), context, aVar);
        return "CameraX initInternal";
    }

    private void o() {
        synchronized (this.f2140b) {
            this.f2150l = a.INITIALIZED;
        }
    }

    private static void p() {
        SparseArray<Integer> sparseArray = f2138p;
        if (sparseArray.size() == 0) {
            e2.i();
        } else if (sparseArray.get(3) != null) {
            e2.j(3);
        } else if (sparseArray.get(4) != null) {
            e2.j(4);
        } else if (sparseArray.get(5) != null) {
            e2.j(5);
        } else if (sparseArray.get(6) != null) {
            e2.j(6);
        }
    }

    @NonNull
    public f0 d() {
        f0 f0Var = this.f2146h;
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @NonNull
    public k0 e() {
        return this.f2139a;
    }

    @NonNull
    public d3 g() {
        d3 d3Var = this.f2147i;
        if (d3Var != null) {
            return d3Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @NonNull
    public ListenableFuture<Void> h() {
        return this.f2149k;
    }
}
