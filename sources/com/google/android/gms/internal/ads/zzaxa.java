package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.Future;

public final class zzaxa {
    /* access modifiers changed from: private */
    @Nullable
    public zzawp zza;
    /* access modifiers changed from: private */
    public boolean zzb;
    private final Context zzc;
    /* access modifiers changed from: private */
    public final Object zzd = new Object();

    zzaxa(Context context) {
        this.zzc = context;
    }

    static /* bridge */ /* synthetic */ void zze(zzaxa zzaxa) {
        synchronized (zzaxa.zzd) {
            zzawp zzawp = zzaxa.zza;
            if (zzawp != null) {
                zzawp.disconnect();
                zzaxa.zza = null;
                Binder.flushPendingCommands();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final Future zzc(zzawq zzawq) {
        zzawu zzawu = new zzawu(this);
        zzawy zzawy = new zzawy(this, zzawq, zzawu);
        zzawz zzawz = new zzawz(this, zzawu);
        synchronized (this.zzd) {
            zzawp zzawp = new zzawp(this.zzc, zzt.zzt().zzb(), zzawy, zzawz);
            this.zza = zzawp;
            zzawp.checkAvailabilityAndConnect();
        }
        return zzawu;
    }
}
