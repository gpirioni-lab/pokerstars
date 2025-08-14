package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzcpi implements zzauf {
    private zzcfi zza;
    private final Executor zzb;
    private final zzcou zzc;
    private final Clock zzd;
    private boolean zze = false;
    private boolean zzf = false;
    private final zzcox zzg = new zzcox();

    public zzcpi(Executor executor, zzcou zzcou, Clock clock) {
        this.zzb = executor;
        this.zzc = zzcou;
        this.zzd = clock;
    }

    private final void zzg() {
        try {
            JSONObject zza2 = this.zzc.zzb(this.zzg);
            if (this.zza != null) {
                this.zzb.execute(new zzcph(this, zza2));
            }
        } catch (JSONException e10) {
            zze.zzb("Failed to call video active view js", e10);
        }
    }

    public final void zza() {
        this.zze = false;
    }

    public final void zzb() {
        this.zze = true;
        zzg();
    }

    public final void zzbt(zzaue zzaue) {
        boolean z10;
        zzcox zzcox = this.zzg;
        if (this.zzf) {
            z10 = false;
        } else {
            z10 = zzaue.zzj;
        }
        zzcox.zza = z10;
        zzcox.zzd = this.zzd.elapsedRealtime();
        this.zzg.zzf = zzaue;
        if (this.zze) {
            zzg();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd(JSONObject jSONObject) {
        this.zza.zzl("AFMA_updateActiveView", jSONObject);
    }

    public final void zze(boolean z10) {
        this.zzf = z10;
    }

    public final void zzf(zzcfi zzcfi) {
        this.zza = zzcfi;
    }
}
