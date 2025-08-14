package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

public final class zzwp extends zzdc {
    /* access modifiers changed from: private */
    public boolean zza;
    /* access modifiers changed from: private */
    public boolean zzb;
    /* access modifiers changed from: private */
    public boolean zzc;
    /* access modifiers changed from: private */
    public boolean zzd;
    /* access modifiers changed from: private */
    public boolean zze;
    /* access modifiers changed from: private */
    public boolean zzf;
    /* access modifiers changed from: private */
    public final SparseArray zzg;
    /* access modifiers changed from: private */
    public final SparseBooleanArray zzh;

    @Deprecated
    public zzwp() {
        this.zzg = new SparseArray();
        this.zzh = new SparseBooleanArray();
        zzv();
    }

    private final void zzv() {
        this.zza = true;
        this.zzb = true;
        this.zzc = true;
        this.zzd = true;
        this.zze = true;
        this.zzf = true;
    }

    public final /* synthetic */ zzdc zze(int i10, int i11, boolean z10) {
        super.zze(i10, i11, true);
        return this;
    }

    public final zzwp zzo(int i10, boolean z10) {
        if (this.zzh.get(i10) == z10) {
            return this;
        }
        if (z10) {
            this.zzh.put(i10, true);
        } else {
            this.zzh.delete(i10);
        }
        return this;
    }

    public zzwp(Context context) {
        super.zzd(context);
        Point zzs = zzfk.zzs(context);
        zze(zzs.x, zzs.y, true);
        this.zzg = new SparseArray();
        this.zzh = new SparseBooleanArray();
        zzv();
    }

    /* synthetic */ zzwp(zzwr zzwr, zzwo zzwo) {
        super(zzwr);
        this.zza = zzwr.zzH;
        this.zzb = zzwr.zzJ;
        this.zzc = zzwr.zzL;
        this.zzd = zzwr.zzQ;
        this.zze = zzwr.zzR;
        this.zzf = zzwr.zzT;
        SparseArray zza2 = zzwr.zzam;
        SparseArray sparseArray = new SparseArray();
        for (int i10 = 0; i10 < zza2.size(); i10++) {
            sparseArray.put(zza2.keyAt(i10), new HashMap((Map) zza2.valueAt(i10)));
        }
        this.zzg = sparseArray;
        this.zzh = zzwr.zzan.clone();
    }
}
