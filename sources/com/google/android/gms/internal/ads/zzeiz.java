package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeiz implements zzedn {
    private final Context zza;
    private final zzcqz zzb;
    @Nullable
    private final zzbcp zzc;
    private final zzfyo zzd;
    private final zzfge zze;

    public zzeiz(Context context, zzcqz zzcqz, zzfge zzfge, zzfyo zzfyo, @Nullable zzbcp zzbcp) {
        this.zza = context;
        this.zzb = zzcqz;
        this.zze = zzfge;
        this.zzd = zzfyo;
        this.zzc = zzbcp;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        zzcqd zza2 = this.zzb.zza(new zzcst(zzfbr, zzfbe, (String) null), new zzeix(this, new View(this.zza), (zzcfi) null, zzeiv.zza, (zzfbf) zzfbe.zzv.get(0)));
        zzeiy zzk = zza2.zzk();
        zzfbk zzfbk = zzfbe.zzt;
        zzbck zzbck = new zzbck(zzk, zzfbk.zzb, zzfbk.zza);
        zzfge zzfge = this.zze;
        return zzffo.zzd(new zzeiw(this, zzbck), this.zzd, zzffy.CUSTOM_RENDER_SYN, zzfge).zzb(zzffy.CUSTOM_RENDER_ACK).zzd(zzfye.zzh(zza2.zza())).zza();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r2.zzt;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzb(com.google.android.gms.internal.ads.zzfbr r1, com.google.android.gms.internal.ads.zzfbe r2) {
        /*
            r0 = this;
            com.google.android.gms.internal.ads.zzbcp r1 = r0.zzc
            if (r1 == 0) goto L_0x000e
            com.google.android.gms.internal.ads.zzfbk r1 = r2.zzt
            if (r1 == 0) goto L_0x000e
            java.lang.String r1 = r1.zza
            if (r1 == 0) goto L_0x000e
            r1 = 1
            return r1
        L_0x000e:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeiz.zzb(com.google.android.gms.internal.ads.zzfbr, com.google.android.gms.internal.ads.zzfbe):boolean");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzbck zzbck) throws Exception {
        this.zzc.zze(zzbck);
    }
}
