package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.WindowManager;
import java.util.Map;

public final /* synthetic */ class zzdju implements zzbir {
    public final /* synthetic */ zzdjw zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ WindowManager zzc;

    public /* synthetic */ zzdju(zzdjw zzdjw, View view, WindowManager windowManager) {
        this.zza = zzdjw;
        this.zzb = view;
        this.zzc = windowManager;
    }

    public final void zza(Object obj, Map map) {
        this.zza.zze(this.zzb, this.zzc, (zzcfi) obj, map);
    }
}
