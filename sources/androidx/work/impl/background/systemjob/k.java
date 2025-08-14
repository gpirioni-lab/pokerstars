package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e0;
import androidx.work.impl.model.a;
import androidx.work.impl.t;
import androidx.work.p;
import androidx.work.y;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import r3.h;
import r3.l;
import r3.u;
import s3.i;

@RequiresApi
public class k implements t {

    /* renamed from: e  reason: collision with root package name */
    private static final String f7478e = p.i("SystemJobScheduler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7479a;

    /* renamed from: b  reason: collision with root package name */
    private final JobScheduler f7480b;

    /* renamed from: c  reason: collision with root package name */
    private final e0 f7481c;

    /* renamed from: d  reason: collision with root package name */
    private final j f7482d;

    public k(@NonNull Context context, @NonNull e0 e0Var) {
        this(context, e0Var, (JobScheduler) context.getSystemService("jobscheduler"), new j(context));
    }

    public static void b(@NonNull Context context) {
        List<JobInfo> g10;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (g10 = g(context, jobScheduler)) != null && !g10.isEmpty()) {
            for (JobInfo id2 : g10) {
                d(jobScheduler, id2.getId());
            }
        }
    }

    private static void d(@NonNull JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            p.e().d(f7478e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", new Object[]{Integer.valueOf(i10)}), th2);
        }
    }

    @Nullable
    private static List<Integer> f(@NonNull Context context, @NonNull JobScheduler jobScheduler, @NonNull String str) {
        List<JobInfo> g10 = g(context, jobScheduler);
        if (g10 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo next : g10) {
            l h10 = h(next);
            if (h10 != null && str.equals(h10.b())) {
                arrayList.add(Integer.valueOf(next.getId()));
            }
        }
        return arrayList;
    }

    @Nullable
    private static List<JobInfo> g(@NonNull Context context, @NonNull JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th2) {
            p.e().d(f7478e, "getAllPendingJobs() is not reliable on this device.", th2);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo next : list) {
            if (componentName.equals(next.getService())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Nullable
    private static l h(@NonNull JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new l(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(@NonNull Context context, @NonNull e0 e0Var) {
        int i10;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> g10 = g(context, jobScheduler);
        List<String> d10 = e0Var.r().f().d();
        boolean z10 = false;
        if (g10 != null) {
            i10 = g10.size();
        } else {
            i10 = 0;
        }
        HashSet hashSet = new HashSet(i10);
        if (g10 != null && !g10.isEmpty()) {
            for (JobInfo next : g10) {
                l h10 = h(next);
                if (h10 != null) {
                    hashSet.add(h10.b());
                } else {
                    d(jobScheduler, next.getId());
                }
            }
        }
        Iterator<String> it = d10.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains(it.next())) {
                    p.e().a(f7478e, "Reconciling jobs");
                    z10 = true;
                    break;
                }
            } else {
                break;
            }
        }
        if (z10) {
            WorkDatabase r10 = e0Var.r();
            r10.beginTransaction();
            try {
                r3.t i11 = r10.i();
                for (String n10 : d10) {
                    i11.n(n10, -1);
                }
                r10.setTransactionSuccessful();
            } finally {
                r10.endTransaction();
            }
        }
        return z10;
    }

    public void a(@NonNull String str) {
        List<Integer> f10 = f(this.f7479a, this.f7480b, str);
        if (f10 != null && !f10.isEmpty()) {
            for (Integer intValue : f10) {
                d(this.f7480b, intValue.intValue());
            }
            this.f7481c.r().f().f(str);
        }
    }

    public void c(@NonNull a... aVarArr) {
        int i10;
        List<Integer> f10;
        int i11;
        WorkDatabase r10 = this.f7481c.r();
        i iVar = new i(r10);
        int length = aVarArr.length;
        int i12 = 0;
        while (i12 < length) {
            a aVar = aVarArr[i12];
            r10.beginTransaction();
            try {
                a h10 = r10.i().h(aVar.f7609a);
                if (h10 == null) {
                    p e10 = p.e();
                    String str = f7478e;
                    e10.k(str, "Skipping scheduling " + aVar.f7609a + " because it's no longer in the DB");
                    r10.setTransactionSuccessful();
                } else if (h10.f7610b != y.a.ENQUEUED) {
                    p e11 = p.e();
                    String str2 = f7478e;
                    e11.k(str2, "Skipping scheduling " + aVar.f7609a + " because it is no longer enqueued");
                    r10.setTransactionSuccessful();
                } else {
                    l a10 = u.a(aVar);
                    h a11 = r10.f().a(a10);
                    if (a11 != null) {
                        i10 = a11.f14216c;
                    } else {
                        i10 = iVar.e(this.f7481c.k().i(), this.f7481c.k().g());
                    }
                    if (a11 == null) {
                        this.f7481c.r().f().b(r3.k.a(a10, i10));
                    }
                    j(aVar, i10);
                    if (Build.VERSION.SDK_INT == 23 && (f10 = f(this.f7479a, this.f7480b, aVar.f7609a)) != null) {
                        int indexOf = f10.indexOf(Integer.valueOf(i10));
                        if (indexOf >= 0) {
                            f10.remove(indexOf);
                        }
                        if (!f10.isEmpty()) {
                            i11 = f10.get(0).intValue();
                        } else {
                            i11 = iVar.e(this.f7481c.k().i(), this.f7481c.k().g());
                        }
                        j(aVar, i11);
                    }
                    r10.setTransactionSuccessful();
                }
                i12++;
            } finally {
                r10.endTransaction();
            }
        }
    }

    public boolean e() {
        return true;
    }

    @VisibleForTesting
    public void j(@NonNull a aVar, int i10) {
        int i11;
        JobInfo a10 = this.f7482d.a(aVar, i10);
        p e10 = p.e();
        String str = f7478e;
        e10.a(str, "Scheduling work ID " + aVar.f7609a + "Job ID " + i10);
        try {
            if (this.f7480b.schedule(a10) == 0) {
                p e11 = p.e();
                e11.k(str, "Unable to schedule work ID " + aVar.f7609a);
                if (aVar.f7625q && aVar.f7626r == androidx.work.t.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    aVar.f7625q = false;
                    p.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", new Object[]{aVar.f7609a}));
                    j(aVar, i10);
                }
            }
        } catch (IllegalStateException e12) {
            List<JobInfo> g10 = g(this.f7479a, this.f7480b);
            if (g10 != null) {
                i11 = g10.size();
            } else {
                i11 = 0;
            }
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", new Object[]{Integer.valueOf(i11), Integer.valueOf(this.f7481c.r().i().f().size()), Integer.valueOf(this.f7481c.k().h())});
            p.e().c(f7478e, format);
            IllegalStateException illegalStateException = new IllegalStateException(format, e12);
            androidx.core.util.a<Throwable> l10 = this.f7481c.k().l();
            if (l10 != null) {
                l10.accept(illegalStateException);
                return;
            }
            throw illegalStateException;
        } catch (Throwable th2) {
            p e13 = p.e();
            String str2 = f7478e;
            e13.d(str2, "Unable to schedule " + aVar, th2);
        }
    }

    @VisibleForTesting
    public k(@NonNull Context context, @NonNull e0 e0Var, @NonNull JobScheduler jobScheduler, @NonNull j jVar) {
        this.f7479a = context;
        this.f7481c = e0Var;
        this.f7480b = jobScheduler;
        this.f7482d = jVar;
    }
}
