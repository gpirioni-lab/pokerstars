package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.query.UpdateClickUrlCallback;
import com.google.android.gms.ads.query.UpdateImpressionUrlsCallback;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class zzbsz {
    private final View zza;
    @Nullable
    private final Map zzb;
    @Nullable
    private final zzbyr zzc;

    public zzbsz(zzbsy zzbsy) {
        View zza2 = zzbsy.zza;
        this.zza = zza2;
        Map zzd = zzbsy.zzb;
        this.zzb = zzd;
        zzbyr zza3 = zzbst.zza(zzbsy.zza.getContext());
        this.zzc = zza3;
        if (zza3 != null && !zzd.isEmpty()) {
            try {
                zza3.zzf(new zzbta(ObjectWrapper.wrap(zza2).asBinder(), ObjectWrapper.wrap(zzd).asBinder()));
            } catch (RemoteException unused) {
                zzcaa.zzg("Failed to call remote method.");
            }
        }
    }

    public final void zza(List list) {
        if (list == null || list.isEmpty()) {
            zzcaa.zzj("No click urls were passed to recordClick");
            return;
        }
        if (this.zzc == null) {
            zzcaa.zzj("Failed to get internal reporting info generator in recordClick.");
        }
        try {
            this.zzc.zzg(list, ObjectWrapper.wrap(this.zza), new zzbsx(this, list));
        } catch (RemoteException e10) {
            zzcaa.zzg("RemoteException recording click: ".concat(e10.toString()));
        }
    }

    public final void zzb(List list) {
        if (list == null || list.isEmpty()) {
            zzcaa.zzj("No impression urls were passed to recordImpression");
            return;
        }
        zzbyr zzbyr = this.zzc;
        if (zzbyr != null) {
            try {
                zzbyr.zzh(list, ObjectWrapper.wrap(this.zza), new zzbsw(this, list));
            } catch (RemoteException e10) {
                zzcaa.zzg("RemoteException recording impression urls: ".concat(e10.toString()));
            }
        } else {
            zzcaa.zzj("Failed to get internal reporting info generator from recordImpression.");
        }
    }

    public final void zzc(MotionEvent motionEvent) {
        zzbyr zzbyr = this.zzc;
        if (zzbyr != null) {
            try {
                zzbyr.zzj(ObjectWrapper.wrap(motionEvent));
            } catch (RemoteException unused) {
                zzcaa.zzg("Failed to call remote method.");
            }
        } else {
            zzcaa.zze("Failed to get internal reporting info generator.");
        }
    }

    public final void zzd(Uri uri, UpdateClickUrlCallback updateClickUrlCallback) {
        if (this.zzc == null) {
            updateClickUrlCallback.onFailure("Failed to get internal reporting info generator.");
        }
        try {
            this.zzc.zzk(new ArrayList(Arrays.asList(new Uri[]{uri})), ObjectWrapper.wrap(this.zza), new zzbsv(this, updateClickUrlCallback));
        } catch (RemoteException e10) {
            updateClickUrlCallback.onFailure("Internal error: ".concat(e10.toString()));
        }
    }

    public final void zze(List list, UpdateImpressionUrlsCallback updateImpressionUrlsCallback) {
        if (this.zzc == null) {
            updateImpressionUrlsCallback.onFailure("Failed to get internal reporting info generator.");
        }
        try {
            this.zzc.zzl(list, ObjectWrapper.wrap(this.zza), new zzbsu(this, updateImpressionUrlsCallback));
        } catch (RemoteException e10) {
            updateImpressionUrlsCallback.onFailure("Internal error: ".concat(e10.toString()));
        }
    }
}
