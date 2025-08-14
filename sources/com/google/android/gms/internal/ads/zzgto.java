package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

final class zzgto {
    private final ArrayDeque zza = new ArrayDeque();

    private zzgto() {
    }

    static /* bridge */ /* synthetic */ zzgqi zza(zzgto zzgto, zzgqi zzgqi, zzgqi zzgqi2) {
        zzgto.zzb(zzgqi);
        zzgto.zzb(zzgqi2);
        zzgqi zzgqi3 = (zzgqi) zzgto.zza.pop();
        while (!zzgto.zza.isEmpty()) {
            zzgqi3 = new zzgts((zzgqi) zzgto.zza.pop(), zzgqi3);
        }
        return zzgqi3;
    }

    private final void zzb(zzgqi zzgqi) {
        if (zzgqi.zzh()) {
            int zzc = zzc(zzgqi.zzd());
            int zzc2 = zzgts.zzc(zzc + 1);
            if (this.zza.isEmpty() || ((zzgqi) this.zza.peek()).zzd() >= zzc2) {
                this.zza.push(zzgqi);
                return;
            }
            int zzc3 = zzgts.zzc(zzc);
            zzgqi zzgqi2 = (zzgqi) this.zza.pop();
            while (!this.zza.isEmpty() && ((zzgqi) this.zza.peek()).zzd() < zzc3) {
                zzgqi2 = new zzgts((zzgqi) this.zza.pop(), zzgqi2);
            }
            zzgts zzgts = new zzgts(zzgqi2, zzgqi);
            while (!this.zza.isEmpty() && ((zzgqi) this.zza.peek()).zzd() < zzgts.zzc(zzc(zzgts.zzd()) + 1)) {
                zzgts = new zzgts((zzgqi) this.zza.pop(), zzgts);
            }
            this.zza.push(zzgts);
        } else if (zzgqi instanceof zzgts) {
            zzgts zzgts2 = (zzgts) zzgqi;
            zzb(zzgts2.zzd);
            zzb(zzgts2.zze);
        } else {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzgqi.getClass())));
        }
    }

    private static final int zzc(int i10) {
        int binarySearch = Arrays.binarySearch(zzgts.zza, i10);
        return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
    }

    /* synthetic */ zzgto(zzgtn zzgtn) {
    }
}
