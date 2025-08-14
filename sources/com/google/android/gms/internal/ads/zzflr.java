package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.OnFailureListener;

public final /* synthetic */ class zzflr implements OnFailureListener {
    public final /* synthetic */ zzflv zza;

    public /* synthetic */ zzflr(zzflv zzflv) {
        this.zza = zzflv;
    }

    public final void onFailure(Exception exc) {
        this.zza.zzf(exc);
    }
}
