package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class zzdof implements View.OnTouchListener {
    public final /* synthetic */ zzdol zza;

    public /* synthetic */ zzdof(zzdol zzdol) {
        this.zza = zzdol;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.zza.zzh(view, motionEvent);
        return false;
    }
}
