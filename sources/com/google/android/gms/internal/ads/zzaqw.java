package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public final class zzaqw extends zzaqv {
    protected zzaqw(Context context, String str, boolean z10) {
        super(context, str, z10);
    }

    public static zzaqw zzt(String str, Context context, boolean z10) {
        zzaqv.zzr(context, false);
        return new zzaqw(context, str, false);
    }

    @Deprecated
    public static zzaqw zzu(String str, Context context, boolean z10, int i10) {
        zzaqv.zzr(context, z10);
        return new zzaqw(context, str, z10);
    }

    /* access modifiers changed from: protected */
    public final List zzp(zzary zzary, Context context, zzanv zzanv, zzano zzano) {
        if (zzary.zzk() == null || !this.zzu) {
            return super.zzp(zzary, context, zzanv, (zzano) null);
        }
        int zza = zzary.zza();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(super.zzp(zzary, context, zzanv, (zzano) null));
        arrayList.add(new zzasq(zzary, "9mv9Ihk+HlE8P3WJWSjhrxWrdB7cEu1gaxdteA5kBJ6DKumpWYk1Q5Vf8aocVg4i", "s7rU1m4XsqJ83s2reIjdkboWJYkg+gYouDrDcn3Ghpw=", zzanv, zza, 24));
        return arrayList;
    }
}
