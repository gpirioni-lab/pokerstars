package e4;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.annotation.RequiresApi;
import e4.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@RequiresApi
@Metadata(bv = {}, d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\n\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\f\u0010\b\u001a\u00020\u0004*\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048VX\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Le4/d;", "Le4/c;", "Landroid/net/Network;", "network", "", "isOnline", "", "d", "c", "shutdown", "e4/d$a", "b", "Le4/d$a;", "networkCallback", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Le4/c$b;", "Le4/c$b;", "listener", "a", "()Z", "<init>", "(Landroid/net/ConnectivityManager;Le4/c$b;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
@SuppressLint({"MissingPermission"})
final class d implements c {

    /* renamed from: b  reason: collision with root package name */
    private final a f11111b;

    /* renamed from: c  reason: collision with root package name */
    private final ConnectivityManager f11112c;

    /* renamed from: d  reason: collision with root package name */
    private final c.b f11113d;

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"e4/d$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "", "onAvailable", "onLost", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f11114a;

        a(d dVar) {
            this.f11114a = dVar;
        }

        public void onAvailable(@NotNull Network network) {
            this.f11114a.d(network, true);
        }

        public void onLost(@NotNull Network network) {
            this.f11114a.d(network, false);
        }
    }

    public d(@NotNull ConnectivityManager connectivityManager, @NotNull c.b bVar) {
        this.f11112c = connectivityManager;
        this.f11113d = bVar;
        a aVar = new a(this);
        this.f11111b = aVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), aVar);
    }

    private final boolean c(Network network) {
        NetworkCapabilities networkCapabilities = this.f11112c.getNetworkCapabilities(network);
        if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final void d(Network network, boolean z10) {
        boolean z11;
        Network[] allNetworks = this.f11112c.getAllNetworks();
        int length = allNetworks.length;
        boolean z12 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Network network2 = allNetworks[i10];
            if (Intrinsics.a(network2, network)) {
                z11 = z10;
            } else {
                z11 = c(network2);
            }
            if (z11) {
                z12 = true;
                break;
            }
            i10++;
        }
        this.f11113d.a(z12);
    }

    public boolean a() {
        for (Network c10 : this.f11112c.getAllNetworks()) {
            if (c(c10)) {
                return true;
            }
        }
        return false;
    }

    public void shutdown() {
        this.f11112c.unregisterNetworkCallback(this.f11111b);
    }
}
