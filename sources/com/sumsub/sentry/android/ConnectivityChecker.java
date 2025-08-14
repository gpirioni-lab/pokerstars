package com.sumsub.sentry.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.sumsub.log.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wg.a;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sentry/android/ConnectivityChecker;", "", "Landroid/content/Context;", "context", "Landroid/net/ConnectivityManager;", "b", "Lcom/sumsub/sentry/android/ConnectivityChecker$Status;", "a", "connectivityManager", "Lcom/sumsub/sentry/android/a;", "buildInfoProvider", "", "<init>", "()V", "Status", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class ConnectivityChecker {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final ConnectivityChecker f32744a = new ConnectivityChecker();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/android/ConnectivityChecker$Status;", "", "(Ljava/lang/String;I)V", "CONNECTED", "NOT_CONNECTED", "NO_PERMISSION", "UNKNOWN", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Status {
        CONNECTED,
        NOT_CONNECTED,
        NO_PERMISSION,
        UNKNOWN
    }

    private ConnectivityChecker() {
    }

    private final ConnectivityManager b(Context context) {
        ConnectivityManager connectivityManager;
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            a.c(com.sumsub.log.a.f32454a, c.a(this), "ConnectivityManager is null and cannot check network status", (Throwable) null, 4, (Object) null);
        }
        return connectivityManager;
    }

    @NotNull
    public final Status a(@NotNull Context context) {
        ConnectivityManager b10 = b(context);
        if (b10 == null) {
            return Status.UNKNOWN;
        }
        return a(context, b10);
    }

    @NotNull
    @SuppressLint({"MissingPermission"})
    public final Status a(@NotNull Context context, @NotNull ConnectivityManager connectivityManager) {
        if (!g.f32765a.a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            a.c(com.sumsub.log.a.f32454a, c.a(this), "No permission (ACCESS_NETWORK_STATE) to check network status.", (Throwable) null, 4, (Object) null);
            return Status.NO_PERMISSION;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isConnected() ? Status.CONNECTED : Status.NOT_CONNECTED;
        }
        a.c(com.sumsub.log.a.f32454a, c.a(this), "NetworkInfo is null, there's no active network.", (Throwable) null, 4, (Object) null);
        return Status.NOT_CONNECTED;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0063, code lost:
        if (r11.hasTransport(0) != false) goto L_0x008e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008c, code lost:
        if (r11 == 0) goto L_0x008e;
     */
    @android.annotation.SuppressLint({"ObsoleteSdkInt", "MissingPermission", "NewApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(@org.jetbrains.annotations.NotNull android.content.Context r11, @org.jetbrains.annotations.NotNull com.sumsub.sentry.android.a r12) {
        /*
            r10 = this;
            android.net.ConnectivityManager r0 = r10.b(r11)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            com.sumsub.sentry.android.g r2 = com.sumsub.sentry.android.g.f32765a
            java.lang.String r3 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r11 = r2.a(r11, r3)
            if (r11 != 0) goto L_0x0021
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r10)
            r5 = 0
            r6 = 4
            r7 = 0
            java.lang.String r4 = "No permission (ACCESS_NETWORK_STATE) to check network status."
            wg.a.c(r2, r3, r4, r5, r6, r7)
            return r1
        L_0x0021:
            int r11 = r12.d()
            r12 = 23
            r2 = 0
            r3 = 1
            if (r11 < r12) goto L_0x0066
            android.net.Network r11 = r0.getActiveNetwork()
            if (r11 != 0) goto L_0x0040
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.String r5 = com.sumsub.log.c.a(r10)
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r6 = "Network is null and cannot check network status"
            wg.a.c(r4, r5, r6, r7, r8, r9)
            return r1
        L_0x0040:
            android.net.NetworkCapabilities r11 = r0.getNetworkCapabilities(r11)
            if (r11 != 0) goto L_0x0055
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.String r5 = com.sumsub.log.c.a(r10)
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r6 = "NetworkCapabilities is null and cannot check network type"
            wg.a.c(r4, r5, r6, r7, r8, r9)
            return r1
        L_0x0055:
            r12 = 3
            boolean r12 = r11.hasTransport(r12)
            boolean r0 = r11.hasTransport(r3)
            boolean r11 = r11.hasTransport(r2)
            r2 = r12
            if (r11 == 0) goto L_0x0085
            goto L_0x008e
        L_0x0066:
            android.net.NetworkInfo r11 = r0.getActiveNetworkInfo()
            if (r11 != 0) goto L_0x007b
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.String r5 = com.sumsub.log.c.a(r10)
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r6 = "NetworkInfo is null, there's no active network."
            wg.a.c(r4, r5, r6, r7, r8, r9)
            return r1
        L_0x007b:
            int r11 = r11.getType()
            r12 = 9
            if (r11 != r12) goto L_0x0087
            r0 = 0
            r2 = 1
        L_0x0085:
            r3 = 0
            goto L_0x008e
        L_0x0087:
            if (r11 != r3) goto L_0x008b
            r0 = 1
            goto L_0x0085
        L_0x008b:
            r0 = 0
            if (r11 != 0) goto L_0x0085
        L_0x008e:
            if (r2 == 0) goto L_0x0093
            java.lang.String r1 = "ethernet"
            goto L_0x009c
        L_0x0093:
            if (r0 == 0) goto L_0x0098
            java.lang.String r1 = "wifi"
            goto L_0x009c
        L_0x0098:
            if (r3 == 0) goto L_0x009c
            java.lang.String r1 = "cellular"
        L_0x009c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.android.ConnectivityChecker.a(android.content.Context, com.sumsub.sentry.android.a):java.lang.String");
    }
}
