package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class zzagh extends zzagj {
    public final long zza;
    public final List zzb = new ArrayList();
    public final List zzc = new ArrayList();

    public zzagh(int i10, long j10) {
        super(i10);
        this.zza = j10;
    }

    public final String toString() {
        String zzf = zzagj.zzf(this.zzd);
        String arrays = Arrays.toString(this.zzb.toArray());
        String arrays2 = Arrays.toString(this.zzc.toArray());
        return zzf + " leaves: " + arrays + " containers: " + arrays2;
    }

    @Nullable
    public final zzagh zza(int i10) {
        int size = this.zzc.size();
        for (int i11 = 0; i11 < size; i11++) {
            zzagh zzagh = (zzagh) this.zzc.get(i11);
            if (zzagh.zzd == i10) {
                return zzagh;
            }
        }
        return null;
    }

    @Nullable
    public final zzagi zzb(int i10) {
        int size = this.zzb.size();
        for (int i11 = 0; i11 < size; i11++) {
            zzagi zzagi = (zzagi) this.zzb.get(i11);
            if (zzagi.zzd == i10) {
                return zzagi;
            }
        }
        return null;
    }

    public final void zzc(zzagh zzagh) {
        this.zzc.add(zzagh);
    }

    public final void zzd(zzagi zzagi) {
        this.zzb.add(zzagi);
    }
}
