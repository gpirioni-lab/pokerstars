package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzcfi;

@VisibleForTesting
public final class zzh {
    public final int zza;
    public final ViewGroup.LayoutParams zzb;
    public final ViewGroup zzc;
    public final Context zzd;

    public zzh(zzcfi zzcfi) throws zzf {
        this.zzb = zzcfi.getLayoutParams();
        ViewParent parent = zzcfi.getParent();
        this.zzd = zzcfi.zzE();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new zzf("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.zzc = viewGroup;
        this.zza = viewGroup.indexOfChild(zzcfi.zzF());
        viewGroup.removeView(zzcfi.zzF());
        zzcfi.zzan(true);
    }
}
