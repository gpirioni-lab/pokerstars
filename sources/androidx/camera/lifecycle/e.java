package androidx.camera.lifecycle;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.b0;
import androidx.camera.core.c0;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.utils.h;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.z;
import androidx.camera.core.l;
import androidx.camera.core.o;
import androidx.camera.core.p3;
import androidx.camera.core.q3;
import androidx.camera.core.s;
import androidx.camera.core.u;
import androidx.camera.core.v;
import androidx.camera.core.x3;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import androidx.lifecycle.v;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import u0.c;
import u0.d;
import u0.f;

@RequiresApi
public final class e implements u {

    /* renamed from: h  reason: collision with root package name */
    private static final e f2880h = new e();

    /* renamed from: a  reason: collision with root package name */
    private final Object f2881a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private c0.b f2882b = null;

    /* renamed from: c  reason: collision with root package name */
    private ListenableFuture<b0> f2883c;

    /* renamed from: d  reason: collision with root package name */
    private ListenableFuture<Void> f2884d = f.h(null);

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleCameraRepository f2885e = new LifecycleCameraRepository();

    /* renamed from: f  reason: collision with root package name */
    private b0 f2886f;

    /* renamed from: g  reason: collision with root package name */
    private Context f2887g;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f2888a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0 f2889b;

        a(c.a aVar, b0 b0Var) {
            this.f2888a = aVar;
            this.f2889b = b0Var;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            this.f2888a.c(this.f2889b);
        }

        public void onFailure(@NonNull Throwable th2) {
            this.f2888a.f(th2);
        }
    }

    private e() {
    }

    @NonNull
    public static ListenableFuture<e> f(@NonNull Context context) {
        i.g(context);
        return f.o(f2880h.g(context), new b(context), t0.a.a());
    }

    private ListenableFuture<b0> g(@NonNull Context context) {
        synchronized (this.f2881a) {
            ListenableFuture<b0> listenableFuture = this.f2883c;
            if (listenableFuture != null) {
                return listenableFuture;
            }
            ListenableFuture<b0> a10 = androidx.concurrent.futures.c.a(new c(this, new b0(context, this.f2882b)));
            this.f2883c = a10;
            return a10;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e h(Context context, b0 b0Var) {
        e eVar = f2880h;
        eVar.k(b0Var);
        eVar.l(h.a(context));
        return eVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object j(b0 b0Var, c.a aVar) throws Exception {
        synchronized (this.f2881a) {
            f.b(d.a(this.f2884d).e(new d(b0Var), t0.a.a()), new a(aVar, b0Var), t0.a.a());
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    private void k(b0 b0Var) {
        this.f2886f = b0Var;
    }

    private void l(Context context) {
        this.f2887g = context;
    }

    @NonNull
    public l d(@NonNull v vVar, @NonNull androidx.camera.core.v vVar2, @NonNull q3 q3Var) {
        return e(vVar, vVar2, q3Var.c(), q3Var.a(), (p3[]) q3Var.b().toArray(new p3[0]));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public l e(@NonNull v vVar, @NonNull androidx.camera.core.v vVar2, @Nullable x3 x3Var, @NonNull List<o> list, @NonNull p3... p3VarArr) {
        z zVar;
        z a10;
        v vVar3 = vVar;
        p3[] p3VarArr2 = p3VarArr;
        q.a();
        v.a c10 = v.a.c(vVar2);
        int length = p3VarArr2.length;
        int i10 = 0;
        while (true) {
            zVar = null;
            if (i10 >= length) {
                break;
            }
            androidx.camera.core.v D = p3VarArr2[i10].g().D((androidx.camera.core.v) null);
            if (D != null) {
                Iterator<s> it = D.c().iterator();
                while (it.hasNext()) {
                    c10.a(it.next());
                }
            }
            i10++;
        }
        LinkedHashSet<j0> a11 = c10.b().a(this.f2886f.e().a());
        if (!a11.isEmpty()) {
            LifecycleCamera c11 = this.f2885e.c(vVar, v0.f.w(a11));
            Collection<LifecycleCamera> e10 = this.f2885e.e();
            for (p3 p3Var : p3VarArr2) {
                for (LifecycleCamera next : e10) {
                    if (next.p(p3Var) && next != c11) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", new Object[]{p3Var}));
                    }
                }
            }
            if (c11 == null) {
                c11 = this.f2885e.b(vVar, new v0.f(a11, this.f2886f.d(), this.f2886f.g()));
            }
            Iterator<s> it2 = vVar2.c().iterator();
            while (it2.hasNext()) {
                s next2 = it2.next();
                if (!(next2.a() == s.f2737a || (a10 = f1.a(next2.a()).a(c11.a(), this.f2887g)) == null)) {
                    if (zVar == null) {
                        zVar = a10;
                    } else {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                }
            }
            c11.l(zVar);
            if (p3VarArr2.length == 0) {
                return c11;
            }
            this.f2885e.a(c11, x3Var, list, Arrays.asList(p3VarArr));
            return c11;
        }
        throw new IllegalArgumentException("Provided camera selector unable to resolve a camera for the given use case");
    }

    public void m() {
        q.a();
        this.f2885e.k();
    }
}
