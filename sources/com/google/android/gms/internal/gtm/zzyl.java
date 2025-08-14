package com.google.android.gms.internal.gtm;

final class zzyl implements zzys {
    private final zzys[] zza;

    zzyl(zzys... zzysArr) {
        this.zza = zzysArr;
    }

    public final zzyr zzb(Class cls) {
        zzys[] zzysArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zzys zzys = zzysArr[i10];
            if (zzys.zzc(cls)) {
                return zzys.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public final boolean zzc(Class cls) {
        zzys[] zzysArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzysArr[i10].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
