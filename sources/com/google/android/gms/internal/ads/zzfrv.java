package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class zzfrv {
    /* access modifiers changed from: private */
    public final zzfqt zza;
    private final zzfru zzb;

    private zzfrv(zzfru zzfru) {
        zzfqs zzfqs = zzfqs.zza;
        this.zzb = zzfru;
        this.zza = zzfqs;
    }

    public static zzfrv zzb(int i10) {
        return new zzfrv(new zzfrr(4000));
    }

    public static zzfrv zzc(zzfqt zzfqt) {
        return new zzfrv(new zzfrp(zzfqt));
    }

    /* access modifiers changed from: private */
    public final Iterator zzg(CharSequence charSequence) {
        return this.zzb.zza(this, charSequence);
    }

    public final Iterable zzd(CharSequence charSequence) {
        charSequence.getClass();
        return new zzfrs(this, charSequence);
    }

    public final List zzf(CharSequence charSequence) {
        Iterator zzg = zzg(charSequence);
        ArrayList arrayList = new ArrayList();
        while (zzg.hasNext()) {
            arrayList.add((String) zzg.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
