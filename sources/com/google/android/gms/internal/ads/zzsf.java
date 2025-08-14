package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzsf implements zzso {
    public static final /* synthetic */ zzsf zza = new zzsf();

    private /* synthetic */ zzsf() {
    }

    public final int zza(Object obj) {
        int i10 = zzsp.zza;
        String str = ((zzrw) obj).zza;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        if (zzfk.zza >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
            return 0;
        }
        return -1;
    }
}
