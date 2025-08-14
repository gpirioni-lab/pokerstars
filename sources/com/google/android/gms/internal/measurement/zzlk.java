package com.google.android.gms.internal.measurement;

import java.util.Iterator;

final class zzlk extends zzls {
    private final /* synthetic */ zzlg zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private zzlk(zzlg zzlg) {
        super(zzlg);
        this.zza = zzlg;
    }

    public final Iterator iterator() {
        return new zzli(this.zza);
    }
}
