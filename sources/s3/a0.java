package s3;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.h;
import androidx.work.i;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.b;
import androidx.work.p;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import r3.t;
import r3.u;
import t3.c;

public class a0 implements i {

    /* renamed from: d  reason: collision with root package name */
    private static final String f14718d = p.i("WMFgUpdater");

    /* renamed from: a  reason: collision with root package name */
    private final c f14719a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.work.impl.foreground.a f14720b;

    /* renamed from: c  reason: collision with root package name */
    final t f14721c;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f14722a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UUID f14723b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f14724c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f14725d;

        a(androidx.work.impl.utils.futures.c cVar, UUID uuid, h hVar, Context context) {
            this.f14722a = cVar;
            this.f14723b = uuid;
            this.f14724c = hVar;
            this.f14725d = context;
        }

        public void run() {
            try {
                if (!this.f14722a.isCancelled()) {
                    String uuid = this.f14723b.toString();
                    androidx.work.impl.model.a h10 = a0.this.f14721c.h(uuid);
                    if (h10 == null || h10.f7610b.isFinished()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    a0.this.f14720b.c(uuid, this.f14724c);
                    this.f14725d.startService(b.c(this.f14725d, u.a(h10), this.f14724c));
                }
                this.f14722a.o(null);
            } catch (Throwable th2) {
                this.f14722a.p(th2);
            }
        }
    }

    public a0(@NonNull WorkDatabase workDatabase, @NonNull androidx.work.impl.foreground.a aVar, @NonNull c cVar) {
        this.f14720b = aVar;
        this.f14719a = cVar;
        this.f14721c = workDatabase.i();
    }

    @NonNull
    public ListenableFuture<Void> a(@NonNull Context context, @NonNull UUID uuid, @NonNull h hVar) {
        androidx.work.impl.utils.futures.c s10 = androidx.work.impl.utils.futures.c.s();
        this.f14719a.c(new a(s10, uuid, hVar, context));
        return s10;
    }
}
