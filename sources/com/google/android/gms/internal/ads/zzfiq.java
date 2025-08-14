package com.google.android.gms.internal.ads;

import org.json.JSONObject;

public final class zzfiq {
    private final zzfiy zza;
    private final zzfiy zzb;
    private final zzfiu zzc;
    private final zzfix zzd;

    private zzfiq(zzfiu zzfiu, zzfix zzfix, zzfiy zzfiy, zzfiy zzfiy2, boolean z10) {
        this.zzc = zzfiu;
        this.zzd = zzfix;
        this.zza = zzfiy;
        if (zzfiy2 == null) {
            this.zzb = zzfiy.NONE;
        } else {
            this.zzb = zzfiy2;
        }
    }

    public static zzfiq zza(zzfiu zzfiu, zzfix zzfix, zzfiy zzfiy, zzfiy zzfiy2, boolean z10) {
        zzfke.zzb(zzfix, "ImpressionType is null");
        zzfke.zzb(zzfiy, "Impression owner is null");
        if (zzfiy == zzfiy.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        } else if (zzfiu == zzfiu.DEFINED_BY_JAVASCRIPT && zzfiy == zzfiy.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        } else if (zzfix != zzfix.DEFINED_BY_JAVASCRIPT || zzfiy != zzfiy.NATIVE) {
            return new zzfiq(zzfiu, zzfix, zzfiy, zzfiy2, true);
        } else {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    public final JSONObject zzb() {
        JSONObject jSONObject = new JSONObject();
        zzfjz.zze(jSONObject, "impressionOwner", this.zza);
        zzfjz.zze(jSONObject, "mediaEventsOwner", this.zzb);
        zzfjz.zze(jSONObject, "creativeType", this.zzc);
        zzfjz.zze(jSONObject, "impressionType", this.zzd);
        zzfjz.zze(jSONObject, "isolateVerificationScripts", Boolean.TRUE);
        return jSONObject;
    }
}
