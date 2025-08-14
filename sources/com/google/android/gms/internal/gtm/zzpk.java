package com.google.android.gms.internal.gtm;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

public abstract class zzpk {
    protected final zzpt zza;
    protected final zzpp zzb;
    protected final Clock zzc;
    @Nullable
    protected final zzgu zzd;
    private final int zze;

    @VisibleForTesting
    public zzpk(int i10, zzpt zzpt, zzpp zzpp, @Nullable zzgu zzgu, Clock clock) {
        this.zza = (zzpt) Preconditions.checkNotNull(zzpt);
        Preconditions.checkNotNull(zzpt.zza());
        this.zze = i10;
        this.zzb = (zzpp) Preconditions.checkNotNull(zzpp);
        this.zzc = (Clock) Preconditions.checkNotNull(clock);
        this.zzd = zzgu;
    }

    /* access modifiers changed from: protected */
    public abstract void zza(zzpv zzpv);

    public final void zzb(int i10, int i11) {
        String str;
        zzgu zzgu = this.zzd;
        if (zzgu != null && i11 == 0 && i10 == 3) {
            zzgu.zzd();
        }
        String zzb2 = this.zza.zza().zzb();
        if (i10 == 0) {
            str = "Resource not available";
        } else if (i10 == 1) {
            str = "IOError";
        } else if (i10 != 2) {
            str = "Unknown reason";
        } else {
            str = "Server error";
        }
        zzho.zzd("Failed to fetch the container resource for the container \"" + zzb2 + "\": " + str);
        zza(new zzpv(Status.RESULT_INTERNAL_ERROR, i11, (zzpu) null, (zzqs) null));
    }

    public final void zzc(byte[] bArr) {
        zzpv zzpv;
        zzpv zzpv2;
        Status status;
        try {
            zzpv = this.zzb.zza(bArr);
        } catch (zzpi unused) {
            zzho.zzc("Resource data is corrupted");
            zzpv = null;
        }
        zzgu zzgu = this.zzd;
        if (zzgu != null && this.zze == 0) {
            zzgu.zze();
        }
        if (zzpv == null || zzpv.getStatus() != (status = Status.RESULT_SUCCESS)) {
            zzpv2 = new zzpv(Status.RESULT_INTERNAL_ERROR, this.zze, (zzpu) null, (zzqs) null);
        } else {
            zzpv2 = new zzpv(status, this.zze, new zzpu(this.zza.zza(), bArr, zzpv.zzb().zzc(), this.zzc.currentTimeMillis()), zzpv.zzc());
        }
        zza(zzpv2);
    }
}
