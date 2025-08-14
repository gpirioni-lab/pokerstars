package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.h;
import androidx.work.impl.e;
import androidx.work.impl.e0;
import androidx.work.p;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import o3.c;
import o3.d;
import r3.l;
import r3.u;

public class b implements c, e {

    /* renamed from: k  reason: collision with root package name */
    static final String f7523k = p.i("SystemFgDispatcher");

    /* renamed from: a  reason: collision with root package name */
    private Context f7524a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public e0 f7525b;

    /* renamed from: c  reason: collision with root package name */
    private final t3.c f7526c;

    /* renamed from: d  reason: collision with root package name */
    final Object f7527d = new Object();

    /* renamed from: e  reason: collision with root package name */
    l f7528e;

    /* renamed from: f  reason: collision with root package name */
    final Map<l, h> f7529f;

    /* renamed from: g  reason: collision with root package name */
    final Map<l, androidx.work.impl.model.a> f7530g;

    /* renamed from: h  reason: collision with root package name */
    final Set<androidx.work.impl.model.a> f7531h;

    /* renamed from: i  reason: collision with root package name */
    final d f7532i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private C0111b f7533j;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7534a;

        a(String str) {
            this.f7534a = str;
        }

        public void run() {
            androidx.work.impl.model.a h10 = b.this.f7525b.o().h(this.f7534a);
            if (h10 != null && h10.h()) {
                synchronized (b.this.f7527d) {
                    b.this.f7530g.put(u.a(h10), h10);
                    b.this.f7531h.add(h10);
                    b bVar = b.this;
                    bVar.f7532i.a(bVar.f7531h);
                }
            }
        }
    }

    /* renamed from: androidx.work.impl.foreground.b$b  reason: collision with other inner class name */
    interface C0111b {
        void a(int i10, @NonNull Notification notification);

        void c(int i10, int i11, @NonNull Notification notification);

        void d(int i10);

        void stop();
    }

    b(@NonNull Context context) {
        this.f7524a = context;
        e0 m10 = e0.m(context);
        this.f7525b = m10;
        this.f7526c = m10.s();
        this.f7528e = null;
        this.f7529f = new LinkedHashMap();
        this.f7531h = new HashSet();
        this.f7530g = new HashMap();
        this.f7532i = new o3.e(this.f7525b.q(), (c) this);
        this.f7525b.o().g(this);
    }

    @NonNull
    public static Intent c(@NonNull Context context, @NonNull l lVar, @NonNull h hVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", hVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hVar.a());
        intent.putExtra("KEY_NOTIFICATION", hVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", lVar.b());
        intent.putExtra("KEY_GENERATION", lVar.a());
        return intent;
    }

    @NonNull
    public static Intent e(@NonNull Context context, @NonNull l lVar, @NonNull h hVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", lVar.b());
        intent.putExtra("KEY_GENERATION", lVar.a());
        intent.putExtra("KEY_NOTIFICATION_ID", hVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hVar.a());
        intent.putExtra("KEY_NOTIFICATION", hVar.b());
        return intent;
    }

    @NonNull
    public static Intent g(@NonNull Context context) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(@NonNull Intent intent) {
        p e10 = p.e();
        String str = f7523k;
        e10.f(str, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
            this.f7525b.h(UUID.fromString(stringExtra));
        }
    }

    private void i(@NonNull Intent intent) {
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        l lVar = new l(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        p e10 = p.e();
        String str = f7523k;
        e10.a(str, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification != null && this.f7533j != null) {
            this.f7529f.put(lVar, new h(intExtra, notification, intExtra2));
            if (this.f7528e == null) {
                this.f7528e = lVar;
                this.f7533j.c(intExtra, intExtra2, notification);
                return;
            }
            this.f7533j.a(intExtra, notification);
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                for (Map.Entry<l, h> value : this.f7529f.entrySet()) {
                    i10 |= ((h) value.getValue()).a();
                }
                h hVar = this.f7529f.get(this.f7528e);
                if (hVar != null) {
                    this.f7533j.c(hVar.c(), i10, hVar.b());
                }
            }
        }
    }

    private void j(@NonNull Intent intent) {
        p e10 = p.e();
        String str = f7523k;
        e10.f(str, "Started foreground service " + intent);
        this.f7526c.c(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    public void b(@NonNull List<androidx.work.impl.model.a> list) {
        if (!list.isEmpty()) {
            for (androidx.work.impl.model.a next : list) {
                String str = next.f7609a;
                p e10 = p.e();
                String str2 = f7523k;
                e10.a(str2, "Constraints unmet for WorkSpec " + str);
                this.f7525b.z(u.a(next));
            }
        }
    }

    public void d(@NonNull l lVar, boolean z10) {
        boolean z11;
        Map.Entry entry;
        synchronized (this.f7527d) {
            androidx.work.impl.model.a remove = this.f7530g.remove(lVar);
            if (remove != null) {
                z11 = this.f7531h.remove(remove);
            } else {
                z11 = false;
            }
            if (z11) {
                this.f7532i.a(this.f7531h);
            }
        }
        h remove2 = this.f7529f.remove(lVar);
        if (lVar.equals(this.f7528e) && this.f7529f.size() > 0) {
            Iterator it = this.f7529f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            }
            this.f7528e = (l) entry.getKey();
            if (this.f7533j != null) {
                h hVar = (h) entry.getValue();
                this.f7533j.c(hVar.c(), hVar.a(), hVar.b());
                this.f7533j.d(hVar.c());
            }
        }
        C0111b bVar = this.f7533j;
        if (remove2 != null && bVar != null) {
            p e10 = p.e();
            String str = f7523k;
            e10.a(str, "Removing Notification (id: " + remove2.c() + ", workSpecId: " + lVar + ", notificationType: " + remove2.a());
            bVar.d(remove2.c());
        }
    }

    public void f(@NonNull List<androidx.work.impl.model.a> list) {
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull Intent intent) {
        p.e().f(f7523k, "Stopping foreground service");
        C0111b bVar = this.f7533j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    /* access modifiers changed from: package-private */
    public void l() {
        this.f7533j = null;
        synchronized (this.f7527d) {
            this.f7532i.reset();
        }
        this.f7525b.o().n(this);
    }

    /* access modifiers changed from: package-private */
    public void m(@NonNull Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    /* access modifiers changed from: package-private */
    public void n(@NonNull C0111b bVar) {
        if (this.f7533j != null) {
            p.e().c(f7523k, "A callback already exists.");
        } else {
            this.f7533j = bVar;
        }
    }
}
