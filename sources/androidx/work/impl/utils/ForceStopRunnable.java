package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a0;
import androidx.work.impl.background.systemjob.k;
import androidx.work.impl.e0;
import androidx.work.impl.model.a;
import androidx.work.impl.u;
import androidx.work.p;
import androidx.work.y;
import com.google.android.exoplayer2.C;
import java.util.List;
import java.util.concurrent.TimeUnit;
import r3.t;
import s3.q;
import s3.r;

public class ForceStopRunnable implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    private static final String f7665e = p.i("ForceStopRunnable");

    /* renamed from: f  reason: collision with root package name */
    private static final long f7666f = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a  reason: collision with root package name */
    private final Context f7667a;

    /* renamed from: b  reason: collision with root package name */
    private final e0 f7668b;

    /* renamed from: c  reason: collision with root package name */
    private final q f7669c;

    /* renamed from: d  reason: collision with root package name */
    private int f7670d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private static final String f7671a = p.i("ForceStopRunnable$Rcvr");

        public void onReceive(@NonNull Context context, @Nullable Intent intent) {
            if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                p.e().j(f7671a, "Rescheduling alarm that keeps track of force-stops.");
                ForceStopRunnable.g(context);
            }
        }
    }

    public ForceStopRunnable(@NonNull Context context, @NonNull e0 e0Var) {
        this.f7667a = context.getApplicationContext();
        this.f7668b = e0Var;
        this.f7669c = e0Var.n();
    }

    @VisibleForTesting
    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context context) {
        int i10;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 31) {
            i10 = 167772160;
        } else {
            i10 = C.BUFFER_FLAG_FIRST_SAMPLE;
        }
        PendingIntent d10 = d(context, i10);
        long currentTimeMillis = System.currentTimeMillis() + f7666f;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d10);
        }
    }

    @VisibleForTesting
    public boolean a() {
        boolean z10;
        boolean z11;
        if (Build.VERSION.SDK_INT >= 23) {
            z10 = k.i(this.f7667a, this.f7668b);
        } else {
            z10 = false;
        }
        WorkDatabase r10 = this.f7668b.r();
        t i10 = r10.i();
        r3.q h10 = r10.h();
        r10.beginTransaction();
        try {
            List<a> s10 = i10.s();
            if (s10 == null || s10.isEmpty()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                for (a next : s10) {
                    i10.q(y.a.ENQUEUED, next.f7609a);
                    i10.n(next.f7609a, -1);
                }
            }
            h10.d();
            r10.setTransactionSuccessful();
            if (z11 || z10) {
                return true;
            }
            return false;
        } finally {
            r10.endTransaction();
        }
    }

    @VisibleForTesting
    public void b() {
        boolean a10 = a();
        if (h()) {
            p.e().a(f7665e, "Rescheduling Workers.");
            this.f7668b.v();
            this.f7668b.n().e(false);
        } else if (e()) {
            p.e().a(f7665e, "Application was force-stopped, rescheduling.");
            this.f7668b.v();
            this.f7669c.d(System.currentTimeMillis());
        } else if (a10) {
            p.e().a(f7665e, "Found unfinished work, scheduling it.");
            u.b(this.f7668b.k(), this.f7668b.r(), this.f7668b.p());
        }
    }

    @VisibleForTesting
    @SuppressLint({"ClassVerificationFailure"})
    public boolean e() {
        int i10 = 536870912;
        try {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31) {
                i10 = 570425344;
            }
            PendingIntent d10 = d(this.f7667a, i10);
            if (i11 >= 30) {
                if (d10 != null) {
                    d10.cancel();
                }
                List a10 = ((ActivityManager) this.f7667a.getSystemService("activity")).getHistoricalProcessExitReasons((String) null, 0, 0);
                if (a10 != null && !a10.isEmpty()) {
                    long a11 = this.f7669c.a();
                    for (int i12 = 0; i12 < a10.size(); i12++) {
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) a10.get(i12);
                        if (applicationExitInfo.getReason() == 10 && applicationExitInfo.getTimestamp() >= a11) {
                            return true;
                        }
                    }
                }
            } else if (d10 == null) {
                g(this.f7667a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e10) {
            p.e().l(f7665e, "Ignoring exception", e10);
            return true;
        }
    }

    @VisibleForTesting
    public boolean f() {
        b k10 = this.f7668b.k();
        if (TextUtils.isEmpty(k10.c())) {
            p.e().a(f7665e, "The default process name was not specified.");
            return true;
        }
        boolean b10 = r.b(this.f7667a, k10);
        p e10 = p.e();
        String str = f7665e;
        e10.a(str, "Is default app process = " + b10);
        return b10;
    }

    @VisibleForTesting
    public boolean h() {
        return this.f7668b.n().b();
    }

    @VisibleForTesting
    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    public void run() {
        try {
            if (!f()) {
                this.f7668b.u();
                return;
            }
            while (true) {
                a0.d(this.f7667a);
                p.e().a(f7665e, "Performing cleanup operations.");
                b();
                break;
            }
            this.f7668b.u();
        } catch (SQLiteException e10) {
            p.e().c(f7665e, "Unexpected SQLite exception during migrations");
            IllegalStateException illegalStateException = new IllegalStateException("Unexpected SQLite exception during migrations", e10);
            androidx.core.util.a<Throwable> e11 = this.f7668b.k().e();
            if (e11 != null) {
                e11.accept(illegalStateException);
            } else {
                throw illegalStateException;
            }
        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e12) {
            int i10 = this.f7670d + 1;
            this.f7670d = i10;
            if (i10 >= 3) {
                p e13 = p.e();
                String str = f7665e;
                e13.d(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e12);
                IllegalStateException illegalStateException2 = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e12);
                androidx.core.util.a<Throwable> e14 = this.f7668b.k().e();
                if (e14 != null) {
                    p.e().b(str, "Routing exception to the specified exception handler", illegalStateException2);
                    e14.accept(illegalStateException2);
                } else {
                    throw illegalStateException2;
                }
            } else {
                p e15 = p.e();
                String str2 = f7665e;
                e15.b(str2, "Retrying after " + (((long) i10) * 300), e12);
                i(((long) this.f7670d) * 300);
            }
        } catch (Throwable th2) {
            this.f7668b.u();
            throw th2;
        }
    }
}
