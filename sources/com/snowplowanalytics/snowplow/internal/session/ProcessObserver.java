package com.snowplowanalytics.snowplow.internal.session;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.lifecycle.f0;
import androidx.lifecycle.k0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import java.util.HashMap;
import qg.i;

@TargetApi(14)
public class ProcessObserver implements u {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f32190a = "ProcessObserver";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static b f32191b = b.NONE;

    static class a implements Runnable {
        a() {
        }

        public void run() {
            try {
                k0.l().getLifecycle().a(new ProcessObserver((a) null));
                b unused = ProcessObserver.f32191b = b.COMPLETE;
            } catch (NoClassDefFoundError unused2) {
                b unused3 = ProcessObserver.f32191b = b.NONE;
                i.b(ProcessObserver.f32190a, "Class 'ProcessLifecycleOwner' not found. The tracker can't track lifecycle events.", new Object[0]);
            }
        }
    }

    private enum b {
        NONE,
        IN_PROGRESS,
        COMPLETE
    }

    private ProcessObserver() {
    }

    /* synthetic */ ProcessObserver(a aVar) {
        this();
    }

    public static synchronized void c(@NonNull Context context) {
        synchronized (ProcessObserver.class) {
            if (f32191b == b.NONE) {
                f32191b = b.IN_PROGRESS;
                new Handler(context.getMainLooper()).post(new a());
            }
        }
    }

    @f0(m.a.ON_STOP)
    public void onEnterBackground() {
        i.a(f32190a, "App enter background", new Object[0]);
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("isForeground", Boolean.FALSE);
            rg.b.b("SnowplowLifecycleTracking", hashMap);
        } catch (Exception e10) {
            i.b(f32190a, "Method onEnterBackground raised an exception: %s", e10);
        }
    }

    @f0(m.a.ON_START)
    public void onEnterForeground() {
        i.a(f32190a, "App enter foreground", new Object[0]);
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("isForeground", Boolean.TRUE);
            rg.b.b("SnowplowLifecycleTracking", hashMap);
        } catch (Exception e10) {
            i.b(f32190a, "Method onEnterForeground raised an exception: %s", e10);
        }
    }
}
