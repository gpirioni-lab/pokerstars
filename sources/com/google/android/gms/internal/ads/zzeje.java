package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeje implements zzedn {
    @Nullable
    private final zzbcp zza;
    private final zzfyo zzb;
    private final zzfge zzc;
    /* access modifiers changed from: private */
    public final zzejn zzd;

    public zzeje(zzfge zzfge, zzfyo zzfyo, @Nullable zzbcp zzbcp, zzejn zzejn) {
        this.zzc = zzfge;
        this.zzb = zzfyo;
        this.zza = zzbcp;
        this.zzd = zzejn;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        zzcas zzcas = new zzcas();
        zzejj zzejj = new zzejj();
        zzejj.zzd(new zzejd(this, zzcas, zzfbr, zzfbe, zzejj));
        zzfbk zzfbk = zzfbe.zzt;
        zzbck zzbck = new zzbck(zzejj, zzfbk.zzb, zzfbk.zza);
        zzfge zzfge = this.zzc;
        return zzffo.zzd(new zzejc(this, zzbck), this.zzb, zzffy.CUSTOM_RENDER_SYN, zzfge).zzb(zzffy.CUSTOM_RENDER_ACK).zzd(zzcas).zza();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r2.zzt;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzb(com.google.android.gms.internal.ads.zzfbr r1, com.google.android.gms.internal.ads.zzfbe r2) {
        /*
            r0 = this;
            com.google.android.gms.internal.ads.zzbcp r1 = r0.zza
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeje.zzb(com.google.android.gms.internal.ads.zzfbr, com.google.android.gms.internal.ads.zzfbe):boolean");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzbck zzbck) throws Exception {
        this.zza.zze(zzbck);
    }
}
