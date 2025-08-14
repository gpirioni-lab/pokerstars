package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzbrj extends NativeAd.Image {
    private final zzbew zza;
    @Nullable
    private final Drawable zzb;
    @Nullable
    private final Uri zzc;
    private final double zzd;

    public zzbrj(zzbew zzbew) {
        Drawable drawable;
        double d10;
        this.zza = zzbew;
        Uri uri = null;
        try {
            IObjectWrapper zzf = zzbew.zzf();
            if (zzf != null) {
                drawable = (Drawable) ObjectWrapper.unwrap(zzf);
                this.zzb = drawable;
                uri = this.zza.zze();
                this.zzc = uri;
                d10 = this.zza.zzb();
                this.zzd = d10;
                this.zza.zzd();
                this.zza.zzc();
            }
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
        drawable = null;
        this.zzb = drawable;
        try {
            uri = this.zza.zze();
        } catch (RemoteException e11) {
            zzcaa.zzh("", e11);
        }
        this.zzc = uri;
        try {
            d10 = this.zza.zzb();
        } catch (RemoteException e12) {
            zzcaa.zzh("", e12);
            d10 = 1.0d;
        }
        this.zzd = d10;
        try {
            this.zza.zzd();
        } catch (RemoteException e13) {
            zzcaa.zzh("", e13);
        }
        try {
            this.zza.zzc();
        } catch (RemoteException e14) {
            zzcaa.zzh("", e14);
        }
    }

    @Nullable
    public final Drawable getDrawable() {
        return this.zzb;
    }

    public final double getScale() {
        return this.zzd;
    }

    @Nullable
    public final Uri getUri() {
        return this.zzc;
    }
}
