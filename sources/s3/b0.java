package s3;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.p;
import androidx.work.u;
import androidx.work.y;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import t3.c;

public class b0 implements u {

    /* renamed from: c  reason: collision with root package name */
    static final String f14728c = p.i("WorkProgressUpdater");

    /* renamed from: a  reason: collision with root package name */
    final WorkDatabase f14729a;

    /* renamed from: b  reason: collision with root package name */
    final c f14730b;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UUID f14731a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f14732b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f14733c;

        a(UUID uuid, e eVar, androidx.work.impl.utils.futures.c cVar) {
            this.f14731a = uuid;
            this.f14732b = eVar;
            this.f14733c = cVar;
        }

        public void run() {
            String uuid = this.f14731a.toString();
            p e10 = p.e();
            String str = b0.f14728c;
            e10.a(str, "Updating progress for " + this.f14731a + " (" + this.f14732b + ")");
            b0.this.f14729a.beginTransaction();
            try {
                androidx.work.impl.model.a h10 = b0.this.f14729a.i().h(uuid);
                if (h10 != null) {
                    if (h10.f7610b == y.a.RUNNING) {
                        b0.this.f14729a.h().c(new r3.p(uuid, this.f14732b));
                    } else {
                        p e11 = p.e();
                        e11.k(str, "Ignoring setProgressAsync(...). WorkSpec (" + uuid + ") is not in a RUNNING state.");
                    }
                    this.f14733c.o(null);
                    b0.this.f14729a.setTransactionSuccessful();
                    b0.this.f14729a.endTransaction();
                    return;
                }
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            } catch (Throwable th2) {
                b0.this.f14729a.endTransaction();
                throw th2;
            }
        }
    }

    public b0(@NonNull WorkDatabase workDatabase, @NonNull c cVar) {
        this.f14729a = workDatabase;
        this.f14730b = cVar;
    }

    @NonNull
    public ListenableFuture<Void> a(@NonNull Context context, @NonNull UUID uuid, @NonNull e eVar) {
        androidx.work.impl.utils.futures.c s10 = androidx.work.impl.utils.futures.c.s();
        this.f14730b.c(new a(uuid, eVar, s10));
        return s10;
    }
}
