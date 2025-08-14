package com.google.android.gms.internal.gtm;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.DefaultClock;
import java.util.List;

@VisibleForTesting
final class zzpm extends zzpk {
    final /* synthetic */ zzpo zze;
    private final zzpl zzf;
    private final List zzg;
    private final int zzh;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzpm(zzpo zzpo, int i10, zzpt zzpt, zzpp zzpp, List list, int i11, @Nullable zzpl zzpl, zzgu zzgu) {
        super(i10, zzpt, zzpp, zzgu, DefaultClock.getInstance());
        this.zze = zzpo;
        this.zzf = zzpl;
        this.zzg = list;
        this.zzh = i11;
    }

    /* access modifiers changed from: protected */
    public final void zza(zzpv zzpv) {
        String str;
        if (zzpv.getStatus() == Status.RESULT_SUCCESS) {
            zzho.zzd("Container resource successfully loaded from ".concat(zzpv.zzd()));
            if (zzpv.zza() == 0) {
                zzpu zzb = zzpv.zzb();
                if (!zzb.zzb().zzg()) {
                    this.zze.zzd(zzpv.getStatus(), zzb);
                    if (zzb.zzd() != null && zzb.zzd().length > 0) {
                        this.zze.zzc.zzg(zzb.zzb().zzd(), zzb.zzd());
                    }
                }
            }
            this.zzf.zza(zzpv);
            return;
        }
        String zzd = zzpv.zzd();
        if (true != zzpv.getStatus().isSuccess()) {
            str = "FAILURE";
        } else {
            str = "SUCCESS";
        }
        zzho.zzd("Cannot fetch a valid resource from " + zzd + ". Response status: " + str);
        if (zzpv.getStatus().isSuccess()) {
            zzho.zzd("Response source: ".concat(zzpv.zzd()));
            int length = zzpv.zzb().zzd().length;
            zzho.zzd("Response size: " + length);
        }
        this.zze.zzb(this.zza, this.zzg, this.zzh + 1, this.zzf, this.zzd);
    }
}
