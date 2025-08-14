package com.google.android.gms.internal.gtm;

final class zzym implements zzzi {
    private static final zzys zza = new zzyk();
    private final zzys zzb;

    public zzym() {
        zzys zzys;
        zzys[] zzysArr = new zzys[2];
        zzysArr[0] = zzxc.zza();
        try {
            zzys = (zzys) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke((Object) null, new Object[0]);
        } catch (Exception unused) {
            zzys = zza;
        }
        zzysArr[1] = zzys;
        zzyl zzyl = new zzyl(zzysArr);
        byte[] bArr = zzxs.zzd;
        this.zzb = zzyl;
    }

    private static boolean zzb(zzyr zzyr) {
        return zzyr.zzc() + -1 != 1;
    }

    public final zzzh zza(Class cls) {
        Class<zzxj> cls2 = zzxj.class;
        zzzj.zzE(cls);
        zzyr zzb2 = this.zzb.zzb(cls);
        if (zzb2.zzb()) {
            if (cls2.isAssignableFrom(cls)) {
                return zzyy.zzc(zzzj.zzz(), zzww.zzb(), zzb2.zza());
            }
            return zzyy.zzc(zzzj.zzy(), zzww.zza(), zzb2.zza());
        } else if (cls2.isAssignableFrom(cls)) {
            if (zzb(zzb2)) {
                return zzyx.zzl(cls, zzb2, zzzb.zzb(), zzyi.zze(), zzzj.zzz(), zzww.zzb(), zzyq.zzb());
            }
            return zzyx.zzl(cls, zzb2, zzzb.zzb(), zzyi.zze(), zzzj.zzz(), (zzwu) null, zzyq.zzb());
        } else if (zzb(zzb2)) {
            return zzyx.zzl(cls, zzb2, zzzb.zza(), zzyi.zzd(), zzzj.zzy(), zzww.zza(), zzyq.zza());
        } else {
            return zzyx.zzl(cls, zzb2, zzzb.zza(), zzyi.zzd(), zzzj.zzy(), (zzwu) null, zzyq.zza());
        }
    }
}
