package com.urbanairship.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.Predicate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GlobalActivityMonitor implements ActivityMonitor {

    /* renamed from: i  reason: collision with root package name */
    private static GlobalActivityMonitor f36562i;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Handler f36563a = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Runnable f36564b = new b();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f36565c = 0;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public long f36566d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f36567e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final List<Activity> f36568f = new ArrayList();
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ForwardingApplicationListener f36569g = new ForwardingApplicationListener();
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final ForwardingActivityListener f36570h = new a();

    class a extends ForwardingActivityListener {
        a() {
        }

        public void onActivityPaused(Activity activity) {
            GlobalActivityMonitor.this.f36568f.remove(activity);
            super.onActivityPaused(activity);
        }

        public void onActivityResumed(Activity activity) {
            GlobalActivityMonitor.this.f36568f.add(activity);
            super.onActivityResumed(activity);
        }

        public void onActivityStarted(Activity activity) {
            GlobalActivityMonitor.this.f36563a.removeCallbacks(GlobalActivityMonitor.this.f36564b);
            GlobalActivityMonitor.e(GlobalActivityMonitor.this);
            if (!GlobalActivityMonitor.this.f36567e) {
                boolean unused = GlobalActivityMonitor.this.f36567e = true;
                GlobalActivityMonitor.this.f36569g.onForeground(System.currentTimeMillis());
            }
            super.onActivityStarted(activity);
        }

        public void onActivityStopped(Activity activity) {
            if (GlobalActivityMonitor.this.f36565c > 0) {
                GlobalActivityMonitor.f(GlobalActivityMonitor.this);
            }
            if (GlobalActivityMonitor.this.f36565c == 0 && GlobalActivityMonitor.this.f36567e) {
                long unused = GlobalActivityMonitor.this.f36566d = System.currentTimeMillis() + 200;
                GlobalActivityMonitor.this.f36563a.postDelayed(GlobalActivityMonitor.this.f36564b, 200);
            }
            super.onActivityStopped(activity);
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            boolean unused = GlobalActivityMonitor.this.f36567e = false;
            GlobalActivityMonitor.this.f36569g.onBackground(GlobalActivityMonitor.this.f36566d);
        }
    }

    static /* synthetic */ int e(GlobalActivityMonitor globalActivityMonitor) {
        int i10 = globalActivityMonitor.f36565c;
        globalActivityMonitor.f36565c = i10 + 1;
        return i10;
    }

    static /* synthetic */ int f(GlobalActivityMonitor globalActivityMonitor) {
        int i10 = globalActivityMonitor.f36565c;
        globalActivityMonitor.f36565c = i10 - 1;
        return i10;
    }

    @NonNull
    public static GlobalActivityMonitor shared(@NonNull Context context) {
        GlobalActivityMonitor globalActivityMonitor = f36562i;
        if (globalActivityMonitor != null) {
            return globalActivityMonitor;
        }
        synchronized (GlobalActivityMonitor.class) {
            if (f36562i == null) {
                GlobalActivityMonitor globalActivityMonitor2 = new GlobalActivityMonitor();
                f36562i = globalActivityMonitor2;
                globalActivityMonitor2.l(context);
            }
        }
        return f36562i;
    }

    public void addActivityListener(@NonNull ActivityListener activityListener) {
        this.f36570h.addListener(activityListener);
    }

    public void addApplicationListener(@NonNull ApplicationListener applicationListener) {
        this.f36569g.addListener(applicationListener);
    }

    @NonNull
    public List<Activity> getResumedActivities() {
        return Collections.unmodifiableList(this.f36568f);
    }

    public boolean isAppForegrounded() {
        return this.f36567e;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void l(@NonNull Context context) {
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.f36570h);
    }

    public void removeActivityListener(@NonNull ActivityListener activityListener) {
        this.f36570h.removeListener(activityListener);
    }

    public void removeApplicationListener(@NonNull ApplicationListener applicationListener) {
        this.f36569g.removeListener(applicationListener);
    }

    @NonNull
    public List<Activity> getResumedActivities(@NonNull Predicate<Activity> predicate) {
        ArrayList arrayList = new ArrayList();
        for (Activity next : this.f36568f) {
            if (predicate.apply(next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
