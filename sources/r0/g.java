package r0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.t;
import androidx.camera.core.impl.u0;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import m0.a;
import u0.f;

@RequiresApi
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private boolean f14178a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f14179b = false;

    /* renamed from: c  reason: collision with root package name */
    private final t f14180c;

    /* renamed from: d  reason: collision with root package name */
    final Executor f14181d;

    /* renamed from: e  reason: collision with root package name */
    final Object f14182e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private a.C0162a f14183f = new a.C0162a();

    /* renamed from: g  reason: collision with root package name */
    c.a<Void> f14184g;

    /* renamed from: h  reason: collision with root package name */
    private final t.c f14185h = new d(this);

    public g(@NonNull t tVar, @NonNull Executor executor) {
        this.f14180c = tVar;
        this.f14181d = executor;
    }

    private void h(@NonNull j jVar) {
        synchronized (this.f14182e) {
            for (u0.a aVar : jVar.c()) {
                this.f14183f.a().o(aVar, jVar.a(aVar));
            }
        }
    }

    private void j() {
        synchronized (this.f14182e) {
            this.f14183f = new a.C0162a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object n(c.a aVar) throws Exception {
        this.f14181d.execute(new e(this, aVar));
        return "addCaptureRequestOptions";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object p(c.a aVar) throws Exception {
        this.f14181d.execute(new f(this, aVar));
        return "clearCaptureRequestOptions";
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ boolean q(android.hardware.camera2.TotalCaptureResult r3) {
        /*
            r2 = this;
            androidx.concurrent.futures.c$a<java.lang.Void> r0 = r2.f14184g
            r1 = 0
            if (r0 == 0) goto L_0x0032
            android.hardware.camera2.CaptureRequest r3 = r3.getRequest()
            java.lang.Object r3 = r3.getTag()
            boolean r0 = r3 instanceof androidx.camera.core.impl.v2
            if (r0 == 0) goto L_0x0032
            androidx.camera.core.impl.v2 r3 = (androidx.camera.core.impl.v2) r3
            java.lang.String r0 = "Camera2CameraControl"
            java.lang.Object r3 = r3.c(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x0032
            androidx.concurrent.futures.c$a<java.lang.Void> r0 = r2.f14184g
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0032
            androidx.concurrent.futures.c$a<java.lang.Void> r3 = r2.f14184g
            r2.f14184g = r1
            goto L_0x0033
        L_0x0032:
            r3 = r1
        L_0x0033:
            if (r3 == 0) goto L_0x0038
            r3.c(r1)
        L_0x0038:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.g.q(android.hardware.camera2.TotalCaptureResult):boolean");
    }

    /* access modifiers changed from: private */
    /* renamed from: t */
    public void r(boolean z10) {
        if (this.f14178a != z10) {
            this.f14178a = z10;
            if (!z10) {
                c.a<Void> aVar = this.f14184g;
                if (aVar != null) {
                    aVar.f(new n.a("The camera control has became inactive."));
                    this.f14184g = null;
                }
            } else if (this.f14179b) {
                v();
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: u */
    public void o(c.a<Void> aVar) {
        this.f14179b = true;
        c.a<Void> aVar2 = this.f14184g;
        if (aVar2 == null) {
            aVar2 = null;
        }
        this.f14184g = aVar;
        if (this.f14178a) {
            v();
        }
        if (aVar2 != null) {
            aVar2.f(new n.a("Camera2CameraControl was updated with new options."));
        }
    }

    private void v() {
        this.f14180c.g0();
        this.f14179b = false;
    }

    @NonNull
    public ListenableFuture<Void> g(@NonNull j jVar) {
        h(jVar);
        return f.j(c.a(new c(this)));
    }

    @NonNull
    public ListenableFuture<Void> i() {
        j();
        return f.j(c.a(new b(this)));
    }

    @NonNull
    public a k() {
        a c10;
        synchronized (this.f14182e) {
            if (this.f14184g != null) {
                this.f14183f.a().o(a.H, Integer.valueOf(this.f14184g.hashCode()));
            }
            c10 = this.f14183f.c();
        }
        return c10;
    }

    @NonNull
    public t.c l() {
        return this.f14185h;
    }

    public void s(boolean z10) {
        this.f14181d.execute(new a(this, z10));
    }
}
