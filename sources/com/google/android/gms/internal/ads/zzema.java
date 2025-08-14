package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;

public final class zzema implements zzesj {
    private final zzfyo zza;
    private final zzfyo zzb;
    private final Context zzc;
    private final zzfca zzd;
    @Nullable
    private final View zze;

    public zzema(zzfyo zzfyo, zzfyo zzfyo2, Context context, zzfca zzfca, @Nullable ViewGroup viewGroup) {
        this.zza = zzfyo;
        this.zzb = zzfyo2;
        this.zzc = context;
        this.zzd = zzfca;
        this.zze = viewGroup;
    }

    private final List zze() {
        int i10;
        ArrayList arrayList = new ArrayList();
        View view = this.zze;
        while (view != null) {
            ViewParent parent = view.getParent();
            if (parent == null) {
                break;
            }
            if (parent instanceof ViewGroup) {
                i10 = ((ViewGroup) parent).indexOfChild(view);
            } else {
                i10 = -1;
            }
            Bundle bundle = new Bundle();
            bundle.putString(SessionDescription.ATTR_TYPE, parent.getClass().getName());
            bundle.putInt("index_of_child", i10);
            arrayList.add(bundle);
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return arrayList;
    }

    public final int zza() {
        return 3;
    }

    public final ListenableFuture zzb() {
        zzbbr.zza(this.zzc);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjW)).booleanValue()) {
            return this.zzb.zzb(new zzely(this));
        }
        return this.zza.zzb(new zzelz(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzemb zzc() throws Exception {
        return new zzemb(this.zzc, this.zzd.zze, zze());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzemb zzd() throws Exception {
        return new zzemb(this.zzc, this.zzd.zze, zze());
    }
}
