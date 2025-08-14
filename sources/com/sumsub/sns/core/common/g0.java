package com.sumsub.sns.core.common;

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

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0001\u0004B;\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/sumsub/sns/core/common/g0;", "", "", "d", "a", "c", "b", "Landroid/content/Context;", "Landroid/content/Context;", "e", "()Landroid/content/Context;", "context", "Lcom/sumsub/sns/core/common/f;", "Lcom/sumsub/sns/core/common/f;", "buildInfoProvider", "", "", "[Ljava/lang/String;", "rootFiles", "rootPackages", "Ljava/lang/Runtime;", "Ljava/lang/Runtime;", "runtime", "f", "()Z", "isDeviceRooted", "<init>", "(Landroid/content/Context;Lcom/sumsub/sns/core/common/f;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Runtime;)V", "(Landroid/content/Context;Lcom/sumsub/sns/core/common/f;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class g0 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f33463f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private static final Charset f33464g = Charset.forName(WebComponentsConstants.UTF_8);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f33465a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f33466b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String[] f33467c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String[] f33468d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Runtime f33469e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/common/g0$a;", "", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "UTF_8", "Ljava/nio/charset/Charset;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public g0(@NotNull Context context, @NotNull f fVar, @NotNull String[] strArr, @NotNull String[] strArr2, @NotNull Runtime runtime) {
        this.f33465a = context;
        this.f33466b = fVar;
        this.f33467c = strArr;
        this.f33468d = strArr2;
        this.f33469e = runtime;
    }

    private final boolean a() {
        String[] strArr = this.f33467c;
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
        PackageManager packageManager = this.f33465a.getPackageManager();
        if (packageManager != null) {
            String[] strArr = this.f33468d;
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
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004a, code lost:
        if (r0 != null) goto L_0x0060;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x004f */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0068  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean c() {
        /*
            r10 = this;
            java.lang.String r0 = "/system/xbin/which"
            java.lang.String r1 = "su"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            r1 = 0
            r2 = 0
            java.lang.Runtime r3 = r10.f33469e     // Catch:{ IOException -> 0x004f, all -> 0x003b }
            java.lang.Process r0 = r3.exec(r0)     // Catch:{ IOException -> 0x004f, all -> 0x003b }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            java.io.InputStream r5 = r0.getInputStream()     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
            java.nio.charset.Charset r6 = f33464g     // Catch:{ IOException -> 0x0039, all -> 0x0037 }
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
            goto L_0x003f
        L_0x0039:
            r2 = r0
            goto L_0x004f
        L_0x003b:
            r0 = move-exception
            r9 = r2
            r2 = r0
            r0 = r9
        L_0x003f:
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x004d }
            java.lang.String r4 = com.sumsub.log.c.a(r10)     // Catch:{ all -> 0x004d }
            java.lang.String r5 = "Error when trying to check if SU exists."
            r3.d(r4, r5, r2)     // Catch:{ all -> 0x004d }
            if (r0 == 0) goto L_0x0063
            goto L_0x0060
        L_0x004d:
            r1 = move-exception
            goto L_0x0066
        L_0x004f:
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = com.sumsub.log.c.a(r10)     // Catch:{ all -> 0x0064 }
            java.lang.String r5 = "SU isn't found on this Device."
            r6 = 0
            r7 = 4
            r8 = 0
            wg.a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0064 }
            if (r2 == 0) goto L_0x0063
            r0 = r2
        L_0x0060:
            r0.destroy()
        L_0x0063:
            return r1
        L_0x0064:
            r1 = move-exception
            r0 = r2
        L_0x0066:
            if (r0 == 0) goto L_0x006b
            r0.destroy()
        L_0x006b:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.g0.c():boolean");
    }

    private final boolean d() {
        String a10 = this.f33466b.a();
        if (a10 == null || !s.W(a10, "test-keys", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        return d() || a() || c() || b();
    }

    public g0(@NotNull Context context, @NotNull f fVar) {
        this(context, fVar, new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"}, new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"}, Runtime.getRuntime());
    }
}
