package s0;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.m0;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import androidx.core.util.d;
import androidx.core.util.i;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import u0.c;
import u0.f;

@RequiresApi
public class l0 implements m0.a {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final Deque<p0> f14646a = new ArrayDeque();

    /* renamed from: b  reason: collision with root package name */
    final p f14647b;

    /* renamed from: c  reason: collision with root package name */
    final o f14648c;
    @VisibleForTesting
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    d0 f14649d;

    /* renamed from: e  reason: collision with root package name */
    boolean f14650e = false;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f14651a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j f14652b;

        a(Runnable runnable, j jVar) {
            this.f14651a = runnable;
            this.f14652b = jVar;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            this.f14651a.run();
            l0.this.f14648c.c();
        }

        public void onFailure(@NonNull Throwable th2) {
            if (th2 instanceof r1) {
                this.f14652b.b((r1) th2);
            } else {
                this.f14652b.b(new r1(2, "Failed to submit capture request", th2));
            }
            l0.this.f14648c.c();
        }
    }

    public l0(@NonNull o oVar, @NonNull p pVar) {
        q.a();
        this.f14648c = oVar;
        this.f14647b = pVar;
        pVar.j(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(b0 b0Var) {
        this.f14647b.i(b0Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f14649d = null;
        f();
    }

    private void l(@NonNull j jVar, @NonNull Runnable runnable) {
        q.a();
        this.f14648c.b();
        f.b(this.f14648c.a(jVar.a()), new a(runnable, jVar), t0.a.d());
    }

    private void m(@NonNull d0 d0Var) {
        i.i(!e());
        this.f14649d = d0Var;
        d0Var.i().addListener(new j0(this), t0.a.a());
    }

    public void a(@NonNull v1 v1Var) {
        t0.a.d().execute(new k0(this));
    }

    public void d() {
        q.a();
        r1 r1Var = new r1(3, "Camera is closed.", (Throwable) null);
        for (p0 r10 : this.f14646a) {
            r10.r(r1Var);
        }
        this.f14646a.clear();
        d0 d0Var = this.f14649d;
        if (d0Var != null) {
            d0Var.g(r1Var);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean e() {
        return this.f14649d != null;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        q.a();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (e()) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
        } else if (this.f14650e) {
            Log.d("TakePictureManager", "The class is paused.");
        } else if (this.f14647b.h() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
        } else {
            p0 poll = this.f14646a.poll();
            if (poll == null) {
                Log.d("TakePictureManager", "No new request.");
                return;
            }
            d0 d0Var = new d0(poll);
            m(d0Var);
            d<j, b0> e10 = this.f14647b.e(poll, d0Var);
            j jVar = (j) e10.f4668a;
            Objects.requireNonNull(jVar);
            b0 b0Var = (b0) e10.f4669b;
            Objects.requireNonNull(b0Var);
            l(jVar, new i0(this, b0Var));
        }
    }

    public void i(@NonNull p0 p0Var) {
        q.a();
        this.f14646a.offer(p0Var);
        f();
    }

    public void j() {
        q.a();
        this.f14650e = true;
    }

    public void k() {
        q.a();
        this.f14650e = false;
        f();
    }
}
