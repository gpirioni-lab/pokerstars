package com.google.android.gms.internal.gtm;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tagmanager.zzfu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@VisibleForTesting
public final class zzrx {
    private final List zza = new ArrayList();
    private final Map zzb = new HashMap();
    private String zzc = "";
    private int zzd = 0;

    private zzrx() {
    }

    public final zzrv zza() {
        return new zzrv(this.zza, this.zzb, this.zzc, this.zzd, (zzru) null);
    }

    public final zzrx zzb(zzrr zzrr) {
        String zzm = zzfu.zzm(zzfu.zzk((zzam) zzrr.zzc().get(zzb.INSTANCE_NAME.toString())));
        List list = (List) this.zzb.get(zzm);
        if (list == null) {
            list = new ArrayList();
            this.zzb.put(zzm, list);
        }
        list.add(zzrr);
        return this;
    }

    public final zzrx zzc(zzrz zzrz) {
        this.zza.add(zzrz);
        return this;
    }

    public final zzrx zzd(int i10) {
        this.zzd = i10;
        return this;
    }

    public final zzrx zze(String str) {
        this.zzc = str;
        return this;
    }

    /* synthetic */ zzrx(zzrw zzrw) {
    }
}
