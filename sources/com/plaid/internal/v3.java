package com.plaid.internal;

import android.content.Context;
import com.plaid.internal.core.crashreporting.internal.models.Breadcrumb;
import com.plaid.internal.core.crashreporting.internal.models.Crash;
import com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions;
import com.plaid.internal.core.crashreporting.internal.models.CrashLogLevel;
import com.plaid.internal.core.crashreporting.internal.models.DebugImage;
import com.plaid.internal.core.crashreporting.internal.models.DebugMetaInterface;
import com.plaid.internal.core.crashreporting.internal.models.ExceptionInterface;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class v3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f23421a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final CrashApiOptions f23422b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final s3 f23423c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final r4 f23424d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final ne<Breadcrumb> f23425e;

    /* renamed from: f  reason: collision with root package name */
    public UUID f23426f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final m f23427g;

    public static final class a extends t implements Function0<SimpleDateFormat> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v3 f23428a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(v3 v3Var) {
            super(0);
            this.f23428a = v3Var;
        }

        public Object invoke() {
            this.f23428a.getClass();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSSZ", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("gmt"));
            return simpleDateFormat;
        }
    }

    public v3(@NotNull Context context, @NotNull CrashApiOptions crashApiOptions, @NotNull s3 s3Var, @NotNull r4 r4Var) {
        this.f23421a = context;
        this.f23422b = crashApiOptions;
        this.f23423c = s3Var;
        this.f23424d = r4Var;
        this.f23425e = new ne<>(50);
        this.f23427g = o.a(new a(this));
    }

    @NotNull
    public final Crash a(@NotNull Throwable th2) {
        UUID randomUUID = UUID.randomUUID();
        this.f23426f = randomUUID;
        String L = r.L(randomUUID.toString(), "-", "", false, 4, (Object) null);
        String format = ((SimpleDateFormat) this.f23427g.getValue()).format(new Date());
        String message = th2.getMessage();
        CrashLogLevel crashLogLevel = CrashLogLevel.ERROR;
        String release = this.f23422b.getRelease();
        String a10 = this.f23423c.a();
        ExceptionInterface exceptionInterface = r1;
        ExceptionInterface exceptionInterface2 = new ExceptionInterface(th2);
        return a(new Crash(L, message, format, crashLogLevel, (String) null, (String) null, (String) null, (String) null, (Map) null, (List) null, (Map) null, release, (String) null, a10, (String) null, (List) null, (String) null, exceptionInterface, a(), 120816, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v3(Context context, CrashApiOptions crashApiOptions, s3 s3Var, r4 r4Var, int i10) {
        this(context, crashApiOptions, s3Var, (i10 & 8) != 0 ? cb.f21610a : null);
    }

    public final DebugMetaInterface a() {
        DebugMetaInterface debugMetaInterface = new DebugMetaInterface();
        String[] strArr = {"uuid will be filled in by CI"};
        int i10 = 0;
        while (i10 < 1) {
            String str = strArr[i10];
            i10++;
            debugMetaInterface.getDebugImages().add(new DebugImage(str, (String) null, 2, (DefaultConstructorMarker) null));
        }
        return debugMetaInterface;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0137  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.plaid.internal.core.crashreporting.internal.models.Crash a(com.plaid.internal.core.crashreporting.internal.models.Crash r14) {
        /*
            r13 = this;
            java.util.List r0 = r14.getBreadcrumbs$crash_reporting_release()
            r0.clear()
            java.util.List r0 = r14.getBreadcrumbs$crash_reporting_release()
            com.plaid.internal.ne<com.plaid.internal.core.crashreporting.internal.models.Breadcrumb> r1 = r13.f23425e
            java.util.List r1 = r1.a()
            r0.addAll(r1)
            java.util.Map r0 = r14.getContexts$crash_reporting_release()
            r0.clear()
            java.util.Map r0 = r14.getContexts$crash_reporting_release()
            com.plaid.internal.core.crashreporting.internal.models.CrashContext r9 = new com.plaid.internal.core.crashreporting.internal.models.CrashContext
            java.util.UUID r3 = r13.f23426f
            android.content.Context r1 = r13.f23421a
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r10 = 0
            android.content.pm.PackageManager r4 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0058 }
            java.lang.String r5 = r1.getPackageName()     // Catch:{ NameNotFoundException -> 0x0058 }
            r6 = 0
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r6)     // Catch:{ NameNotFoundException -> 0x0058 }
            java.lang.String r5 = r4.versionName     // Catch:{ NameNotFoundException -> 0x0058 }
            int r6 = r4.versionCode     // Catch:{ NameNotFoundException -> 0x0055 }
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ NameNotFoundException -> 0x0055 }
            android.content.pm.ApplicationInfo r4 = r4.applicationInfo     // Catch:{ NameNotFoundException -> 0x0053 }
            if (r4 != 0) goto L_0x0046
            r1 = r10
            goto L_0x004e
        L_0x0046:
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0053 }
            java.lang.CharSequence r1 = r4.loadLabel(r1)     // Catch:{ NameNotFoundException -> 0x0053 }
        L_0x004e:
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ NameNotFoundException -> 0x0053 }
            goto L_0x005f
        L_0x0053:
            r1 = move-exception
            goto L_0x005b
        L_0x0055:
            r1 = move-exception
            r6 = r10
            goto L_0x005b
        L_0x0058:
            r1 = move-exception
            r5 = r10
            r6 = r5
        L_0x005b:
            r1.printStackTrace()
            r1 = r10
        L_0x005f:
            java.lang.String r11 = "version"
            if (r5 == 0) goto L_0x0066
            r2.put(r11, r5)
        L_0x0066:
            if (r6 == 0) goto L_0x006d
            java.lang.String r4 = "build"
            r2.put(r4, r6)
        L_0x006d:
            java.lang.String r12 = "name"
            if (r1 == 0) goto L_0x0074
            r2.put(r12, r1)
        L_0x0074:
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L_0x007b
            r2 = r10
        L_0x007b:
            if (r2 != 0) goto L_0x007f
            r6 = r10
            goto L_0x0084
        L_0x007f:
            java.util.Map r1 = kotlin.collections.n0.z(r2)
            r6 = r1
        L_0x0084:
            r7 = 13
            r8 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "app"
            r0.put(r1, r9)
            java.util.Map r0 = r14.getContexts$crash_reporting_release()
            com.plaid.internal.core.crashreporting.internal.models.CrashContext r9 = new com.plaid.internal.core.crashreporting.internal.models.CrashContext
            java.util.UUID r3 = r13.f23426f
            com.plaid.internal.r4 r1 = r13.f23424d
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.lang.String r7 = r1.b()
            java.lang.String r8 = "id"
            r6.put(r8, r7)
            java.lang.String r7 = r1.c()
            java.lang.String r8 = "manufacturer"
            r6.put(r8, r7)
            java.lang.String r7 = r1.e()
            java.lang.String r8 = "model"
            r6.put(r8, r7)
            java.lang.String r7 = r1.h()
            r6.put(r12, r7)
            java.lang.String r7 = r1.a()
            java.lang.String r8 = "type"
            r6.put(r8, r7)
            java.lang.String r1 = r1.d()
            r6.put(r11, r1)
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L_0x00db
            r6 = r10
        L_0x00db:
            if (r6 != 0) goto L_0x00df
            r6 = r10
            goto L_0x00e4
        L_0x00df:
            java.util.Map r1 = kotlin.collections.n0.z(r6)
            r6 = r1
        L_0x00e4:
            r7 = 13
            r8 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "device"
            r0.put(r1, r9)
            java.util.Map r0 = r14.getContexts$crash_reporting_release()
            com.plaid.internal.core.crashreporting.internal.models.CrashContext r9 = new com.plaid.internal.core.crashreporting.internal.models.CrashContext
            r2 = 0
            java.util.UUID r3 = r13.f23426f
            r4 = 0
            r5 = 0
            com.plaid.internal.r4 r1 = r13.f23424d
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.lang.String r7 = r1.f()
            r6.put(r12, r7)
            java.lang.String r7 = r1.d()
            int r1 = r1.g()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            java.lang.String r1 = " ("
            r8.append(r1)
            r8.append(r7)
            r1 = 41
            r8.append(r1)
            java.lang.String r1 = r8.toString()
            r6.put(r11, r1)
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L_0x0134
            r6 = r10
        L_0x0134:
            if (r6 != 0) goto L_0x0137
            goto L_0x013b
        L_0x0137:
            java.util.Map r10 = kotlin.collections.n0.z(r6)
        L_0x013b:
            r6 = r10
            r7 = 13
            r8 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = "os"
            r0.put(r1, r9)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.v3.a(com.plaid.internal.core.crashreporting.internal.models.Crash):com.plaid.internal.core.crashreporting.internal.models.Crash");
    }
}
