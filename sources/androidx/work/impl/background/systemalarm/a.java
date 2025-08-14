package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.work.impl.WorkDatabase;
import androidx.work.p;
import com.google.android.exoplayer2.C;
import r3.h;
import r3.i;
import r3.k;
import r3.l;

class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7427a = p.i("Alarms");

    @RequiresApi
    /* renamed from: androidx.work.impl.background.systemalarm.a$a  reason: collision with other inner class name */
    static class C0110a {
        static void a(AlarmManager alarmManager, int i10, long j10, PendingIntent pendingIntent) {
            alarmManager.setExact(i10, j10, pendingIntent);
        }
    }

    public static void a(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull l lVar) {
        i f10 = workDatabase.f();
        h a10 = f10.a(lVar);
        if (a10 != null) {
            b(context, lVar, a10.f14216c);
            p e10 = p.e();
            String str = f7427a;
            e10.a(str, "Removing SystemIdInfo for workSpecId (" + lVar + ")");
            f10.g(lVar);
        }
    }

    private static void b(@NonNull Context context, @NonNull l lVar, int i10) {
        int i11;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent b10 = b.b(context, lVar);
        if (Build.VERSION.SDK_INT >= 23) {
            i11 = 603979776;
        } else {
            i11 = 536870912;
        }
        PendingIntent service = PendingIntent.getService(context, i10, b10, i11);
        if (service != null && alarmManager != null) {
            p e10 = p.e();
            String str = f7427a;
            e10.a(str, "Cancelling existing alarm with (workSpecId, systemId) (" + lVar + ", " + i10 + ")");
            alarmManager.cancel(service);
        }
    }

    public static void c(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull l lVar, long j10) {
        i f10 = workDatabase.f();
        h a10 = f10.a(lVar);
        if (a10 != null) {
            b(context, lVar, a10.f14216c);
            d(context, lVar, a10.f14216c, j10);
            return;
        }
        int c10 = new s3.i(workDatabase).c();
        f10.b(k.a(lVar, c10));
        d(context, lVar, c10, j10);
    }

    private static void d(@NonNull Context context, @NonNull l lVar, int i10, long j10) {
        int i11;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 23) {
            i11 = 201326592;
        } else {
            i11 = C.BUFFER_FLAG_FIRST_SAMPLE;
        }
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, lVar), i11);
        if (alarmManager != null) {
            C0110a.a(alarmManager, 0, j10, service);
        }
    }
}
