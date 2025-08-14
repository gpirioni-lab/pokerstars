package com.google.android.gms.internal.ads;

final class zzfro extends zzfrt {
    final /* synthetic */ zzfrp zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzfro(zzfrp zzfrp, zzfrv zzfrv, CharSequence charSequence) {
        super(zzfrv, charSequence);
        this.zza = zzfrp;
    }

    /* access modifiers changed from: package-private */
    public final int zzc(int i10) {
        return i10 + 1;
    }

    /* access modifiers changed from: package-private */
    public final int zzd(int i10) {
        zzfqt zzfqt = this.zza.zza;
        CharSequence charSequence = this.zzb;
        int length = charSequence.length();
        zzfri.zzb(i10, length, "index");
        while (i10 < length) {
            if (zzfqt.zzb(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }
}
