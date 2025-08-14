package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class zzpo {
    @VisibleForTesting
    final Map zza = new HashMap();
    private final Context zzb;
    /* access modifiers changed from: private */
    public final zzqa zzc;
    private final Clock zzd;
    private final Map zze;

    public zzpo(Context context) {
        HashMap hashMap = new HashMap();
        zzqa zzqa = new zzqa(context);
        Clock instance = DefaultClock.getInstance();
        this.zzb = context.getApplicationContext();
        this.zzd = instance;
        this.zzc = zzqa;
        this.zze = hashMap;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzb(zzpt zzpt, List list, int i10, zzpl zzpl, @Nullable zzgu zzgu) {
        int i11;
        long j10;
        List list2 = list;
        if (i10 == 0) {
            zzho.zzd("Starting to fetch a new resource");
            i11 = 0;
        } else {
            i11 = i10;
        }
        if (i11 >= list.size()) {
            String concat = "There is no valid resource for the container: ".concat(String.valueOf(zzpt.zza().zzb()));
            zzho.zzd(concat);
            zzpl.zza(new zzpv(new Status(16, concat), ((Integer) list2.get(i11 - 1)).intValue(), (zzpu) null, (zzqs) null));
            return;
        }
        zzpl zzpl2 = zzpl;
        int intValue = ((Integer) list2.get(i11)).intValue();
        if (intValue == 0) {
            zzph zza2 = zzpt.zza();
            zzpn zzpn = (zzpn) this.zza.get(zza2.zzb());
            if (!zzpt.zza().zzg()) {
                if (zzpn != null) {
                    j10 = zzpn.zza();
                } else {
                    j10 = this.zzc.zza(zza2.zzb());
                }
                if (j10 + 900000 >= this.zzd.currentTimeMillis()) {
                    zzb(zzpt, list, i11 + 1, zzpl, zzgu);
                    return;
                }
            }
            zzqg zzqg = (zzqg) this.zze.get(zzpt.zzc());
            if (zzqg == null) {
                zzqg = new zzqg();
                this.zze.put(zzpt.zzc(), zzqg);
            }
            zzqg zzqg2 = zzqg;
            String zzb2 = zza2.zzb();
            zzho.zzd("Attempting to fetch container " + zzb2 + " from network");
            zzpt zzpt2 = zzpt;
            zzqg2.zza(this.zzb, zzpt2, 0, new zzpm(this, 0, zzpt, zzps.zza, list, i11, zzpl, zzgu));
        } else if (intValue == 1) {
            zzph zza3 = zzpt.zza();
            String zzb3 = zza3.zzb();
            zzho.zzd("Attempting to fetch container " + zzb3 + " from a saved resource");
            this.zzc.zze(zza3.zzd(), new zzpm(this, 1, zzpt, zzps.zza, list, i11, zzpl, (zzgu) null));
        } else if (intValue == 2) {
            zzph zza4 = zzpt.zza();
            String zzb4 = zza4.zzb();
            zzho.zzd("Attempting to fetch container " + zzb4 + " from the default resource");
            this.zzc.zzc(zza4.zzd(), zza4.zzc(), new zzpm(this, 2, zzpt, zzps.zza, list, i11, zzpl, (zzgu) null));
        } else {
            throw new UnsupportedOperationException("Unknown fetching source: " + i11);
        }
    }

    public final void zzc(String str, @Nullable String str2, @Nullable String str3, List list, zzpl zzpl, zzgu zzgu) {
        boolean z10;
        Preconditions.checkArgument(!list.isEmpty());
        zzpt zzpt = new zzpt();
        zzhv zza2 = zzhv.zza();
        if (zza2.zzd()) {
            String str4 = str;
            if (str.equals(zza2.zzc())) {
                z10 = true;
                zzpt.zzb(new zzph(str, str2, str3, z10, zzhv.zza().zzb(), ""));
                zzb(zzpt, Collections.unmodifiableList(list), 0, zzpl, zzgu);
            }
        } else {
            String str5 = str;
        }
        z10 = false;
        zzpt.zzb(new zzph(str, str2, str3, z10, zzhv.zza().zzb(), ""));
        zzb(zzpt, Collections.unmodifiableList(list), 0, zzpl, zzgu);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzd(Status status, zzpu zzpu) {
        String zzb2 = zzpu.zzb().zzb();
        zzqj zzc2 = zzpu.zzc();
        if (this.zza.containsKey(zzb2)) {
            zzpn zzpn = (zzpn) this.zza.get(zzb2);
            zzpn.zzc(this.zzd.currentTimeMillis());
            if (status == Status.RESULT_SUCCESS) {
                zzpn.zzd(status);
                zzpn.zzb(zzc2);
                return;
            }
            return;
        }
        this.zza.put(zzb2, new zzpn(status, zzc2, this.zzd.currentTimeMillis()));
    }
}
