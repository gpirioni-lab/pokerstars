package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Map;

public final class zzni extends zzjy {
    private final zznh zza;

    public zzni(zznh zznh) {
        this.zza = zznh;
    }

    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        Preconditions.checkNotNull(zzqzArr);
        int length = zzqzArr.length;
        if (length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        String zzk = zzqzArr[0].zzk();
        HashMap hashMap = new HashMap();
        if (length >= 2 && (zzrd = zzqzArr[1]) != zzrd.zze) {
            Preconditions.checkArgument(zzrd instanceof zzrh);
            for (Map.Entry entry : zzqzArr[1].zzi().entrySet()) {
                Preconditions.checkState(!(entry.getValue() instanceof zzri));
                Preconditions.checkState(!zzrl.zzi((zzqz) entry.getValue()));
                hashMap.put((String) entry.getKey(), ((zzqz) entry.getValue()).zzc());
            }
        }
        return zzrl.zzb(this.zza.zza(zzk, hashMap));
    }
}
