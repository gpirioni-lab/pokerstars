package com.google.android.gms.internal.gtm;

public class zzxe extends zzxd implements zzyv {
    protected zzxe(zzxf zzxf) {
        super(zzxf);
    }

    /* access modifiers changed from: protected */
    public final void zzH() {
        super.zzH();
        if (((zzxf) this.zza).zza != zzwy.zze()) {
            zzxf zzxf = (zzxf) this.zza;
            zzxf.zza = zzxf.zza.clone();
        }
    }

    /* renamed from: zzJ */
    public final zzxf zzE() {
        if (!((zzxf) this.zza).zzaq()) {
            return (zzxf) this.zza;
        }
        ((zzxf) this.zza).zza.zzi();
        return (zzxf) super.zzE();
    }
}
