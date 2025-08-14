package s3;

import androidx.work.impl.WorkDatabase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Ls3/i;", "", "", "minInclusive", "maxInclusive", "e", "c", "Landroidx/work/impl/WorkDatabase;", "a", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "<init>", "(Landroidx/work/impl/WorkDatabase;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WorkDatabase f14757a;

    public i(@NotNull WorkDatabase workDatabase) {
        this.f14757a = workDatabase;
    }

    /* access modifiers changed from: private */
    public static final Integer d(i iVar) {
        return Integer.valueOf(j.d(iVar.f14757a, "next_alarm_manager_id"));
    }

    /* access modifiers changed from: private */
    public static final Integer f(i iVar, int i10, int i11) {
        int a10 = j.d(iVar.f14757a, "next_job_scheduler_id");
        boolean z10 = false;
        if (i10 <= a10 && a10 <= i11) {
            z10 = true;
        }
        if (!z10) {
            j.e(iVar.f14757a, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = a10;
        }
        return Integer.valueOf(i10);
    }

    public final int c() {
        return ((Number) this.f14757a.runInTransaction(new g(this))).intValue();
    }

    public final int e(int i10, int i11) {
        return ((Number) this.f14757a.runInTransaction(new h(this, i10, i11))).intValue();
    }
}
