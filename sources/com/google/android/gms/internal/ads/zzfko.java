package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzfko implements zzfjp {
    private static final zzfko zza = new zzfko();
    private static final Handler zzb = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */
    public static Handler zzc = null;
    /* access modifiers changed from: private */
    public static final Runnable zzd = new zzfkk();
    /* access modifiers changed from: private */
    public static final Runnable zze = new zzfkl();
    private final List zzf = new ArrayList();
    private int zzg;
    private boolean zzh = false;
    private final List zzi = new ArrayList();
    private final zzfjr zzj = new zzfjr();
    private final zzfkh zzk = new zzfkh();
    /* access modifiers changed from: private */
    public final zzfki zzl = new zzfki(new zzfkr());
    private long zzm;

    zzfko() {
    }

    public static zzfko zzd() {
        return zza;
    }

    static /* bridge */ /* synthetic */ void zzg(zzfko zzfko) {
        zzfko.zzg = 0;
        zzfko.zzi.clear();
        zzfko.zzh = false;
        for (zzfit zzfit : zzfjh.zza().zzb()) {
        }
        zzfko.zzm = System.nanoTime();
        zzfko.zzk.zzi();
        long nanoTime = System.nanoTime();
        zzfjq zza2 = zzfko.zzj.zza();
        if (zzfko.zzk.zze().size() > 0) {
            Iterator it = zzfko.zzk.zze().iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                JSONObject zza3 = zza2.zza((View) null);
                View zza4 = zzfko.zzk.zza(str);
                zzfjq zzb2 = zzfko.zzj.zzb();
                String zzc2 = zzfko.zzk.zzc(str);
                if (zzc2 != null) {
                    JSONObject zza5 = zzb2.zza(zza4);
                    zzfjz.zzb(zza5, str);
                    try {
                        zza5.put("notVisibleReason", zzc2);
                    } catch (JSONException e10) {
                        zzfka.zza("Error with setting not visible reason", e10);
                    }
                    zzfjz.zzc(zza3, zza5);
                }
                zzfjz.zzf(zza3);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                zzfko.zzl.zzc(zza3, hashSet, nanoTime);
            }
        }
        if (zzfko.zzk.zzf().size() > 0) {
            JSONObject zza6 = zza2.zza((View) null);
            zzfko.zzk((View) null, zza2, zza6, 1, false);
            zzfjz.zzf(zza6);
            zzfko.zzl.zzd(zza6, zzfko.zzk.zzf(), nanoTime);
        } else {
            zzfko.zzl.zzb();
        }
        zzfko.zzk.zzg();
        long nanoTime2 = System.nanoTime() - zzfko.zzm;
        if (zzfko.zzf.size() > 0) {
            for (zzfkn zzfkn : zzfko.zzf) {
                TimeUnit.NANOSECONDS.toMillis(nanoTime2);
                zzfkn.zzb();
                if (zzfkn instanceof zzfkm) {
                    ((zzfkm) zzfkn).zza();
                }
            }
        }
    }

    private final void zzk(View view, zzfjq zzfjq, JSONObject jSONObject, int i10, boolean z10) {
        zzfjq.zzb(view, jSONObject, this, i10 == 1, z10);
    }

    private static final void zzl() {
        Handler handler = zzc;
        if (handler != null) {
            handler.removeCallbacks(zze);
            zzc = null;
        }
    }

    public final void zza(View view, zzfjq zzfjq, JSONObject jSONObject, boolean z10) {
        int zzk2;
        boolean z11;
        boolean z12;
        if (zzfkf.zzb(view) == null && (zzk2 = this.zzk.zzk(view)) != 3) {
            JSONObject zza2 = zzfjq.zza(view);
            zzfjz.zzc(jSONObject, zza2);
            String zzd2 = this.zzk.zzd(view);
            if (zzd2 != null) {
                zzfjz.zzb(zza2, zzd2);
                try {
                    zza2.put("hasWindowFocus", Boolean.valueOf(this.zzk.zzj(view)));
                } catch (JSONException e10) {
                    zzfka.zza("Error with setting has window focus", e10);
                }
                this.zzk.zzh();
            } else {
                zzfkg zzb2 = this.zzk.zzb(view);
                if (zzb2 != null) {
                    zzfjk zza3 = zzb2.zza();
                    JSONArray jSONArray = new JSONArray();
                    ArrayList zzb3 = zzb2.zzb();
                    int size = zzb3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        jSONArray.put((String) zzb3.get(i10));
                    }
                    try {
                        zza2.put("isFriendlyObstructionFor", jSONArray);
                        zza2.put("friendlyObstructionClass", zza3.zzd());
                        zza2.put("friendlyObstructionPurpose", zza3.zza());
                        zza2.put("friendlyObstructionReason", zza3.zzc());
                    } catch (JSONException e11) {
                        zzfka.zza("Error with setting friendly obstruction", e11);
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z10 || z11) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zzk(view, zzfjq, zza2, zzk2, z12);
            }
            this.zzg++;
        }
    }

    public final void zzh() {
        zzl();
    }

    public final void zzi() {
        if (zzc == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            zzc = handler;
            handler.post(zzd);
            zzc.postDelayed(zze, 200);
        }
    }

    public final void zzj() {
        zzl();
        this.zzf.clear();
        zzb.post(new zzfkj(this));
    }
}
