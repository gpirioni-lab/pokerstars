package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzvs {
    public static final zzvs zza = new zzvs(new zzcy[0]);
    public static final zzn zzb = zzvr.zza;
    private static final String zzd = Integer.toString(0, 36);
    public final int zzc;
    private final zzfud zze;
    private int zzf;

    public zzvs(zzcy... zzcyArr) {
        this.zze = zzfud.zzk(zzcyArr);
        this.zzc = zzcyArr.length;
        int i10 = 0;
        while (i10 < this.zze.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.zze.size(); i12++) {
                if (((zzcy) this.zze.get(i10)).equals(this.zze.get(i12))) {
                    zzes.zzd("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzvs.class == obj.getClass()) {
            zzvs zzvs = (zzvs) obj;
            if (this.zzc != zzvs.zzc || !this.zze.equals(zzvs.zze)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzf;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = this.zze.hashCode();
        this.zzf = hashCode;
        return hashCode;
    }

    public final int zza(zzcy zzcy) {
        int indexOf = this.zze.indexOf(zzcy);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final zzcy zzb(int i10) {
        return (zzcy) this.zze.get(i10);
    }
}
