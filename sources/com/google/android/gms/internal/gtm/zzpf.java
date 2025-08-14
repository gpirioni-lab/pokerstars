package com.google.android.gms.internal.gtm;

import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

public final class zzpf extends zzjy {
    private final zzhc zza;

    public zzpf(zzhc zzhc) {
        this.zza = zzhc;
    }

    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        boolean z11;
        zzrd zzrd2;
        boolean z12 = true;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzqz zzqz = zzqzArr[0];
        Preconditions.checkArgument(!(zzqz instanceof zzrd));
        if (length > 1) {
            zzrd = zzqzArr[1];
        } else {
            zzrd = zzrd.zze;
        }
        zzrd zzrd3 = zzrd.zze;
        if (zzrd == zzrd3 || (zzrd instanceof zzrg)) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        if (length > 2) {
            zzrd2 = zzqzArr[2];
        } else {
            zzrd2 = zzrd3;
        }
        if (zzrd2 != zzrd3 && (zzrd2 instanceof zzrd)) {
            z12 = false;
        }
        Preconditions.checkArgument(z12);
        Uri.Builder buildUpon = Uri.parse(zzjx.zzd(zzqz)).buildUpon();
        if (zzrd != zzrd3) {
            for (zzqz zzqz2 : ((zzrg) zzrd).zzk()) {
                Preconditions.checkArgument(zzqz2 instanceof zzrh);
                for (Map.Entry entry : ((zzrh) zzqz2).zzi().entrySet()) {
                    buildUpon.appendQueryParameter(((String) entry.getKey()).toString(), zzjx.zzd(zzrl.zzc(zzie, (zzqz) entry.getValue())));
                }
            }
        }
        String uri = buildUpon.build().toString();
        zzrd zzrd4 = zzrd.zze;
        if (zzrd2 == zzrd4) {
            ((zzgx) this.zza).zzb(uri, (String) null, (String) null, (Map) null, (String) null);
            zzho.zzd("SendPixel: url = ".concat(String.valueOf(uri)));
        } else {
            String zzd = zzjx.zzd(zzrd2);
            ((zzgx) this.zza).zzb(uri, (String) null, zzd, (Map) null, (String) null);
            zzho.zzd("SendPixel: url = " + uri + ", uniqueId = " + zzd);
        }
        return zzrd4;
    }
}
