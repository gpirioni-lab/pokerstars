package com.google.android.gms.location;

import android.os.WorkSource;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
public final class zza {
    private long zza = Long.MIN_VALUE;

    public final zza zza(long j10) {
        Preconditions.checkArgument(j10 >= 0, "intervalMillis can't be negative.");
        this.zza = j10;
        return this;
    }

    public final zzb zzb() {
        boolean z10;
        if (this.zza != Long.MIN_VALUE) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkState(z10, "Must set intervalMillis.");
        return new zzb(this.zza, true, (WorkSource) null, (String) null, (int[]) null, false, (String) null, 0, (String) null);
    }
}
