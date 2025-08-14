package com.sumsub.sentry.android;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.sumsub.sentry.Device;
import com.sumsub.sentry.android.ConnectivityChecker;
import com.sumsub.sentry.e;
import com.sumsub.sentry.h;
import com.sumsub.sentry.k0;
import com.sumsub.sentry.m0;
import com.sumsub.sentry.q;
import com.sumsub.sentry.q0;
import com.sumsub.sentry.u;
import com.sumsub.sentry.z;
import java.io.File;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 `2\u00020\u0001:\u0001\fB1\b\u0007\u0012\u0006\u0010*\u001a\u00020'\u0012\b\b\u0002\u0010-\u001a\u00020+\u0012\b\b\u0002\u00100\u001a\u00020.\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bb\u0010cJ\u0018\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0019\u0010\f\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\f\u0010\u001aJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\r\u0010\u001cJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\n\u0010\u001aJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u000b\u0010\u001fJ\u0010\u0010\r\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010\n\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010\f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0016\u0010\u001fJ\u0014\u0010\n\u001a\u0004\u0018\u00010\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\t\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0003J\b\u0010\"\u001a\u00020%H\u0002J\u0016\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016R\u0017\u0010*\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b\t\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u00101R-\u00106\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002038\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b\u000b\u00105R\u0014\u00107\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u00101R\u0014\u00108\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u00101R\u0014\u0010;\u001a\u00020\u00038BX\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8BX\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0016\u0010B\u001a\u0004\u0018\u00010@8BX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010AR\u0016\u0010F\u001a\u0004\u0018\u00010C8BX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00178BX\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010GR\u0016\u0010I\u001a\u0004\u0018\u00010\u00038BX\u0004¢\u0006\u0006\u001a\u0004\bH\u0010:R\u0016\u0010M\u001a\u0004\u0018\u00010J8BX\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001e\u0010Q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010N8BX\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020\u001b8BX\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0016\u0010X\u001a\u0004\u0018\u00010U8BX\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8BX\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0016\u0010^\u001a\u0004\u0018\u00010\u00038BX\u0004¢\u0006\u0006\u001a\u0004\b]\u0010:R\u0016\u0010_\u001a\u0004\u0018\u00010\u00038BX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010:R\u0016\u0010a\u001a\u0004\u0018\u00010\u00038BX\u0004¢\u0006\u0006\u001a\u0004\b`\u0010:¨\u0006d"}, d2 = {"Lcom/sumsub/sentry/android/c;", "Lcom/sumsub/sentry/h;", "", "", "", "u", "Lcom/sumsub/sentry/u;", "event", "", "d", "b", "e", "a", "c", "Lcom/sumsub/sentry/z;", "Lcom/sumsub/sentry/a;", "app", "versionCode", "Lcom/sumsub/sentry/Device;", "device", "", "o", "g", "Landroid/content/Intent;", "batteryIntent", "", "(Landroid/content/Intent;)Ljava/lang/Float;", "", "(Landroid/content/Intent;)Ljava/lang/Boolean;", "Landroid/os/StatFs;", "stat", "(Landroid/os/StatFs;)Ljava/lang/Long;", "Ljava/io/File;", "internalStorage", "f", "Landroid/content/pm/PackageInfo;", "packageInfo", "Lcom/sumsub/sentry/q0;", "r", "Landroid/content/Context;", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "Lcom/sumsub/sentry/android/a;", "Lcom/sumsub/sentry/android/a;", "buildInfoProvider", "Lcom/sumsub/sentry/android/h;", "Lcom/sumsub/sentry/android/h;", "rootChecker", "Ljava/lang/String;", "applicantId", "Ljava/util/concurrent/Future;", "Ljava/util/concurrent/Future;", "()Ljava/util/concurrent/Future;", "contextData", "abi", "abi2", "i", "()Ljava/lang/String;", "deviceName", "Ljava/util/TimeZone;", "s", "()Ljava/util/TimeZone;", "timeZone", "Ljava/util/Date;", "()Ljava/util/Date;", "bootTime", "Landroid/app/ActivityManager$MemoryInfo;", "n", "()Landroid/app/ActivityManager$MemoryInfo;", "memInfo", "()Landroid/content/Intent;", "l", "family", "Lcom/sumsub/sentry/Device$DeviceOrientation;", "q", "()Lcom/sumsub/sentry/Device$DeviceOrientation;", "orientation", "", "k", "()[Ljava/io/File;", "externalFilesDirs", "t", "()Z", "isExternalStorageMounted", "Landroid/util/DisplayMetrics;", "j", "()Landroid/util/DisplayMetrics;", "displayMetrics", "Lcom/sumsub/sentry/q;", "p", "()Lcom/sumsub/sentry/q;", "operatingSystem", "m", "kernelVersion", "applicationName", "h", "deviceId", "<init>", "(Landroid/content/Context;Lcom/sumsub/sentry/android/a;Lcom/sumsub/sentry/android/h;Ljava/lang/String;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements h {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f32746h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f32747i = "rooted";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f32748j = "kernelVersion";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f32749k = "emulator";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f32750l = "sideLoaded";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f32751a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f32752b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final h f32753c;

    /* renamed from: d  reason: collision with root package name */
    private final String f32754d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Future<Map<String, Object>> f32755e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f32756f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f32757g;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/android/c$a;", "", "", "EMULATOR", "Ljava/lang/String;", "KERNEL_VERSION", "ROOTED", "SIDE_LOADED", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f32758a;

        static {
            int[] iArr = new int[ConnectivityChecker.Status.values().length];
            iArr[ConnectivityChecker.Status.NOT_CONNECTED.ordinal()] = 1;
            iArr[ConnectivityChecker.Status.CONNECTED.ordinal()] = 2;
            f32758a = iArr;
        }
    }

    public c(@NotNull Context context) {
        this(context, (a) null, (h) null, (String) null, 14, (DefaultConstructorMarker) null);
    }

    public c(@NotNull Context context, @NotNull a aVar) {
        this(context, aVar, (h) null, (String) null, 12, (DefaultConstructorMarker) null);
    }

    public c(@NotNull Context context, @NotNull a aVar, @NotNull h hVar) {
        this(context, aVar, hVar, (String) null, 8, (DefaultConstructorMarker) null);
    }

    public c(@NotNull Context context, @NotNull a aVar, @NotNull h hVar, String str) {
        this.f32751a = context;
        this.f32752b = aVar;
        this.f32753c = hVar;
        this.f32754d = str;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f32755e = newSingleThreadExecutor.submit(new yg.a(this));
        newSingleThreadExecutor.shutdown();
        this.f32756f = Build.CPU_ABI;
        this.f32757g = Build.CPU_ABI2;
    }

    /* access modifiers changed from: private */
    public static final Map a(c cVar) {
        return cVar.u();
    }

    private final void b(u uVar) {
        q0 z10 = uVar.z();
        if (z10 == null) {
            uVar.a(f());
        } else if (z10.c() == null) {
            String str = this.f32754d;
            if (str == null) {
                str = h();
            }
            z10.a(str);
        }
    }

    private final void c(u uVar) {
        com.sumsub.sentry.a a10 = uVar.d().a();
        if (a10 == null) {
            a10 = new com.sumsub.sentry.a((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, 127, (DefaultConstructorMarker) null);
        }
        a(a10);
        a(uVar, a10);
        uVar.d().a(a10);
    }

    private final Long f(StatFs statFs) {
        try {
            return Long.valueOf(a(statFs) * c(statFs));
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting unused external storage amount.", th2);
            return null;
        }
    }

    private final Device g() {
        Device device = r2;
        Device device2 = new Device(i(), Build.MANUFACTURER, Build.BRAND, l(), Build.MODEL, Build.ID, (String[]) null, (Float) null, (Boolean) null, (Boolean) null, q(), (Boolean) null, (Long) null, (Long) null, (Long) null, (Boolean) null, (Long) null, (Long) null, (Long) null, (Long) null, (Integer) null, (Integer) null, (Float) null, (Integer) null, (Date) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Float) null, 2147482560, (DefaultConstructorMarker) null);
        Device device3 = device;
        a(device3);
        b(device3);
        try {
            Object obj = this.f32755e.get().get(f32749k);
            if (obj != null) {
                device3.d((Boolean) obj);
            }
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting emulator.", th2);
        }
        DisplayMetrics j10 = j();
        if (j10 != null) {
            device3.c(Integer.valueOf(j10.widthPixels));
            device3.b(Integer.valueOf(j10.heightPixels));
            device3.c(Float.valueOf(j10.density));
            device3.a(Integer.valueOf(j10.densityDpi));
        }
        device3.a(c());
        device3.e(s().getID());
        if (device3.w() == null) {
            device3.b(h());
        }
        Locale locale = Locale.getDefault();
        if (device3.y() == null) {
            device3.c(locale.getLanguage());
        }
        if (device3.A() == null) {
            device3.d(locale.toString());
        }
        return device3;
    }

    private final String h() {
        try {
            return e.f32760a.a(this.f32751a);
        } catch (Throwable unused) {
            return null;
        }
    }

    private final String i() {
        String string = Settings.Global.getString(this.f32751a.getContentResolver(), "device_name");
        return string == null ? mpsrvConstants.PYRStatusUnknown : string;
    }

    private final DisplayMetrics j() {
        try {
            return this.f32751a.getResources().getDisplayMetrics();
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting DisplayMetrics.", th2);
            return null;
        }
    }

    private final File[] k() {
        return this.f32751a.getExternalFilesDirs((String) null);
    }

    private final String l() {
        try {
            return ((String[]) new Regex(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX).i(Build.MODEL, 0).toArray(new String[0]))[0];
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting device family.", th2);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        al.c.a(r2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002d, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String m() {
        /*
            r5 = this;
            java.lang.String r0 = "os.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.io.File r1 = new java.io.File
            java.lang.String r2 = "/proc/version"
            r1.<init>(r2)
            boolean r2 = r1.canRead()
            if (r2 != 0) goto L_0x0014
            return r0
        L_0x0014:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ IOException -> 0x002e }
            java.io.FileReader r3 = new java.io.FileReader     // Catch:{ IOException -> 0x002e }
            r3.<init>(r1)     // Catch:{ IOException -> 0x002e }
            r2.<init>(r3)     // Catch:{ IOException -> 0x002e }
            r1 = 0
            java.lang.String r3 = r2.readLine()     // Catch:{ all -> 0x0027 }
            al.c.a(r2, r1)     // Catch:{ IOException -> 0x002e }
            return r3
        L_0x0027:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r3 = move-exception
            al.c.a(r2, r1)     // Catch:{ IOException -> 0x002e }
            throw r3     // Catch:{ IOException -> 0x002e }
        L_0x002e:
            r1 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r5)
            java.lang.String r4 = "Exception while attempting to read kernel information"
            r2.e(r3, r4, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.android.c.m():java.lang.String");
    }

    private final ActivityManager.MemoryInfo n() {
        ActivityManager activityManager;
        try {
            Object systemService = this.f32751a.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            } else {
                activityManager = null;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Error getting MemoryInfo.", (Throwable) null, 4, (Object) null);
            return null;
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting MemoryInfo.", th2);
        }
    }

    private final long o() {
        return Runtime.getRuntime().totalMemory();
    }

    private final q p() {
        String str;
        q qVar = new q((String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, 63, (DefaultConstructorMarker) null);
        qVar.c("Android");
        qVar.e(Build.VERSION.RELEASE);
        qVar.a(Build.DISPLAY);
        try {
            Object obj = this.f32755e.get().get(f32748j);
            Boolean bool = null;
            if (obj != null) {
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                qVar.b(str);
            }
            Object obj2 = this.f32755e.get().get(f32747i);
            if (obj2 != null) {
                if (obj2 instanceof Boolean) {
                    bool = (Boolean) obj2;
                }
                qVar.a(bool);
            }
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting OperatingSystem.", th2);
        }
        return qVar;
    }

    private final Device.DeviceOrientation q() {
        Device.DeviceOrientation deviceOrientation;
        Throwable th2;
        try {
            deviceOrientation = d.f32759a.a(this.f32751a.getResources().getConfiguration().orientation);
            if (deviceOrientation == null) {
                try {
                    wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", (Throwable) null, 4, (Object) null);
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting device orientation.", th2);
                    return deviceOrientation;
                }
            }
        } catch (Throwable th4) {
            Throwable th5 = th4;
            deviceOrientation = null;
            th2 = th5;
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting device orientation.", th2);
            return deviceOrientation;
        }
        return deviceOrientation;
    }

    private final Map<String, String> r() {
        try {
            PackageInfo a10 = b.f32745a.a(this.f32751a);
            PackageManager packageManager = this.f32751a.getPackageManager();
            if (a10 == null || packageManager == null) {
                return null;
            }
            String installerPackageName = packageManager.getInstallerPackageName(a10.packageName);
            HashMap hashMap = new HashMap();
            if (installerPackageName != null) {
                hashMap.put("isSideLoaded", mpsrvConstants.PYRC2LFalse);
                hashMap.put("installerStore", installerPackageName);
            } else {
                hashMap.put("isSideLoaded", mpsrvConstants.PYRC2LTrue);
            }
            return hashMap;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private final TimeZone s() {
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList a10 = this.f32751a.getResources().getConfiguration().getLocales();
            if (!a10.isEmpty()) {
                return Calendar.getInstance(a10.get(0)).getTimeZone();
            }
        }
        return Calendar.getInstance().getTimeZone();
    }

    private final boolean t() {
        String externalStorageState = Environment.getExternalStorageState();
        if ((Intrinsics.a("mounted", externalStorageState) || Intrinsics.a("mounted_ro", externalStorageState)) && !Environment.isExternalStorageEmulated()) {
            return true;
        }
        return false;
    }

    private final Map<String, Object> u() {
        HashMap hashMap = new HashMap();
        hashMap.put(f32747i, Boolean.valueOf(this.f32753c.e()));
        String m10 = m();
        if (m10 != null) {
            hashMap.put(f32748j, m10);
        }
        hashMap.put(f32749k, Boolean.valueOf(this.f32752b.f()));
        Map<String, String> r10 = r();
        if (r10 != null) {
            hashMap.put(f32750l, r10);
        }
        return hashMap;
    }

    @NotNull
    public final Context d() {
        return this.f32751a;
    }

    @NotNull
    public final Future<Map<String, Object>> e() {
        return this.f32755e;
    }

    private final void d(u uVar) {
        b(uVar);
        e(uVar);
        a(uVar);
        f(uVar);
    }

    private final void e(u uVar) {
        if (uVar.d().c() == null) {
            uVar.d().a(g());
        }
    }

    @NotNull
    public z a(@NotNull z zVar) {
        c((u) zVar);
        b(zVar);
        d((u) zVar);
        return zVar;
    }

    private final Long e(StatFs statFs) {
        try {
            return Long.valueOf(b(statFs) * c(statFs));
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting total internal storage amount.", th2);
            return null;
        }
    }

    private final void a(u uVar) {
        String str;
        q g10 = uVar.d().g();
        uVar.d().a(p());
        if (g10 != null) {
            String e10 = g10.e();
            if (e10 != null) {
                if (!(e10.length() == 0)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("os_");
                    int length = e10.length() - 1;
                    int i10 = 0;
                    boolean z10 = false;
                    while (i10 <= length) {
                        boolean z11 = Intrinsics.b(e10.charAt(!z10 ? i10 : length), 32) <= 0;
                        if (!z10) {
                            if (!z11) {
                                z10 = true;
                            } else {
                                i10++;
                            }
                        } else if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    sb2.append(e10.subSequence(i10, length + 1).toString().toLowerCase(Locale.ROOT));
                    str = sb2.toString();
                    uVar.d().put(str, g10);
                }
            }
            str = "os_1";
            uVar.d().put(str, g10);
        }
    }

    private final void b(z zVar) {
        m0<k0> Q = zVar.Q();
        if (Q != null) {
            for (k0 next : Q.a()) {
                if (next.c() == null) {
                    next.a(Boolean.valueOf(f.f32764a.a(next)));
                }
            }
        }
    }

    private final q0 f() {
        String str = this.f32754d;
        if (str == null) {
            str = h();
        }
        return new q0(str, (String) null, (String) null, (String) null, 14, (DefaultConstructorMarker) null);
    }

    private final Date c() {
        try {
            return e.f32803a.a(Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        } catch (IllegalArgumentException e10) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting the device's boot time.", e10);
            return null;
        }
    }

    private final Long d(StatFs statFs) {
        try {
            return Long.valueOf(b(statFs) * c(statFs));
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting total external storage amount.", th2);
            return null;
        }
    }

    private final void f(u uVar) {
        try {
            Object obj = this.f32755e.get().get(f32750l);
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    Map<String, String> u10 = uVar.u();
                    if (u10 != null) {
                        u10.put(str, str2);
                    }
                }
            }
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting side loaded info.", th2);
        }
    }

    private final Boolean c(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z10 = true;
            if (intExtra != 1) {
                if (intExtra != 2) {
                    z10 = false;
                }
            }
            return Boolean.valueOf(z10);
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting device charging state.", th2);
            return null;
        }
    }

    private final void b(Device device) {
        Boolean bool;
        Intent b10 = b();
        if (b10 != null) {
            device.a(a(b10));
            device.a(c(b10));
            device.b(b(b10));
        }
        ConnectivityChecker connectivityChecker = ConnectivityChecker.f32744a;
        int i10 = b.f32758a[connectivityChecker.a(this.f32751a).ordinal()];
        if (i10 == 1) {
            bool = Boolean.FALSE;
        } else if (i10 != 2) {
            bool = null;
        } else {
            bool = Boolean.TRUE;
        }
        device.c(bool);
        ActivityManager.MemoryInfo n10 = n();
        if (n10 != null) {
            device.e(Long.valueOf(o()));
            device.c(Long.valueOf(n10.availMem));
            device.b(Boolean.valueOf(n10.lowMemory));
        }
        File externalFilesDir = this.f32751a.getExternalFilesDir((String) null);
        if (externalFilesDir != null) {
            StatFs statFs = new StatFs(externalFilesDir.getPath());
            device.f(e(statFs));
            device.d(g(statFs));
        }
        StatFs b11 = b(externalFilesDir);
        if (b11 != null) {
            device.b(d(b11));
            device.a(f(b11));
        }
        if (device.k() == null) {
            device.a(connectivityChecker.a(this.f32751a, this.f32752b));
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(android.content.Context r9, com.sumsub.sentry.android.a r10, com.sumsub.sentry.android.h r11, java.lang.String r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r8 = this;
            r14 = r13 & 2
            if (r14 == 0) goto L_0x0009
            com.sumsub.sentry.android.a r10 = new com.sumsub.sentry.android.a
            r10.<init>()
        L_0x0009:
            r14 = r13 & 4
            if (r14 == 0) goto L_0x001b
            com.sumsub.sentry.android.h r11 = new com.sumsub.sentry.android.h
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 28
            r7 = 0
            r0 = r11
            r1 = r9
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
        L_0x001b:
            r13 = r13 & 8
            if (r13 == 0) goto L_0x0020
            r12 = 0
        L_0x0020:
            r8.<init>(r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.android.c.<init>(android.content.Context, com.sumsub.sentry.android.a, com.sumsub.sentry.android.h, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private final long c(StatFs statFs) {
        return statFs.getBlockSizeLong();
    }

    private final void a(u uVar, com.sumsub.sentry.a aVar) {
        b bVar = b.f32745a;
        PackageInfo a10 = bVar.a(this.f32751a, 4096);
        if (a10 != null) {
            a(uVar, bVar.a(a10));
            a(aVar, a10);
        }
    }

    private final void a(u uVar, String str) {
        if (uVar.f() == null) {
            uVar.b(str);
        }
    }

    private final void a(com.sumsub.sentry.a aVar) {
        aVar.c(a());
    }

    private final void a(Device device) {
        device.a(new String[]{this.f32756f, this.f32757g});
    }

    private final Float a(Intent intent) {
        try {
            int intExtra = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1) {
                if (intExtra2 != -1) {
                    return Float.valueOf((((float) intExtra) / ((float) intExtra2)) * 100.0f);
                }
            }
            return null;
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting device battery level.", th2);
            return null;
        }
    }

    private final Long g(StatFs statFs) {
        try {
            return Long.valueOf(a(statFs) * c(statFs));
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting unused internal storage amount.", th2);
            return null;
        }
    }

    private final Intent b() {
        return this.f32751a.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    private final long a(StatFs statFs) {
        return statFs.getAvailableBlocksLong();
    }

    private final Float b(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(((float) intExtra) / ((float) 10));
            }
            return null;
        } catch (Throwable th2) {
            com.sumsub.log.a.f32454a.e(com.sumsub.log.c.a(this), "Error getting battery temperature.", th2);
            return null;
        }
    }

    private final File a(File file) {
        File[] k10 = k();
        if (k10 != null) {
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            Iterator a10 = kotlin.jvm.internal.c.a(k10);
            while (a10.hasNext()) {
                File file2 = (File) a10.next();
                if (file2 != null) {
                    if (absolutePath != null) {
                        if (!(absolutePath.length() == 0) && s.W(file2.getAbsolutePath(), absolutePath, false, 2, (Object) null)) {
                        }
                    }
                    return file2;
                }
            }
        } else {
            wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Not possible to read getExternalFilesDirs", (Throwable) null, 4, (Object) null);
        }
        return null;
    }

    private final long b(StatFs statFs) {
        return statFs.getBlockCountLong();
    }

    private final StatFs b(File file) {
        if (!t()) {
            File a10 = a(file);
            if (a10 != null) {
                return new StatFs(a10.getPath());
            }
            wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "Not possible to read external files directory", (Throwable) null, 4, (Object) null);
            return null;
        }
        wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "External storage is not mounted or emulated.", (Throwable) null, 4, (Object) null);
        return null;
    }

    @SuppressLint({"NewApi"})
    private final void a(com.sumsub.sentry.a aVar, PackageInfo packageInfo) {
        aVar.b(packageInfo.packageName);
        aVar.d(packageInfo.versionName);
        aVar.a(b.f32745a.a(packageInfo));
        if (this.f32752b.d() >= 16) {
            HashMap hashMap = new HashMap();
            String[] strArr = packageInfo.requestedPermissions;
            int[] iArr = packageInfo.requestedPermissionsFlags;
            if (strArr != null) {
                if ((!(strArr.length == 0)) && iArr != null && iArr.length > 0) {
                    int length = strArr.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        String str = strArr[i10];
                        hashMap.put(str.substring(s.p0(str, '.', 0, false, 6, (Object) null) + 1), (iArr[i10] & 2) == 2 ? "granted" : "not_granted");
                    }
                }
            }
            aVar.a((Map<String, String>) hashMap);
        }
    }

    private final String a() {
        try {
            ApplicationInfo applicationInfo = this.f32751a.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 != 0) {
                return this.f32751a.getString(i10);
            }
            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
            if (charSequence != null) {
                return charSequence.toString();
            }
            return this.f32751a.getPackageManager().getApplicationLabel(applicationInfo).toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
