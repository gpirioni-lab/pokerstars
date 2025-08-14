package com.sumsub.sentry.android;

import android.content.Context;
import android.content.pm.PackageManager;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.sumsub.log.c;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0004BE\b\u0000\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sentry/android/h;", "", "", "d", "a", "c", "b", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/sumsub/sentry/android/a;", "Lcom/sumsub/sentry/android/a;", "buildInfoProvider", "", "", "[Ljava/lang/String;", "rootFiles", "rootPackages", "Ljava/lang/Runtime;", "e", "Ljava/lang/Runtime;", "runtime", "()Z", "isDeviceRooted", "<init>", "(Landroid/content/Context;Lcom/sumsub/sentry/android/a;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Runtime;)V", "f", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f32766f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private static final Charset f32767g = Charset.forName(WebComponentsConstants.UTF_8);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f32768a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f32769b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String[] f32770c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String[] f32771d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Runtime f32772e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/sumsub/sentry/android/h$a;", "", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "UTF_8", "Ljava/nio/charset/Charset;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public h(@NotNull Context context, @NotNull a aVar, @NotNull String[] strArr, @NotNull String[] strArr2, @NotNull Runtime runtime) {
        this.f32768a = context;
        this.f32769b = aVar;
        this.f32770c = strArr;
        this.f32771d = strArr2;
        this.f32772e = runtime;
    }

    private final boolean a() {
        String[] strArr = this.f32770c;
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            try {
                if (new File(str).exists()) {
                    return true;
                }
                i10++;
            } catch (RuntimeException e10) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = c.a(this);
                s0 s0Var = s0.f39155a;
                aVar.e(a10, String.format("Error when trying to check if root file %s exists.", Arrays.copyOf(new Object[]{str}, 1)), e10);
            }
        }
        return false;
    }

    private final boolean b() {
        PackageManager packageManager = this.f32768a.getPackageManager();
        if (packageManager != null) {
            String[] strArr = this.f32771d;
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                try {
                    packageManager.getPackageInfo(strArr[i10], 0);
                    return true;
                } catch (PackageManager.NameNotFoundException unused) {
                    i10++;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0032, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        al.c.a(r3, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0036, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004b, code lost:
        if (r0 != null) goto L_0x0059;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean c() {
        /*
            r8 = this;
            java.lang.String r0 = "/system/xbin/which"
            java.lang.String r1 = "su"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            r1 = 0
            r2 = 0
            java.lang.Runtime r3 = r8.f32772e     // Catch:{ IOException -> 0x0055, all -> 0x003c }
            java.lang.Process r0 = r3.exec(r0)     // Catch:{ IOException -> 0x0055, all -> 0x003c }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            java.io.InputStream r5 = r0.getInputStream()     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            java.nio.charset.Charset r6 = f32767g     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            r4.<init>(r5, r6)     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            r3.<init>(r4)     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            java.lang.String r4 = r3.readLine()     // Catch:{ all -> 0x0030 }
            if (r4 == 0) goto L_0x0028
            r4 = 1
            goto L_0x0029
        L_0x0028:
            r4 = 0
        L_0x0029:
            al.c.a(r3, r2)     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            r0.destroy()
            return r4
        L_0x0030:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0032 }
        L_0x0032:
            r4 = move-exception
            al.c.a(r3, r2)     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            throw r4     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
        L_0x0037:
            r2 = move-exception
            goto L_0x0040
        L_0x0039:
            r2 = r0
            goto L_0x0056
        L_0x003c:
            r0 = move-exception
            r7 = r2
            r2 = r0
            r0 = r7
        L_0x0040:
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x004e }
            java.lang.String r4 = com.sumsub.log.c.a(r8)     // Catch:{ all -> 0x004e }
            java.lang.String r5 = "Error when trying to check if SU exists."
            r3.e(r4, r5, r2)     // Catch:{ all -> 0x004e }
            if (r0 == 0) goto L_0x005c
            goto L_0x0059
        L_0x004e:
            r1 = move-exception
            if (r0 == 0) goto L_0x0054
            r0.destroy()
        L_0x0054:
            throw r1
        L_0x0055:
        L_0x0056:
            if (r2 == 0) goto L_0x005c
            r0 = r2
        L_0x0059:
            r0.destroy()
        L_0x005c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.android.h.c():boolean");
    }

    private final boolean d() {
        String a10 = this.f32769b.a();
        if (a10 == null || !s.W(a10, "test-keys", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        return d() || a() || c() || b();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ h(android.content.Context r15, com.sumsub.sentry.android.a r16, java.lang.String[] r17, java.lang.String[] r18, java.lang.Runtime r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r14 = this;
            r0 = r20 & 2
            if (r0 == 0) goto L_0x000a
            com.sumsub.sentry.android.a r0 = new com.sumsub.sentry.android.a
            r0.<init>()
            goto L_0x000c
        L_0x000a:
            r0 = r16
        L_0x000c:
            r1 = r20 & 4
            if (r1 == 0) goto L_0x002d
            java.lang.String r2 = "/system/app/Superuser.apk"
            java.lang.String r3 = "/sbin/su"
            java.lang.String r4 = "/system/bin/su"
            java.lang.String r5 = "/system/xbin/su"
            java.lang.String r6 = "/data/local/xbin/su"
            java.lang.String r7 = "/data/local/bin/su"
            java.lang.String r8 = "/system/sd/xbin/su"
            java.lang.String r9 = "/system/bin/failsafe/su"
            java.lang.String r10 = "/data/local/su"
            java.lang.String r11 = "/su/bin/su"
            java.lang.String r12 = "/su/bin"
            java.lang.String r13 = "/system/xbin/daemonsu"
            java.lang.String[] r1 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            goto L_0x002f
        L_0x002d:
            r1 = r17
        L_0x002f:
            r2 = r20 & 8
            if (r2 == 0) goto L_0x0044
            java.lang.String r3 = "com.devadvance.rootcloak"
            java.lang.String r4 = "com.devadvance.rootcloakplus"
            java.lang.String r5 = "com.koushikdutta.superuser"
            java.lang.String r6 = "com.thirdparty.superuser"
            java.lang.String r7 = "eu.chainfire.supersu"
            java.lang.String r8 = "com.noshufou.android.su"
            java.lang.String[] r2 = new java.lang.String[]{r3, r4, r5, r6, r7, r8}
            goto L_0x0046
        L_0x0044:
            r2 = r18
        L_0x0046:
            r3 = r20 & 16
            if (r3 == 0) goto L_0x004f
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            goto L_0x0051
        L_0x004f:
            r3 = r19
        L_0x0051:
            r16 = r14
            r17 = r15
            r18 = r0
            r19 = r1
            r20 = r2
            r21 = r3
            r16.<init>(r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.android.h.<init>(android.content.Context, com.sumsub.sentry.android.a, java.lang.String[], java.lang.String[], java.lang.Runtime, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
