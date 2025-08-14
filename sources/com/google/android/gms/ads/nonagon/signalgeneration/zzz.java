package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzfya;

final class zzz implements zzfya {
    final /* synthetic */ zzaa zza;

    zzz(zzaa zzaa) {
        this.zza = zzaa;
    }

    public final void zza(Throwable th2) {
        zzt.zzo().zzu(th2, "SignalGeneratorImpl.initializeWebViewForSignalCollection");
        zzaa zzaa = this.zza;
        zzf.zzc(zzaa.zzr, zzaa.zzj, "sgf", new Pair("sgf_reason", th2.getMessage()));
        zzcaa.zzh("Failed to initialize webview for loading SDKCore. ", th2);
    }

    public final /* synthetic */ void zzb(@Nullable Object obj) {
        zzam zzam = (zzam) obj;
        zzcaa.zze("Initialized webview successfully for SDKCore.");
    }
}
