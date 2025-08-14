package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeru implements zzesj {
    private final zzbyf zza;
    private final zzfyo zzb;
    private final Context zzc;

    public zzeru(zzbyf zzbyf, zzfyo zzfyo, Context context) {
        this.zza = zzbyf;
        this.zzb = zzfyo;
        this.zzc = context;
    }

    public final int zza() {
        return 34;
    }

    public final ListenableFuture zzb() {
        return this.zzb.zzb(new zzert(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzerv zzc() throws Exception {
        String str;
        String str2;
        String str3;
        String str4;
        Long l10;
        if (!this.zza.zzu(this.zzc)) {
            return new zzerv((String) null, (String) null, (String) null, (String) null, (Long) null);
        }
        String zze = this.zza.zze(this.zzc);
        if (zze == null) {
            str = "";
        } else {
            str = zze;
        }
        String zzc2 = this.zza.zzc(this.zzc);
        if (zzc2 == null) {
            str2 = "";
        } else {
            str2 = zzc2;
        }
        String zza2 = this.zza.zza(this.zzc);
        if (zza2 == null) {
            str3 = "";
        } else {
            str3 = zza2;
        }
        String zzb2 = this.zza.zzb(this.zzc);
        if (zzb2 == null) {
            str4 = "";
        } else {
            str4 = zzb2;
        }
        if ("TIME_OUT".equals(str2)) {
            l10 = (Long) zzba.zzc().zzb(zzbbr.zzag);
        } else {
            l10 = null;
        }
        return new zzerv(str, str2, str3, str4, l10);
    }
}
