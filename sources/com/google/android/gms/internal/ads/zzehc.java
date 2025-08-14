package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class zzehc {
    /* access modifiers changed from: private */
    public final Clock zza;
    /* access modifiers changed from: private */
    public final zzehd zzb;
    /* access modifiers changed from: private */
    public final zzfik zzc;
    private final List zzd = Collections.synchronizedList(new ArrayList());
    /* access modifiers changed from: private */
    public final boolean zze;
    /* access modifiers changed from: private */
    public final zzeds zzf;

    public zzehc(Clock clock, zzehd zzehd, zzeds zzeds, zzfik zzfik) {
        this.zza = clock;
        this.zzb = zzehd;
        this.zze = ((Boolean) zzba.zzc().zzb(zzbbr.zzgK)).booleanValue();
        this.zzf = zzeds;
        this.zzc = zzfik;
    }

    static /* bridge */ /* synthetic */ void zzg(zzehc zzehc, String str, int i10, long j10, String str2, Integer num) {
        String str3 = str + "." + i10 + "." + j10;
        if (!TextUtils.isEmpty(str2)) {
            str3 = str3 + "." + str2;
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbz)).booleanValue() && num != null && !TextUtils.isEmpty(str2)) {
            str3 = str3 + "." + num;
        }
        zzehc.zzd.add(str3);
    }

    /* access modifiers changed from: package-private */
    public final ListenableFuture zze(zzfbr zzfbr, zzfbe zzfbe, ListenableFuture listenableFuture, zzfig zzfig) {
        zzfbi zzfbi = zzfbr.zzb.zzb;
        long elapsedRealtime = this.zza.elapsedRealtime();
        String str = zzfbe.zzx;
        if (str != null) {
            zzfye.zzr(listenableFuture, new zzehb(this, elapsedRealtime, str, zzfbe, zzfbi, zzfig, zzfbr), zzcan.zzf);
        }
        return listenableFuture;
    }

    public final String zzf() {
        return TextUtils.join("_", this.zzd);
    }
}
