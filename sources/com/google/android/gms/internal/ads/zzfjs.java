package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzfjs implements zzfjq {
    private final zzfjq zza;

    public zzfjs(zzfjq zzfjq) {
        this.zza = zzfjq;
    }

    public final JSONObject zza(View view) {
        boolean z10 = false;
        JSONObject zza2 = zzfjz.zza(0, 0, 0, 0);
        int zzb = zzfkc.zzb();
        int i10 = zzb - 1;
        if (zzb != 0) {
            if (i10 == 0) {
                z10 = true;
            }
            try {
                zza2.put("noOutputDevice", z10);
            } catch (JSONException e10) {
                zzfka.zza("Error with setting output device status", e10);
            }
            return zza2;
        }
        throw null;
    }

    public final void zzb(View view, JSONObject jSONObject, zzfjp zzfjp, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        zzfjh zza2 = zzfjh.zza();
        if (zza2 != null) {
            Collection<zzfit> zzb = zza2.zzb();
            int size = zzb.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            for (zzfit zzf : zzb) {
                View zzf2 = zzf.zzf();
                if (zzf2 != null && zzf2.isAttachedToWindow() && zzf2.isShown()) {
                    View view2 = zzf2;
                    while (true) {
                        if (view2 != null) {
                            if (view2.getAlpha() == 0.0f) {
                                break;
                            }
                            ViewParent parent = view2.getParent();
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            } else {
                                view2 = null;
                            }
                        } else {
                            View rootView = zzf2.getRootView();
                            if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                identityHashMap.put(rootView, rootView);
                                float zza3 = zzfkf.zza(rootView);
                                int size2 = arrayList.size();
                                while (size2 > 0) {
                                    int i10 = size2 - 1;
                                    if (zzfkf.zza((View) arrayList.get(i10)) <= zza3) {
                                        break;
                                    }
                                    size2 = i10;
                                }
                                arrayList.add(size2, rootView);
                            }
                        }
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i11 = 0; i11 < size3; i11++) {
            zzfjp.zza((View) arrayList.get(i11), this.zza, jSONObject, z11);
        }
    }
}
