package androidx.camera.view;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.w;
import androidx.camera.core.t;
import androidx.camera.view.PreviewView;
import androidx.concurrent.futures.c;
import androidx.lifecycle.d0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import u0.c;
import u0.d;
import u0.f;

@RequiresApi
final class e implements d2.a<j0.a> {

    /* renamed from: a  reason: collision with root package name */
    private final h0 f3096a;

    /* renamed from: b  reason: collision with root package name */
    private final d0<PreviewView.h> f3097b;

    /* renamed from: c  reason: collision with root package name */
    private PreviewView.h f3098c;

    /* renamed from: d  reason: collision with root package name */
    private final l f3099d;

    /* renamed from: e  reason: collision with root package name */
    ListenableFuture<Void> f3100e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3101f = false;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f3102a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ t f3103b;

        a(List list, t tVar) {
            this.f3102a = list;
            this.f3103b = tVar;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            e.this.f3100e = null;
        }

        public void onFailure(@NonNull Throwable th2) {
            e.this.f3100e = null;
            if (!this.f3102a.isEmpty()) {
                for (n f10 : this.f3102a) {
                    ((h0) this.f3103b).f(f10);
                }
                this.f3102a.clear();
            }
        }
    }

    class b extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f3105a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ t f3106b;

        b(c.a aVar, t tVar) {
            this.f3105a = aVar;
            this.f3106b = tVar;
        }

        public void b(@NonNull w wVar) {
            this.f3105a.c(null);
            ((h0) this.f3106b).f(this);
        }
    }

    e(h0 h0Var, d0<PreviewView.h> d0Var, l lVar) {
        this.f3096a = h0Var;
        this.f3097b = d0Var;
        this.f3099d = lVar;
        synchronized (this) {
            this.f3098c = d0Var.getValue();
        }
    }

    private void e() {
        ListenableFuture<Void> listenableFuture = this.f3100e;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            this.f3100e = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ListenableFuture g(Void voidR) throws Exception {
        return this.f3099d.j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void h(Void voidR) {
        l(PreviewView.h.STREAMING);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object i(t tVar, List list, c.a aVar) throws Exception {
        b bVar = new b(aVar, tVar);
        list.add(bVar);
        ((h0) tVar).b(t0.a.a(), bVar);
        return "waitForCaptureResult";
    }

    private void k(t tVar) {
        l(PreviewView.h.IDLE);
        ArrayList arrayList = new ArrayList();
        d<T> d10 = d.a(m(tVar, arrayList)).e(new b(this), t0.a.a()).d(new c(this), t0.a.a());
        this.f3100e = d10;
        f.b(d10, new a(arrayList, tVar), t0.a.a());
    }

    private ListenableFuture<Void> m(t tVar, List<n> list) {
        return androidx.concurrent.futures.c.a(new d(this, tVar, list));
    }

    /* access modifiers changed from: package-private */
    public void f() {
        e();
    }

    /* renamed from: j */
    public void a(@Nullable j0.a aVar) {
        if (aVar == j0.a.CLOSING || aVar == j0.a.CLOSED || aVar == j0.a.RELEASING || aVar == j0.a.RELEASED) {
            l(PreviewView.h.IDLE);
            if (this.f3101f) {
                this.f3101f = false;
                e();
            }
        } else if ((aVar == j0.a.OPENING || aVar == j0.a.OPEN || aVar == j0.a.PENDING_OPEN) && !this.f3101f) {
            k(this.f3096a);
            this.f3101f = true;
        }
    }

    /* access modifiers changed from: package-private */
    public void l(PreviewView.h hVar) {
        synchronized (this) {
            if (!this.f3098c.equals(hVar)) {
                this.f3098c = hVar;
                e2.a("StreamStateObserver", "Update Preview stream state to " + hVar);
                this.f3097b.postValue(hVar);
            }
        }
    }

    public void onError(@NonNull Throwable th2) {
        f();
        l(PreviewView.h.IDLE);
    }
}
