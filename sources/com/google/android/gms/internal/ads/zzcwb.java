package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzdm;
import com.google.android.gms.ads.internal.client.zzu;
import com.google.android.gms.ads.internal.zzt;
import java.util.List;
import org.json.JSONException;

public final class zzcwb extends zzdm {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;
    private final zzeds zzh;
    private final Bundle zzi;

    public zzcwb(zzfbe zzfbe, String str, zzeds zzeds, zzfbi zzfbi, String str2) {
        String str3;
        String str4;
        String str5;
        String str6 = null;
        if (zzfbe == null) {
            str3 = null;
        } else {
            str3 = zzfbe.zzac;
        }
        this.zzb = str3;
        this.zzc = str2;
        if (zzfbi == null) {
            str4 = null;
        } else {
            str4 = zzfbi.zzb;
        }
        this.zzd = str4;
        if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
            try {
                str6 = zzfbe.zzw.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.zza = str6 != null ? str6 : str;
        this.zze = zzeds.zzc();
        this.zzh = zzeds;
        this.zzf = zzt.zzB().currentTimeMillis() / 1000;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzgI)).booleanValue() || zzfbi == null) {
            this.zzi = new Bundle();
        } else {
            this.zzi = zzfbi.zzj;
        }
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zziQ)).booleanValue() || zzfbi == null || TextUtils.isEmpty(zzfbi.zzh)) {
            str5 = "";
        } else {
            str5 = zzfbi.zzh;
        }
        this.zzg = str5;
    }

    public final long zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzg;
    }

    public final Bundle zze() {
        return this.zzi;
    }

    @Nullable
    public final zzu zzf() {
        zzeds zzeds = this.zzh;
        if (zzeds != null) {
            return zzeds.zza();
        }
        return null;
    }

    public final String zzg() {
        return this.zza;
    }

    public final String zzh() {
        return this.zzc;
    }

    public final String zzi() {
        return this.zzb;
    }

    public final List zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzd;
    }
}
