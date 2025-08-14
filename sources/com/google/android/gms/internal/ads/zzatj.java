package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import java.lang.reflect.InvocationTargetException;

public final class zzatj extends zzatm {
    private final View zzi;

    public zzatj(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11, View view) {
        super(zzary, "0+zdyC6VPJhTjPaEoqOWHTMOFQN+wcQzU7Oc0uK1pdETw1P+GgKsW//19LiWUDiB", "beFEMZ/YBSUug4MSXb2BKymKiM6ZxOOlxExWa37jMlM=", zzanv, i10, 57);
        this.zzi = view;
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        if (this.zzi != null) {
            Boolean bool = (Boolean) zzba.zzc().zzb(zzbbr.zzdg);
            Boolean bool2 = (Boolean) zzba.zzc().zzb(zzbbr.zzjR);
            DisplayMetrics displayMetrics = this.zzb.zzb().getResources().getDisplayMetrics();
            zzasc zzasc = new zzasc((String) this.zzf.invoke((Object) null, new Object[]{this.zzi, displayMetrics, bool, bool2}));
            zzaoq zza = zzaor.zza();
            zza.zzb(zzasc.zza.longValue());
            zza.zzd(zzasc.zzb.longValue());
            zza.zze(zzasc.zzc.longValue());
            if (bool2.booleanValue()) {
                zza.zzc(zzasc.zze.longValue());
            }
            if (bool.booleanValue()) {
                zza.zza(zzasc.zzd.longValue());
            }
            this.zze.zzY((zzaor) zza.zzal());
        }
    }
}
