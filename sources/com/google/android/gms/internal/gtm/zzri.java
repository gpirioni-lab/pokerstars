package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;

public final class zzri extends zzqz {
    private final String zzb;
    private final List zzc;

    public zzri(String str, List list) {
        Preconditions.checkNotNull(str, "Instruction name must be a string.");
        Preconditions.checkNotNull(list);
        this.zzb = str;
        this.zzc = list;
    }

    /* renamed from: toString */
    public final String zzc() {
        String str = this.zzb;
        String obj = this.zzc.toString();
        return StyleConstants.SpecialSymbols.WILD_CARD + str + ": " + obj;
    }

    public final String zzi() {
        return this.zzb;
    }

    public final List zzj() {
        return this.zzc;
    }
}
