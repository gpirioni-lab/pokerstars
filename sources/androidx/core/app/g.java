package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

final class g {

    /* renamed from: a  reason: collision with root package name */
    protected static final Class<?> f4322a;

    /* renamed from: b  reason: collision with root package name */
    protected static final Field f4323b = b();

    /* renamed from: c  reason: collision with root package name */
    protected static final Field f4324c = f();

    /* renamed from: d  reason: collision with root package name */
    protected static final Method f4325d;

    /* renamed from: e  reason: collision with root package name */
    protected static final Method f4326e;

    /* renamed from: f  reason: collision with root package name */
    protected static final Method f4327f;

    /* renamed from: g  reason: collision with root package name */
    private static final Handler f4328g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f4329a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f4330b;

        a(d dVar, Object obj) {
            this.f4329a = dVar;
            this.f4330b = obj;
        }

        public void run() {
            this.f4329a.f4335a = this.f4330b;
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f4331a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f4332b;

        b(Application application, d dVar) {
            this.f4331a = application;
            this.f4332b = dVar;
        }

        public void run() {
            this.f4331a.unregisterActivityLifecycleCallbacks(this.f4332b);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f4333a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f4334b;

        c(Object obj, Object obj2) {
            this.f4333a = obj;
            this.f4334b = obj2;
        }

        public void run() {
            try {
                Method method = g.f4325d;
                if (method != null) {
                    method.invoke(this.f4333a, new Object[]{this.f4334b, Boolean.FALSE, "AppCompat recreation"});
                    return;
                }
                g.f4326e.invoke(this.f4333a, new Object[]{this.f4334b, Boolean.FALSE});
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
            }
        }
    }

    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a  reason: collision with root package name */
        Object f4335a;

        /* renamed from: b  reason: collision with root package name */
        private Activity f4336b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4337c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4338d = false;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4339e = false;

        /* renamed from: f  reason: collision with root package name */
        private boolean f4340f = false;

        d(@NonNull Activity activity) {
            this.f4336b = activity;
            this.f4337c = activity.hashCode();
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        public void onActivityDestroyed(Activity activity) {
            if (this.f4336b == activity) {
                this.f4336b = null;
                this.f4339e = true;
            }
        }

        public void onActivityPaused(Activity activity) {
            if (this.f4339e && !this.f4340f && !this.f4338d && g.h(this.f4335a, this.f4337c, activity)) {
                this.f4340f = true;
                this.f4335a = null;
            }
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
            if (this.f4336b == activity) {
                this.f4338d = true;
            }
        }

        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> a10 = a();
        f4322a = a10;
        f4325d = d(a10);
        f4326e = c(a10);
        f4327f = e(a10);
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE});
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", new Class[]{IBinder.class, Boolean.TYPE, String.class});
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", new Class[]{IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2});
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f4324c.get(activity);
            if (obj2 == obj) {
                if (activity.hashCode() == i10) {
                    f4328g.postAtFrontOfQueue(new c(f4323b.get(activity), obj2));
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            return false;
        }
    }

    static boolean i(@NonNull Activity activity) {
        Object obj;
        Application application;
        d dVar;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (g() && f4327f == null) {
            return false;
        } else {
            if (f4326e == null && f4325d == null) {
                return false;
            }
            try {
                Object obj2 = f4324c.get(activity);
                if (obj2 == null || (obj = f4323b.get(activity)) == null) {
                    return false;
                }
                application = activity.getApplication();
                dVar = new d(activity);
                application.registerActivityLifecycleCallbacks(dVar);
                Handler handler = f4328g;
                handler.post(new a(dVar, obj2));
                if (g()) {
                    Method method = f4327f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, new Object[]{obj2, null, null, 0, bool, null, null, bool, bool});
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }
}
