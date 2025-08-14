package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e0;
import androidx.work.impl.model.a;
import androidx.work.o;
import androidx.work.p;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import r3.i;
import r3.n;
import r3.t;
import r3.w;
import u3.d;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroidx/work/o$a;", "doWork", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class DiagnosticsWorker extends Worker {
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @NotNull
    public o.a doWork() {
        WorkDatabase r10 = e0.m(getApplicationContext()).r();
        t i10 = r10.i();
        n g10 = r10.g();
        w j10 = r10.j();
        i f10 = r10.f();
        List<a> d10 = i10.d(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1));
        List<a> s10 = i10.s();
        List<a> l10 = i10.l(200);
        if (!d10.isEmpty()) {
            p.e().f(d.f15389a, "Recently completed work:\n\n");
            p.e().f(d.f15389a, d.d(g10, j10, f10, d10));
        }
        if (!s10.isEmpty()) {
            p.e().f(d.f15389a, "Running work:\n\n");
            p.e().f(d.f15389a, d.d(g10, j10, f10, s10));
        }
        if (!l10.isEmpty()) {
            p.e().f(d.f15389a, "Enqueued work:\n\n");
            p.e().f(d.f15389a, d.d(g10, j10, f10, l10));
        }
        return o.a.c();
    }
}
