package com.google.android.gms.internal.gtm;

public final class zzxh extends zzwr {
    final zzyu zza;
    final Object zzb;
    final zzyu zzc;
    final zzxg zzd;

    zzxh(zzyu zzyu, Object obj, zzyu zzyu2, zzxg zzxg, Class cls) {
        if (zzyu == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        } else if (zzxg.zzc == zzaao.MESSAGE && zzyu2 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        } else {
            this.zza = zzyu;
            this.zzb = obj;
            this.zzc = zzyu2;
            this.zzd = zzxg;
        }
    }

    /* access modifiers changed from: package-private */
    public final Object zza(Object obj) {
        if (this.zzd.zzc.zza() == zzaap.ENUM) {
            return this.zzd.zza.zza(((Integer) obj).intValue());
        }
        return obj;
    }
}
