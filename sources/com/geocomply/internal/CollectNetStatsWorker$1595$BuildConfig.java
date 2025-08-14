package com.geocomply.internal;

import android.annotation.SuppressLint;
import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.geocomply.internal.CollectOtherDataWorker;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

@RequiresApi
@SuppressLint({"StaticFieldLeak"})
public final class CollectNetStatsWorker$1595$BuildConfig extends CollectOtherDataWorker.BuildConfig<Network> {
    private /* synthetic */ CollectOtherDataWorker BuildConfig$128d4db5;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected CollectNetStatsWorker$1595$BuildConfig(CollectOtherDataWorker collectOtherDataWorker) {
        super();
        this.BuildConfig$128d4db5 = collectOtherDataWorker;
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ URLConnection valueOf(Object obj, @NonNull URL url) throws IOException {
        Network network = (Network) obj;
        if (network != null) {
            return network.openConnection(url);
        }
        return (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
    }
}
