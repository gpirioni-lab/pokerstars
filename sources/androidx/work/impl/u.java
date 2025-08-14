package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.b;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemalarm.h;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.background.systemjob.k;
import androidx.work.impl.model.a;
import androidx.work.p;
import java.util.List;
import r3.t;

public class u {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7664a = p.i("Schedulers");

    @NonNull
    static t a(@NonNull Context context, @NonNull e0 e0Var) {
        if (Build.VERSION.SDK_INT >= 23) {
            k kVar = new k(context, e0Var);
            s3.p.a(context, SystemJobService.class, true);
            p.e().a(f7664a, "Created SystemJobScheduler and enabled SystemJobService");
            return kVar;
        }
        t c10 = c(context);
        if (c10 != null) {
            return c10;
        }
        h hVar = new h(context);
        s3.p.a(context, SystemAlarmService.class, true);
        p.e().a(f7664a, "Created SystemAlarmScheduler");
        return hVar;
    }

    public static void b(@NonNull b bVar, @NonNull WorkDatabase workDatabase, @Nullable List<t> list) {
        if (list != null && list.size() != 0) {
            t i10 = workDatabase.i();
            workDatabase.beginTransaction();
            try {
                List<a> p10 = i10.p(bVar.h());
                List<a> l10 = i10.l(200);
                if (p10 != null && p10.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    for (a aVar : p10) {
                        i10.n(aVar.f7609a, currentTimeMillis);
                    }
                }
                workDatabase.setTransactionSuccessful();
                if (p10 != null && p10.size() > 0) {
                    a[] aVarArr = (a[]) p10.toArray(new a[p10.size()]);
                    for (t next : list) {
                        if (next.e()) {
                            next.c(aVarArr);
                        }
                    }
                }
                if (l10 != null && l10.size() > 0) {
                    a[] aVarArr2 = (a[]) l10.toArray(new a[l10.size()]);
                    for (t next2 : list) {
                        if (!next2.e()) {
                            next2.c(aVarArr2);
                        }
                    }
                }
            } finally {
                workDatabase.endTransaction();
            }
        }
    }

    @Nullable
    private static t c(@NonNull Context context) {
        try {
            t tVar = (t) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context});
            p.e().a(f7664a, "Created androidx.work.impl.background.gcm.GcmScheduler");
            return tVar;
        } catch (Throwable th2) {
            p.e().b(f7664a, "Unable to create GCM Scheduler", th2);
            return null;
        }
    }
}
