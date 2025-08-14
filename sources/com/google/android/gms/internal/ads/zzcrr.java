package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.google.android.gms.ads.internal.zzt;

public final class zzcrr implements zzcxw, zzcxc {
    private final Context zza;
    @Nullable
    private final zzcfi zzb;
    private final zzfbe zzc;
    private final zzcag zzd;
    @Nullable
    private zzfip zze;
    private boolean zzf;

    public zzcrr(Context context, @Nullable zzcfi zzcfi, zzfbe zzfbe, zzcag zzcag) {
        this.zza = context;
        this.zzb = zzcfi;
        this.zzc = zzfbe;
        this.zzd = zzcag;
    }

    private final synchronized void zza() {
        zzedh zzedh;
        zzedi zzedi;
        if (this.zzc.zzU) {
            if (this.zzb != null) {
                if (zzt.zzA().zzj(this.zza)) {
                    zzcag zzcag = this.zzd;
                    String str = zzcag.zzb + "." + zzcag.zzc;
                    String zza2 = this.zzc.zzW.zza();
                    if (this.zzc.zzW.zzb() == 1) {
                        zzedh = zzedh.VIDEO;
                        zzedi = zzedi.DEFINED_BY_JAVASCRIPT;
                    } else {
                        zzedh = zzedh.HTML_DISPLAY;
                        if (this.zzc.zzf == 1) {
                            zzedi = zzedi.ONE_PIXEL;
                        } else {
                            zzedi = zzedi.BEGIN_TO_RENDER;
                        }
                    }
                    zzfip zza3 = zzt.zzA().zza(str, this.zzb.zzG(), "", "javascript", zza2, zzedi, zzedh, this.zzc.zzam);
                    this.zze = zza3;
                    zzcfi zzcfi = this.zzb;
                    if (zza3 != null) {
                        zzt.zzA().zzh(this.zze, (View) zzcfi);
                        this.zzb.zzap(this.zze);
                        zzt.zzA().zzi(this.zze);
                        this.zzf = true;
                        this.zzb.zzd("onSdkLoaded", new a());
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzq() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.zzf     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x0008
            r3.zza()     // Catch:{ all -> 0x0024 }
        L_0x0008:
            com.google.android.gms.internal.ads.zzfbe r0 = r3.zzc     // Catch:{ all -> 0x0024 }
            boolean r0 = r0.zzU     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0022
            com.google.android.gms.internal.ads.zzfip r0 = r3.zze     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0022
            com.google.android.gms.internal.ads.zzcfi r0 = r3.zzb     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0022
            androidx.collection.a r1 = new androidx.collection.a     // Catch:{ all -> 0x0024 }
            r1.<init>()     // Catch:{ all -> 0x0024 }
            java.lang.String r2 = "onSdkImpression"
            r0.zzd(r2, r1)     // Catch:{ all -> 0x0024 }
            monitor-exit(r3)
            return
        L_0x0022:
            monitor-exit(r3)
            return
        L_0x0024:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcrr.zzq():void");
    }

    public final synchronized void zzr() {
        if (!this.zzf) {
            zza();
        }
    }
}
