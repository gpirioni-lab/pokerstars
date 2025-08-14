package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.impl.e0;
import androidx.work.impl.model.a;
import androidx.work.o;
import androidx.work.p;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import o3.c;
import o3.e;
import org.jetbrains.annotations.NotNull;
import u3.b;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0016\u0010\f\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R8\u0010\u001c\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00060\u0006 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00190\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR(\u0010\"\u001a\u0004\u0018\u00010\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u00018G@BX\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/o;", "Lo3/c;", "", "d", "Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/work/o$a;", "startWork", "onStopped", "", "Landroidx/work/impl/model/a;", "workSpecs", "f", "b", "Landroidx/work/WorkerParameters;", "c", "Landroidx/work/WorkerParameters;", "workerParameters", "", "Ljava/lang/Object;", "lock", "", "e", "Z", "areConstraintsUnmet", "Landroidx/work/impl/utils/futures/c;", "kotlin.jvm.PlatformType", "Landroidx/work/impl/utils/futures/c;", "future", "<set-?>", "g", "Landroidx/work/o;", "getDelegate", "()Landroidx/work/o;", "delegate", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class ConstraintTrackingWorker extends o implements c {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final WorkerParameters f7702c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Object f7703d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f7704e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c<o.a> f7705f = androidx.work.impl.utils.futures.c.s();

    /* renamed from: g  reason: collision with root package name */
    private o f7706g;

    public ConstraintTrackingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f7702c = workerParameters;
    }

    private final void d() {
        boolean z10;
        if (!this.f7705f.isCancelled()) {
            String l10 = getInputData().l("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            p e10 = p.e();
            if (l10 == null || l10.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                e10.c(u3.c.f15388a, "No worker to delegate to.");
                boolean unused = u3.c.d(this.f7705f);
                return;
            }
            o b10 = getWorkerFactory().b(getApplicationContext(), l10, this.f7702c);
            this.f7706g = b10;
            if (b10 == null) {
                e10.a(u3.c.f15388a, "No worker to delegate to.");
                boolean unused2 = u3.c.d(this.f7705f);
                return;
            }
            e0 m10 = e0.m(getApplicationContext());
            a h10 = m10.r().i().h(getId().toString());
            if (h10 == null) {
                boolean unused3 = u3.c.d(this.f7705f);
                return;
            }
            e eVar = new e(m10.q(), (c) this);
            eVar.a(q.e(h10));
            if (eVar.d(getId().toString())) {
                String a10 = u3.c.f15388a;
                e10.a(a10, "Constraints met for delegate " + l10);
                try {
                    ListenableFuture<o.a> startWork = this.f7706g.startWork();
                    startWork.addListener(new b(this, startWork), getBackgroundExecutor());
                } catch (Throwable th2) {
                    String a11 = u3.c.f15388a;
                    e10.b(a11, "Delegated worker " + l10 + " threw exception in startWork.", th2);
                    synchronized (this.f7703d) {
                        if (this.f7704e) {
                            e10.a(u3.c.f15388a, "Constraints were unmet, Retrying.");
                            boolean unused4 = u3.c.e(this.f7705f);
                        } else {
                            boolean unused5 = u3.c.d(this.f7705f);
                        }
                    }
                }
            } else {
                String a12 = u3.c.f15388a;
                e10.a(a12, "Constraints not met for delegate " + l10 + ". Requesting retry.");
                boolean unused6 = u3.c.e(this.f7705f);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void e(ConstraintTrackingWorker constraintTrackingWorker, ListenableFuture listenableFuture) {
        synchronized (constraintTrackingWorker.f7703d) {
            if (constraintTrackingWorker.f7704e) {
                boolean unused = u3.c.e(constraintTrackingWorker.f7705f);
            } else {
                constraintTrackingWorker.f7705f.q(listenableFuture);
            }
            Unit unit = Unit.f39065a;
        }
    }

    /* access modifiers changed from: private */
    public static final void g(ConstraintTrackingWorker constraintTrackingWorker) {
        constraintTrackingWorker.d();
    }

    public void b(@NotNull List<a> list) {
        p e10 = p.e();
        String a10 = u3.c.f15388a;
        e10.a(a10, "Constraints changed for " + list);
        synchronized (this.f7703d) {
            this.f7704e = true;
            Unit unit = Unit.f39065a;
        }
    }

    public void f(@NotNull List<a> list) {
    }

    public void onStopped() {
        super.onStopped();
        o oVar = this.f7706g;
        if (oVar != null && !oVar.isStopped()) {
            oVar.stop();
        }
    }

    @NotNull
    public ListenableFuture<o.a> startWork() {
        getBackgroundExecutor().execute(new u3.a(this));
        return this.f7705f;
    }
}
