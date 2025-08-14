package s0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.n1;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;

@RequiresApi
class d0 implements h0 {

    /* renamed from: a  reason: collision with root package name */
    private final p0 f14613a;

    /* renamed from: b  reason: collision with root package name */
    private final ListenableFuture<Void> f14614b;

    /* renamed from: c  reason: collision with root package name */
    private c.a<Void> f14615c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f14616d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f14617e = false;

    d0(@NonNull p0 p0Var) {
        this.f14613a = p0Var;
        this.f14614b = c.a(new c0(this));
    }

    private void h() {
        i.j(this.f14614b.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object j(c.a aVar) throws Exception {
        this.f14615c = aVar;
        return "CaptureCompleteFuture";
    }

    private void k() {
        i.j(!this.f14616d, "The callback can only complete once.");
        this.f14616d = true;
    }

    private void l(@NonNull r1 r1Var) {
        q.a();
        this.f14613a.r(r1Var);
    }

    public void a(@NonNull n1.p pVar) {
        q.a();
        if (!this.f14617e) {
            h();
            k();
            this.f14613a.s(pVar);
        }
    }

    public void b(@NonNull r1 r1Var) {
        q.a();
        if (!this.f14617e) {
            h();
            k();
            l(r1Var);
        }
    }

    public void c(@NonNull v1 v1Var) {
        q.a();
        if (!this.f14617e) {
            h();
            k();
            this.f14613a.t(v1Var);
        }
    }

    public void d(@NonNull r1 r1Var) {
        q.a();
        if (!this.f14617e) {
            k();
            this.f14615c.c(null);
            l(r1Var);
        }
    }

    public void e() {
        q.a();
        if (!this.f14617e) {
            this.f14615c.c(null);
        }
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull r1 r1Var) {
        q.a();
        this.f14617e = true;
        this.f14615c.c(null);
        l(r1Var);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<Void> i() {
        q.a();
        return this.f14614b;
    }

    public boolean isAborted() {
        return this.f14617e;
    }
}
