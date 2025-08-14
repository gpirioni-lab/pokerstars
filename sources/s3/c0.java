package s3;

import androidx.annotation.NonNull;
import androidx.work.p;
import androidx.work.w;
import java.util.HashMap;
import java.util.Map;
import r3.l;

public class c0 {

    /* renamed from: e  reason: collision with root package name */
    private static final String f14743e = p.i("WorkTimer");

    /* renamed from: a  reason: collision with root package name */
    final w f14744a;

    /* renamed from: b  reason: collision with root package name */
    final Map<l, b> f14745b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final Map<l, a> f14746c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    final Object f14747d = new Object();

    public interface a {
        void a(@NonNull l lVar);
    }

    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final c0 f14748a;

        /* renamed from: b  reason: collision with root package name */
        private final l f14749b;

        b(@NonNull c0 c0Var, @NonNull l lVar) {
            this.f14748a = c0Var;
            this.f14749b = lVar;
        }

        public void run() {
            synchronized (this.f14748a.f14747d) {
                if (this.f14748a.f14745b.remove(this.f14749b) != null) {
                    a remove = this.f14748a.f14746c.remove(this.f14749b);
                    if (remove != null) {
                        remove.a(this.f14749b);
                    }
                } else {
                    p.e().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", new Object[]{this.f14749b}));
                }
            }
        }
    }

    public c0(@NonNull w wVar) {
        this.f14744a = wVar;
    }

    public void a(@NonNull l lVar, long j10, @NonNull a aVar) {
        synchronized (this.f14747d) {
            p e10 = p.e();
            String str = f14743e;
            e10.a(str, "Starting timer for " + lVar);
            b(lVar);
            b bVar = new b(this, lVar);
            this.f14745b.put(lVar, bVar);
            this.f14746c.put(lVar, aVar);
            this.f14744a.b(j10, bVar);
        }
    }

    public void b(@NonNull l lVar) {
        synchronized (this.f14747d) {
            if (this.f14745b.remove(lVar) != null) {
                p e10 = p.e();
                String str = f14743e;
                e10.a(str, "Stopping timer for " + lVar);
                this.f14746c.remove(lVar);
            }
        }
    }
}
