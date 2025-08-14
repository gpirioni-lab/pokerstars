package we;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.lifecycle.LiveData;
import org.jetbrains.annotations.NotNull;

public final class s extends LiveData<Boolean> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f28774b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private ConnectivityManager f28775c;

    /* renamed from: d  reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f28776d;

    public static final class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f28777a;

        a(s sVar) {
            this.f28777a = sVar;
        }

        public void onAvailable(@NotNull Network network) {
            this.f28777a.postValue(Boolean.TRUE);
        }

        public void onLost(@NotNull Network network) {
            this.f28777a.postValue(Boolean.FALSE);
        }
    }

    public s(@NotNull Context context) {
        this.f28774b = context;
        this.f28775c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    private final ConnectivityManager.NetworkCallback c() {
        a aVar = new a(this);
        this.f28776d = aVar;
        return aVar;
    }

    private final void d() {
        this.f28775c.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(0).addTransportType(1).addTransportType(3).build(), c());
    }

    /* access modifiers changed from: protected */
    public void onActive() {
        super.onActive();
        if (Build.VERSION.SDK_INT >= 24) {
            this.f28775c.registerDefaultNetworkCallback(c());
        } else {
            d();
        }
    }

    /* access modifiers changed from: protected */
    public void onInactive() {
        super.onInactive();
        ConnectivityManager connectivityManager = this.f28775c;
        ConnectivityManager.NetworkCallback networkCallback = this.f28776d;
        if (networkCallback == null) {
            networkCallback = null;
        }
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }
}
