package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzbg;
import com.google.android.gms.internal.gtm.zzbk;
import com.google.android.gms.internal.gtm.zzbx;
import java.util.ListIterator;

@VisibleForTesting
public class zza extends zzk {
    private final zzbx zzb;
    private boolean zzc;

    @VisibleForTesting
    public zza(zzbx zzbx) {
        super(zzbx.zzd(), zzbx.zzr());
        this.zzb = zzbx;
    }

    public final zzh zza() {
        zzh zzh = new zzh(this.zza);
        zzh.zzg(this.zzb.zzh().zza());
        zzh.zzg(this.zzb.zzk().zza());
        zzn(zzh);
        return zzh;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final zzbx zzb() {
        return this.zzb;
    }

    public final void zzc(String str) {
        Preconditions.checkNotEmpty(str);
        Uri zza = zzb.zza(str);
        ListIterator listIterator = this.zza.zzf().listIterator();
        while (listIterator.hasNext()) {
            if (zza.equals(((zzt) listIterator.next()).zzb())) {
                listIterator.remove();
            }
        }
        this.zza.zzf().add(new zzb(this.zzb, str));
    }

    public final void zzd(boolean z10) {
        this.zzc = z10;
    }

    /* access modifiers changed from: protected */
    public final void zze(zzh zzh) {
        zzbg zzbg = (zzbg) zzh.zzb(zzbg.class);
        if (TextUtils.isEmpty(zzbg.zze())) {
            zzbg.zzj(this.zzb.zzi().zzb());
        }
        if (this.zzc && TextUtils.isEmpty(zzbg.zzd())) {
            zzbk zze = this.zzb.zze();
            zzbg.zzi(zze.zza());
            zzbg.zzh(zze.zzb());
        }
    }
}
