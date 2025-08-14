package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzdx;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzp;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzbst {
    private static zzbyr zza;
    private final Context zzb;
    private final AdFormat zzc;
    @Nullable
    private final zzdx zzd;
    @Nullable
    private final String zze;

    public zzbst(Context context, AdFormat adFormat, @Nullable zzdx zzdx, @Nullable String str) {
        this.zzb = context;
        this.zzc = adFormat;
        this.zzd = zzdx;
        this.zze = str;
    }

    @Nullable
    public static zzbyr zza(Context context) {
        zzbyr zzbyr;
        synchronized (zzbst.class) {
            if (zza == null) {
                zza = zzay.zza().zzr(context, new zzboc());
            }
            zzbyr = zza;
        }
        return zzbyr;
    }

    public final void zzb(QueryInfoGenerationCallback queryInfoGenerationCallback) {
        zzl zzl;
        zzbyr zza2 = zza(this.zzb);
        if (zza2 == null) {
            queryInfoGenerationCallback.onFailure("Internal Error, query info generator is null.");
            return;
        }
        IObjectWrapper wrap = ObjectWrapper.wrap(this.zzb);
        zzdx zzdx = this.zzd;
        if (zzdx == null) {
            zzl = new zzm().zza();
        } else {
            zzl = zzp.zza.zza(this.zzb, zzdx);
        }
        try {
            zza2.zze(wrap, new zzbyv(this.zze, this.zzc.name(), (zzq) null, zzl), new zzbss(this, queryInfoGenerationCallback));
        } catch (RemoteException unused) {
            queryInfoGenerationCallback.onFailure("Internal Error.");
        }
    }
}
