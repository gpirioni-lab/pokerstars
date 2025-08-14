package com.google.android.gms.internal.ads;

public final class zzcdy extends zzcdu {
    public zzcdy(zzccj zzccj) {
        super(zzccj);
    }

    public final void zzf() {
    }

    public final boolean zzt(String str) {
        String zze = zzbzt.zze(str);
        zzccj zzccj = (zzccj) this.zzc.get();
        if (!(zzccj == null || zze == null)) {
            zzccj.zzt(zze, this);
        }
        zzcaa.zzj("VideoStreamNoopCache is doing nothing.");
        zzg(str, zze, "noop", "Noop cache is a noop.");
        return false;
    }
}
