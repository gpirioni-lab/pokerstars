package s3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.h;
import androidx.work.i;
import androidx.work.impl.utils.futures.c;
import androidx.work.o;
import androidx.work.p;
import com.google.common.util.concurrent.ListenableFuture;

public class z implements Runnable {

    /* renamed from: g  reason: collision with root package name */
    static final String f14779g = p.i("WorkForegroundRunnable");

    /* renamed from: a  reason: collision with root package name */
    final c<Void> f14780a = c.s();

    /* renamed from: b  reason: collision with root package name */
    final Context f14781b;

    /* renamed from: c  reason: collision with root package name */
    final androidx.work.impl.model.a f14782c;

    /* renamed from: d  reason: collision with root package name */
    final o f14783d;

    /* renamed from: e  reason: collision with root package name */
    final i f14784e;

    /* renamed from: f  reason: collision with root package name */
    final t3.c f14785f;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f14786a;

        a(c cVar) {
            this.f14786a = cVar;
        }

        public void run() {
            if (!z.this.f14780a.isCancelled()) {
                try {
                    h hVar = (h) this.f14786a.get();
                    if (hVar != null) {
                        p e10 = p.e();
                        String str = z.f14779g;
                        e10.a(str, "Updating notification for " + z.this.f14782c.f7611c);
                        z zVar = z.this;
                        zVar.f14780a.q(zVar.f14784e.a(zVar.f14781b, zVar.f14783d.getId(), hVar));
                        return;
                    }
                    throw new IllegalStateException("Worker was marked important (" + z.this.f14782c.f7611c + ") but did not provide ForegroundInfo");
                } catch (Throwable th2) {
                    z.this.f14780a.p(th2);
                }
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public z(@NonNull Context context, @NonNull androidx.work.impl.model.a aVar, @NonNull o oVar, @NonNull i iVar, @NonNull t3.c cVar) {
        this.f14781b = context;
        this.f14782c = aVar;
        this.f14783d = oVar;
        this.f14784e = iVar;
        this.f14785f = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(c cVar) {
        if (!this.f14780a.isCancelled()) {
            cVar.q(this.f14783d.getForegroundInfoAsync());
        } else {
            cVar.cancel(true);
        }
    }

    @NonNull
    public ListenableFuture<Void> b() {
        return this.f14780a;
    }

    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f14782c.f7625q || Build.VERSION.SDK_INT >= 31) {
            this.f14780a.o(null);
            return;
        }
        c s10 = c.s();
        this.f14785f.a().execute(new y(this, s10));
        s10.addListener(new a(s10), this.f14785f.a());
    }
}
