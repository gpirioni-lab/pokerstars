package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import org.jetbrains.annotations.NotNull;

public final class AndroidSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    final /* synthetic */ String $packageName;

    AndroidSocketAdapter$Companion$factory$1(String str) {
        this.$packageName = str;
    }

    @NotNull
    public SocketAdapter create(@NotNull SSLSocket sSLSocket) {
        return AndroidSocketAdapter.Companion.build(sSLSocket.getClass());
    }

    public boolean matchesSocket(@NotNull SSLSocket sSLSocket) {
        String name = sSLSocket.getClass().getName();
        return r.R(name, this.$packageName + '.', false, 2, (Object) null);
    }
}
