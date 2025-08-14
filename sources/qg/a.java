package qg;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tagmanager.DataLayer;
import ig.h;
import java.util.HashMap;
import rg.b;

@TargetApi(14)
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private static final String f39491a = a.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private static a f39492b;

    private a(@NonNull Context context) {
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    @NonNull
    public static synchronized a a(@NonNull Context context) {
        a aVar;
        synchronized (a.class) {
            if (f39492b == null) {
                f39492b = new a(context);
            }
            aVar = f39492b;
        }
        return aVar;
    }

    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    public void onActivityPaused(@NonNull Activity activity) {
    }

    public void onActivityResumed(@NonNull Activity activity) {
        i.a(f39491a, "Auto screenview occurred - activity has resumed", new Object[0]);
        try {
            h k10 = h.k(activity);
            HashMap hashMap = new HashMap();
            hashMap.put(DataLayer.EVENT_KEY, k10);
            b.b("SnowplowScreenView", hashMap);
        } catch (Exception e10) {
            i.b(f39491a, "Method onActivityResumed raised an exception: %s", e10);
        }
    }

    public void onActivitySaveInstanceState(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    public void onActivityStarted(@NonNull Activity activity) {
    }

    public void onActivityStopped(@NonNull Activity activity) {
    }
}
