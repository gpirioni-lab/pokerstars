package com.google.android.gms.internal.ads;

final class zzgsr implements zzgsy {
    private final zzgsy[] zza;

    zzgsr(zzgsy... zzgsyArr) {
        this.zza = zzgsyArr;
    }

    public final zzgsx zzb(Class cls) {
        zzgsy[] zzgsyArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zzgsy zzgsy = zzgsyArr[i10];
            if (zzgsy.zzc(cls)) {
                return zzgsy.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public final boolean zzc(Class cls) {
        zzgsy[] zzgsyArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzgsyArr[i10].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
