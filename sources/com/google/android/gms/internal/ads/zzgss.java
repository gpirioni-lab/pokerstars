package com.google.android.gms.internal.ads;

final class zzgss implements zzgtu {
    private static final zzgsy zza = new zzgsq();
    private final zzgsy zzb;

    public zzgss() {
        zzgsy zzgsy;
        zzgsy[] zzgsyArr = new zzgsy[2];
        zzgsyArr[0] = zzgrl.zza();
        try {
            zzgsy = (zzgsy) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            zzgsy = zza;
        }
        zzgsyArr[1] = zzgsy;
        zzgsr zzgsr = new zzgsr(zzgsyArr);
        byte[] bArr = zzgsa.zzd;
        this.zzb = zzgsr;
    }

    private static boolean zzb(zzgsx zzgsx) {
        return zzgsx.zzc() + -1 != 1;
    }

    public final zzgtt zza(Class cls) {
        Class<zzgrq> cls2 = zzgrq.class;
        zzgtv.zzr(cls);
        zzgsx zzb2 = this.zzb.zzb(cls);
        if (zzb2.zzb()) {
            if (cls2.isAssignableFrom(cls)) {
                return zzgte.zzc(zzgtv.zzn(), zzgrf.zzb(), zzb2.zza());
            }
            return zzgte.zzc(zzgtv.zzm(), zzgrf.zza(), zzb2.zza());
        } else if (cls2.isAssignableFrom(cls)) {
            if (zzb(zzb2)) {
                return zzgtd.zzl(cls, zzb2, zzgtg.zzb(), zzgso.zze(), zzgtv.zzn(), zzgrf.zzb(), zzgsw.zzb());
            }
            return zzgtd.zzl(cls, zzb2, zzgtg.zzb(), zzgso.zze(), zzgtv.zzn(), (zzgrd) null, zzgsw.zzb());
        } else if (zzb(zzb2)) {
            return zzgtd.zzl(cls, zzb2, zzgtg.zza(), zzgso.zzd(), zzgtv.zzm(), zzgrf.zza(), zzgsw.zza());
        } else {
            return zzgtd.zzl(cls, zzb2, zzgtg.zza(), zzgso.zzd(), zzgtv.zzm(), (zzgrd) null, zzgsw.zza());
        }
    }
}
