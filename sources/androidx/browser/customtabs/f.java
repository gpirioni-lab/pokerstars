package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import androidx.annotation.Nullable;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final Object f1646a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final ICustomTabsService f1647b;

    /* renamed from: c  reason: collision with root package name */
    private final ICustomTabsCallback f1648c;

    /* renamed from: d  reason: collision with root package name */
    private final ComponentName f1649d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final PendingIntent f1650e;

    f(ICustomTabsService iCustomTabsService, ICustomTabsCallback iCustomTabsCallback, ComponentName componentName, @Nullable PendingIntent pendingIntent) {
        this.f1647b = iCustomTabsService;
        this.f1648c = iCustomTabsCallback;
        this.f1649d = componentName;
        this.f1650e = pendingIntent;
    }

    /* access modifiers changed from: package-private */
    public IBinder a() {
        return this.f1648c.asBinder();
    }

    /* access modifiers changed from: package-private */
    public ComponentName b() {
        return this.f1649d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public PendingIntent c() {
        return this.f1650e;
    }
}
