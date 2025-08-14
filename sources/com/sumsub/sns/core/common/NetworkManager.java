package com.sumsub.sns.core.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import com.sumsub.log.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\b*\u0001\u0018\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\"\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010\u000e\u001a\u00020\fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00108BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016\"\u0004\b\u0005\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/core/common/NetworkManager;", "", "Landroid/content/Context;", "context", "Lcom/sumsub/sns/core/common/NetworkManager$NetworkType;", "a", "", "dataNetworkType", "", "permission", "", "Lkotlin/Function1;", "", "availableListener", "c", "Landroid/content/Context;", "Landroid/net/ConnectivityManager;", "b", "Lsk/m;", "()Landroid/net/ConnectivityManager;", "connectivityManager", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "com/sumsub/sns/core/common/NetworkManager$b", "d", "Lcom/sumsub/sns/core/common/NetworkManager$b;", "networkCallback", "<init>", "()V", "NetworkType", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class NetworkManager {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Context f33411a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f33412b = o.a(new a(this));

    /* renamed from: c  reason: collision with root package name */
    private Function1<? super NetworkType, Unit> f33413c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final b f33414d = new b(this);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/common/NetworkManager$NetworkType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "OTHER", "WIFI", "MOBILE", "ETHERNET", "M_2G", "M_3G", "M_4G", "M_5G", "LTE", "NONE", "NO_PERMISSION", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum NetworkType {
        OTHER("Other"),
        WIFI("WiFi"),
        MOBILE("Mobile"),
        ETHERNET("Ethernet"),
        M_2G("2G"),
        M_3G("3G"),
        M_4G("4G"),
        M_5G("5G"),
        LTE("LTE"),
        NONE("None"),
        NO_PERMISSION("No permission");
        
        @NotNull
        private final String type;

        private NetworkType(String str) {
            this.type = str;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/net/ConnectivityManager;", "a", "()Landroid/net/ConnectivityManager;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<ConnectivityManager> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NetworkManager f33415a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(NetworkManager networkManager) {
            super(0);
            this.f33415a = networkManager;
        }

        /* renamed from: a */
        public final ConnectivityManager invoke() {
            Context a10 = this.f33415a.f33411a;
            return (ConnectivityManager) (a10 != null ? a10.getSystemService("connectivity") : null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/core/common/NetworkManager$b", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "", "onAvailable", "onLost", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NetworkManager f33416a;

        b(NetworkManager networkManager) {
            this.f33416a = networkManager;
        }

        public void onAvailable(@NotNull Network network) {
            super.onAvailable(network);
            try {
                Function1<NetworkType, Unit> a10 = this.f33416a.a();
                if (a10 != null) {
                    NetworkManager networkManager = this.f33416a;
                    a10.invoke(networkManager.a(networkManager.f33411a));
                }
            } catch (Throwable th2) {
                com.sumsub.log.b.b(com.sumsub.log.a.f32454a, c.a(this), "Ooops", th2);
            }
        }

        public void onLost(@NotNull Network network) {
            super.onLost(network);
            try {
                Function1<NetworkType, Unit> a10 = this.f33416a.a();
                if (a10 != null) {
                    NetworkManager networkManager = this.f33416a;
                    a10.invoke(networkManager.a(networkManager.f33411a));
                }
            } catch (Throwable th2) {
                com.sumsub.log.b.b(com.sumsub.log.a.f32454a, c.a(this), "Ooops", th2);
            }
        }
    }

    private final ConnectivityManager b() {
        return (ConnectivityManager) this.f33412b.getValue();
    }

    public final void c() {
        ConnectivityManager b10;
        try {
            Context context = this.f33411a;
            if (context != null && a(context, "android.permission.CHANGE_NETWORK_STATE") && (b10 = b()) != null) {
                b10.unregisterNetworkCallback(this.f33414d);
            }
        } catch (Exception e10) {
            com.sumsub.log.b.b(com.sumsub.log.a.f32454a, c.a(this), "Can't stop network manager", e10);
        }
    }

    public final Function1<NetworkType, Unit> a() {
        return this.f33413c;
    }

    public final void a(@NotNull Context context, @NotNull Function1<? super NetworkType, Unit> function1) {
        this.f33411a = context;
        try {
            if (!a(context, "android.permission.CHANGE_NETWORK_STATE")) {
                function1.invoke(NetworkType.NO_PERMISSION);
                return;
            }
            this.f33413c = function1;
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
            ConnectivityManager b10 = b();
            if (b10 != null) {
                b10.requestNetwork(build, this.f33414d);
            }
        } catch (Throwable th2) {
            com.sumsub.log.b.b(com.sumsub.log.a.f32454a, c.a(this), "Can't start network manager", th2);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x007f, code lost:
        r7 = r7.getActiveNetworkInfo();
     */
    @android.annotation.SuppressLint({"MissingPermission"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.sumsub.sns.core.common.NetworkManager.NetworkType a(android.content.Context r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L_0x0005
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.NONE     // Catch:{ all -> 0x00aa }
            return r7
        L_0x0005:
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r0 = r6.a((android.content.Context) r7, (java.lang.String) r0)     // Catch:{ all -> 0x00aa }
            if (r0 != 0) goto L_0x0010
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.NO_PERMISSION     // Catch:{ all -> 0x00aa }
            return r7
        L_0x0010:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x00aa }
            r1 = 23
            r2 = 1
            if (r0 < r1) goto L_0x0079
            android.net.ConnectivityManager r1 = r6.b()     // Catch:{ all -> 0x00aa }
            if (r1 == 0) goto L_0x0076
            android.net.Network r1 = r1.getActiveNetwork()     // Catch:{ all -> 0x00aa }
            if (r1 != 0) goto L_0x0024
            goto L_0x0076
        L_0x0024:
            android.net.ConnectivityManager r3 = r6.b()     // Catch:{ all -> 0x00aa }
            if (r3 == 0) goto L_0x0073
            android.net.NetworkCapabilities r1 = r3.getNetworkCapabilities(r1)     // Catch:{ all -> 0x00aa }
            if (r1 != 0) goto L_0x0031
            goto L_0x0073
        L_0x0031:
            boolean r2 = r1.hasTransport(r2)     // Catch:{ all -> 0x00aa }
            if (r2 == 0) goto L_0x003a
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.WIFI     // Catch:{ all -> 0x00aa }
            return r7
        L_0x003a:
            r2 = 3
            boolean r2 = r1.hasTransport(r2)     // Catch:{ all -> 0x00aa }
            if (r2 == 0) goto L_0x0044
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.ETHERNET     // Catch:{ all -> 0x00aa }
            return r7
        L_0x0044:
            r2 = 0
            boolean r1 = r1.hasTransport(r2)     // Catch:{ all -> 0x00aa }
            if (r1 == 0) goto L_0x0070
            java.lang.String r1 = "android.permission.READ_PHONE_STATE"
            boolean r1 = r6.a((android.content.Context) r7, (java.lang.String) r1)     // Catch:{ all -> 0x00aa }
            if (r1 == 0) goto L_0x006d
            java.lang.String r1 = "phone"
            java.lang.Object r7 = r7.getSystemService(r1)     // Catch:{ all -> 0x00aa }
            android.telephony.TelephonyManager r7 = (android.telephony.TelephonyManager) r7     // Catch:{ all -> 0x00aa }
            r1 = 24
            if (r0 < r1) goto L_0x0064
            int r7 = r7.getDataNetworkType()     // Catch:{ all -> 0x00aa }
            goto L_0x0068
        L_0x0064:
            int r7 = r7.getNetworkType()     // Catch:{ all -> 0x00aa }
        L_0x0068:
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = r6.a((int) r7)     // Catch:{ all -> 0x00aa }
            goto L_0x0072
        L_0x006d:
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.NONE     // Catch:{ all -> 0x00aa }
            goto L_0x0072
        L_0x0070:
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.OTHER     // Catch:{ all -> 0x00aa }
        L_0x0072:
            return r7
        L_0x0073:
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.NONE     // Catch:{ all -> 0x00aa }
            return r7
        L_0x0076:
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.OTHER     // Catch:{ all -> 0x00aa }
            return r7
        L_0x0079:
            android.net.ConnectivityManager r7 = r6.b()     // Catch:{ all -> 0x00aa }
            if (r7 == 0) goto L_0x008e
            android.net.NetworkInfo r7 = r7.getActiveNetworkInfo()     // Catch:{ all -> 0x00aa }
            if (r7 == 0) goto L_0x008e
            int r7 = r7.getType()     // Catch:{ all -> 0x00aa }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x00aa }
            goto L_0x008f
        L_0x008e:
            r7 = 0
        L_0x008f:
            if (r7 != 0) goto L_0x0092
            goto L_0x009b
        L_0x0092:
            int r0 = r7.intValue()     // Catch:{ all -> 0x00aa }
            if (r0 != r2) goto L_0x009b
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.WIFI     // Catch:{ all -> 0x00aa }
            goto L_0x00a9
        L_0x009b:
            if (r7 != 0) goto L_0x009e
            goto L_0x00a7
        L_0x009e:
            int r7 = r7.intValue()     // Catch:{ all -> 0x00aa }
            if (r7 != 0) goto L_0x00a7
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.MOBILE     // Catch:{ all -> 0x00aa }
            goto L_0x00a9
        L_0x00a7:
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.OTHER     // Catch:{ all -> 0x00aa }
        L_0x00a9:
            return r7
        L_0x00aa:
            com.sumsub.log.a r0 = com.sumsub.log.a.f32454a
            java.lang.String r1 = com.sumsub.log.c.a(r6)
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r2 = "Error while getting network type"
            com.sumsub.log.b.b(r0, r1, r2, r3, r4, r5)
            com.sumsub.sns.core.common.NetworkManager$NetworkType r7 = com.sumsub.sns.core.common.NetworkManager.NetworkType.NONE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.NetworkManager.a(android.content.Context):com.sumsub.sns.core.common.NetworkManager$NetworkType");
    }

    private final NetworkType a(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return NetworkType.M_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return NetworkType.M_3G;
            case 13:
                return NetworkType.LTE;
            case 18:
                return NetworkType.M_4G;
            case 20:
                return NetworkType.M_5G;
            default:
                return NetworkType.OTHER;
        }
    }

    private final boolean a(Context context, String str) {
        return androidx.core.content.a.checkSelfPermission(context, str) == 0;
    }
}
