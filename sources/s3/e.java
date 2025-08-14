package s3;

import android.os.Build;
import androidx.work.c;
import androidx.work.e;
import androidx.work.impl.model.a;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.t;
import androidx.work.y;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u001a\u001e\u0010\u0006\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u001a\u001e\u0010\n\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/model/a;", "workSpec", "a", "", "Landroidx/work/impl/t;", "schedulers", "c", "", "className", "", "b", "work-runtime_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    @NotNull
    public static final a a(@NotNull a aVar) {
        a aVar2 = aVar;
        Class<ConstraintTrackingWorker> cls = ConstraintTrackingWorker.class;
        c cVar = aVar2.f7618j;
        String str = aVar2.f7611c;
        if (Intrinsics.a(str, cls.getName())) {
            return aVar2;
        }
        if (!cVar.f() && !cVar.i()) {
            return aVar2;
        }
        androidx.work.e a10 = new e.a().c(aVar2.f7613e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).a();
        return a.e(aVar, (String) null, (y.a) null, cls.getName(), (String) null, a10, (androidx.work.e) null, 0, 0, 0, (c) null, 0, (androidx.work.a) null, 0, 0, 0, 0, false, (t) null, 0, 0, 1048555, (Object) null);
    }

    private static final boolean b(List<? extends androidx.work.impl.t> list, String str) {
        try {
            Class<?> cls = Class.forName(str);
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (androidx.work.impl.t tVar : list) {
                if (cls.isAssignableFrom(tVar.getClass())) {
                    return true;
                }
            }
            return false;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @NotNull
    public static final a c(@NotNull List<? extends androidx.work.impl.t> list, @NotNull a aVar) {
        int i10 = Build.VERSION.SDK_INT;
        boolean z10 = false;
        if (23 <= i10 && i10 < 26) {
            z10 = true;
        }
        if (z10) {
            return a(aVar);
        }
        if (i10 > 22 || !b(list, "androidx.work.impl.background.gcm.GcmScheduler")) {
            return aVar;
        }
        return a(aVar);
    }
}
