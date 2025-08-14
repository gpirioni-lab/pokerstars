package com.google.android.gms.internal.ads;

import java.util.Iterator;

final class zzfrs implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzfrv zzb;

    zzfrs(zzfrv zzfrv, CharSequence charSequence) {
        this.zzb = zzfrv;
        this.zza = charSequence;
    }

    public final Iterator iterator() {
        return this.zzb.zzg(this.zza);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        zzfqx.zzb(sb2, this, ", ");
        sb2.append(']');
        return sb2.toString();
    }
}
