package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class e1 {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f4299c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static String f4300d;

    /* renamed from: e  reason: collision with root package name */
    private static Set<String> f4301e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private static final Object f4302f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private static c f4303g;

    /* renamed from: a  reason: collision with root package name */
    private final Context f4304a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationManager f4305b;

    private static class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final String f4306a;

        /* renamed from: b  reason: collision with root package name */
        final int f4307b;

        /* renamed from: c  reason: collision with root package name */
        final String f4308c;

        /* renamed from: d  reason: collision with root package name */
        final Notification f4309d;

        a(String str, int i10, String str2, Notification notification) {
            this.f4306a = str;
            this.f4307b = i10;
            this.f4308c = str2;
            this.f4309d = notification;
        }

        public void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f4306a, this.f4307b, this.f4308c, this.f4309d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[" + "packageName:" + this.f4306a + ", id:" + this.f4307b + ", tag:" + this.f4308c + "]";
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f4310a;

        /* renamed from: b  reason: collision with root package name */
        final IBinder f4311b;

        b(ComponentName componentName, IBinder iBinder) {
            this.f4310a = componentName;
            this.f4311b = iBinder;
        }
    }

    private static class c implements Handler.Callback, ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        private final Context f4312a;

        /* renamed from: b  reason: collision with root package name */
        private final HandlerThread f4313b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f4314c;

        /* renamed from: d  reason: collision with root package name */
        private final Map<ComponentName, a> f4315d = new HashMap();

        /* renamed from: e  reason: collision with root package name */
        private Set<String> f4316e = new HashSet();

        private static class a {

            /* renamed from: a  reason: collision with root package name */
            final ComponentName f4317a;

            /* renamed from: b  reason: collision with root package name */
            boolean f4318b = false;

            /* renamed from: c  reason: collision with root package name */
            INotificationSideChannel f4319c;

            /* renamed from: d  reason: collision with root package name */
            ArrayDeque<d> f4320d = new ArrayDeque<>();

            /* renamed from: e  reason: collision with root package name */
            int f4321e = 0;

            a(ComponentName componentName) {
                this.f4317a = componentName;
            }
        }

        c(Context context) {
            this.f4312a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f4313b = handlerThread;
            handlerThread.start();
            this.f4314c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f4318b) {
                return true;
            }
            boolean bindService = this.f4312a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f4317a), this, 33);
            aVar.f4318b = bindService;
            if (bindService) {
                aVar.f4321e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f4317a);
                this.f4312a.unbindService(this);
            }
            return aVar.f4318b;
        }

        private void b(a aVar) {
            if (aVar.f4318b) {
                this.f4312a.unbindService(this);
                aVar.f4318b = false;
            }
            aVar.f4319c = null;
        }

        private void c(d dVar) {
            j();
            for (a next : this.f4315d.values()) {
                next.f4320d.add(dVar);
                g(next);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f4315d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f4315d.get(componentName);
            if (aVar != null) {
                aVar.f4319c = INotificationSideChannel.Stub.asInterface(iBinder);
                aVar.f4321e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f4315d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f4317a + ", " + aVar.f4320d.size() + " queued tasks");
            }
            if (!aVar.f4320d.isEmpty()) {
                if (!a(aVar) || aVar.f4319c == null) {
                    i(aVar);
                    return;
                }
                while (true) {
                    d peek = aVar.f4320d.peek();
                    if (peek == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Sending task " + peek);
                        }
                        peek.a(aVar.f4319c);
                        aVar.f4320d.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Remote service has died: " + aVar.f4317a);
                        }
                    } catch (RemoteException e10) {
                        Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f4317a, e10);
                    }
                }
                if (!aVar.f4320d.isEmpty()) {
                    i(aVar);
                }
            }
        }

        private void i(a aVar) {
            if (!this.f4314c.hasMessages(3, aVar.f4317a)) {
                int i10 = aVar.f4321e + 1;
                aVar.f4321e = i10;
                if (i10 > 6) {
                    Log.w("NotifManCompat", "Giving up on delivering " + aVar.f4320d.size() + " tasks to " + aVar.f4317a + " after " + aVar.f4321e + " retries");
                    aVar.f4320d.clear();
                    return;
                }
                int i11 = (1 << (i10 - 1)) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i11 + " ms");
                }
                this.f4314c.sendMessageDelayed(this.f4314c.obtainMessage(3, aVar.f4317a), (long) i11);
            }
        }

        private void j() {
            Set<String> e10 = e1.e(this.f4312a);
            if (!e10.equals(this.f4316e)) {
                this.f4316e = e10;
                List<ResolveInfo> queryIntentServices = this.f4312a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet = new HashSet<>();
                for (ResolveInfo next : queryIntentServices) {
                    if (e10.contains(next.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = next.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (next.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet) {
                    if (!this.f4315d.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f4315d.put(componentName2, new a(componentName2));
                    }
                }
                Iterator<Map.Entry<ComponentName, a>> it = this.f4315d.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry next2 = it.next();
                    if (!hashSet.contains(next2.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + next2.getKey());
                        }
                        b((a) next2.getValue());
                        it.remove();
                    }
                }
            }
        }

        public void h(d dVar) {
            this.f4314c.obtainMessage(0, dVar).sendToTarget();
        }

        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((d) message.obj);
                return true;
            } else if (i10 == 1) {
                b bVar = (b) message.obj;
                e(bVar.f4310a, bVar.f4311b);
                return true;
            } else if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            } else if (i10 != 3) {
                return false;
            } else {
                d((ComponentName) message.obj);
                return true;
            }
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f4314c.obtainMessage(1, new b(componentName, iBinder)).sendToTarget();
        }

        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f4314c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private interface d {
        void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    private e1(Context context) {
        this.f4304a = context;
        this.f4305b = (NotificationManager) context.getSystemService("notification");
    }

    @NonNull
    public static e1 d(@NonNull Context context) {
        return new e1(context);
    }

    @NonNull
    public static Set<String> e(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f4299c) {
            if (string != null) {
                if (!string.equals(f4300d)) {
                    String[] split = string.split(":", -1);
                    HashSet hashSet = new HashSet(split.length);
                    for (String unflattenFromString : split) {
                        ComponentName unflattenFromString2 = ComponentName.unflattenFromString(unflattenFromString);
                        if (unflattenFromString2 != null) {
                            hashSet.add(unflattenFromString2.getPackageName());
                        }
                    }
                    f4301e = hashSet;
                    f4300d = string;
                }
            }
            set = f4301e;
        }
        return set;
    }

    private void l(d dVar) {
        synchronized (f4302f) {
            if (f4303g == null) {
                f4303g = new c(this.f4304a.getApplicationContext());
            }
            f4303g.h(dVar);
        }
    }

    private static boolean m(Notification notification) {
        Bundle b10 = a0.b(notification);
        if (b10 == null || !b10.getBoolean("android.support.useSideChannel")) {
            return false;
        }
        return true;
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f4305b.areNotificationsEnabled();
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f4304a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f4304a.getApplicationInfo();
        String packageName = this.f4304a.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class cls2 = Integer.TYPE;
            if (((Integer) cls.getMethod("checkOpNoThrow", new Class[]{cls2, cls2, String.class}).invoke(appOpsManager, new Object[]{Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i10), packageName})).intValue() == 0) {
                return true;
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public void b(int i10) {
        c((String) null, i10);
    }

    public void c(@Nullable String str, int i10) {
        this.f4305b.cancel(str, i10);
    }

    @Nullable
    public NotificationChannelGroup f(@NonNull String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            return this.f4305b.getNotificationChannelGroup(str);
        }
        if (i10 >= 26) {
            for (NotificationChannelGroup next : g()) {
                if (next.getId().equals(str)) {
                    return next;
                }
            }
        }
        return null;
    }

    @NonNull
    public List<NotificationChannelGroup> g() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4305b.getNotificationChannelGroups();
        }
        return Collections.emptyList();
    }

    @NonNull
    public List<NotificationChannel> h() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f4305b.getNotificationChannels();
        }
        return Collections.emptyList();
    }

    @NonNull
    public List<y> i() {
        if (Build.VERSION.SDK_INT >= 26) {
            List<NotificationChannel> h10 = h();
            if (!h10.isEmpty()) {
                ArrayList arrayList = new ArrayList(h10.size());
                for (NotificationChannel yVar : h10) {
                    arrayList.add(new y(yVar));
                }
                return arrayList;
            }
        }
        return Collections.emptyList();
    }

    public void j(int i10, @NonNull Notification notification) {
        k((String) null, i10, notification);
    }

    public void k(@Nullable String str, int i10, @NonNull Notification notification) {
        if (m(notification)) {
            l(new a(this.f4304a.getPackageName(), i10, str, notification));
            this.f4305b.cancel(str, i10);
            return;
        }
        this.f4305b.notify(str, i10, notification);
    }
}
