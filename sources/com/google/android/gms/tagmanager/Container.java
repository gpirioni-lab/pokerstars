package com.google.android.gms.tagmanager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzac;
import com.google.android.gms.internal.gtm.zzai;
import com.google.android.gms.internal.gtm.zzak;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzrv;
import com.google.android.gms.internal.gtm.zzsc;
import com.google.android.gms.internal.gtm.zzsd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@VisibleForTesting
public class Container {
    private final Context zza;
    private final String zzb;
    private final DataLayer zzc;
    private zzet zzd;
    private Map zze = new HashMap();
    private Map zzf = new HashMap();
    private volatile long zzg;
    private volatile String zzh = "";

    public interface FunctionCallMacroCallback {
        @NonNull
        Object getValue(@NonNull String str, @NonNull Map<String, Object> map);
    }

    public interface FunctionCallTagCallback {
        void execute(@NonNull String str, @NonNull Map<String, Object> map);
    }

    Container(Context context, DataLayer dataLayer, String str, long j10, zzak zzak) {
        this.zza = context;
        this.zzc = dataLayer;
        this.zzb = str;
        this.zzg = j10;
        zzac zzc2 = zzak.zzc();
        zzc2.getClass();
        try {
            zzg(zzsd.zzb(zzc2));
        } catch (zzsc e10) {
            Log.e("GoogleTagManager", "Not loading resource: " + zzc2.toString() + " because it is invalid: " + e10.toString());
        }
        if (zzak.zza() != 0) {
            zzai[] zzaiArr = (zzai[]) zzak.zzi().toArray(new zzai[0]);
            zzet zzf2 = zzf();
            if (zzf2 == null) {
                Log.e("GoogleTagManager", "evaluateTags called for closed container.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (zzai add : zzaiArr) {
                arrayList.add(add);
            }
            zzf2.zze(arrayList);
        }
    }

    private final synchronized zzet zzf() {
        return this.zzd;
    }

    private final void zzg(zzrv zzrv) {
        this.zzh = zzrv.zzb();
        zzrv zzrv2 = zzrv;
        zzh(new zzet((Context) Preconditions.checkNotNull(this.zza), zzrv2, (DataLayer) Preconditions.checkNotNull(this.zzc), new zzu(this, (zzt) null), new zzw(this, (zzv) null), new zzdk()));
        if (getBoolean("_gtm.loadEventEnabled")) {
            this.zzc.pushEvent("gtm.load", DataLayer.mapOf("gtm.id", Preconditions.checkNotNull(this.zzb)));
        }
    }

    private final synchronized void zzh(zzet zzet) {
        this.zzd = zzet;
    }

    public boolean getBoolean(@NonNull String str) {
        zzet zzf2 = zzf();
        if (zzf2 == null) {
            Log.e("GoogleTagManager", "getBoolean called for closed container.");
            zzfu.zze().booleanValue();
            return false;
        }
        try {
            return zzfu.zzf(zzfu.zzk((zzam) zzf2.zza(str).zza())).booleanValue();
        } catch (Exception e10) {
            String message = e10.getMessage();
            Log.e("GoogleTagManager", "Calling getBoolean() threw an exception: " + message + " Returning default value.");
            zzfu.zze().booleanValue();
            return false;
        }
    }

    @NonNull
    public String getContainerId() {
        return this.zzb;
    }

    public double getDouble(@NonNull String str) {
        zzet zzf2 = zzf();
        if (zzf2 == null) {
            Log.e("GoogleTagManager", "getDouble called for closed container.");
            return zzfu.zzg().doubleValue();
        }
        try {
            return zzfu.zzh(zzfu.zzk((zzam) zzf2.zza(str).zza())).doubleValue();
        } catch (Exception e10) {
            String message = e10.getMessage();
            Log.e("GoogleTagManager", "Calling getDouble() threw an exception: " + message + " Returning default value.");
            return zzfu.zzg().doubleValue();
        }
    }

    public long getLastRefreshTime() {
        return this.zzg;
    }

    public long getLong(@NonNull String str) {
        zzet zzf2 = zzf();
        if (zzf2 == null) {
            Log.e("GoogleTagManager", "getLong called for closed container.");
            zzfu.zzi().longValue();
            return 0;
        }
        try {
            return zzfu.zzj(zzfu.zzk((zzam) zzf2.zza(str).zza())).longValue();
        } catch (Exception e10) {
            String message = e10.getMessage();
            Log.e("GoogleTagManager", "Calling getLong() threw an exception: " + message + " Returning default value.");
            zzfu.zzi().longValue();
            return 0;
        }
    }

    @NonNull
    public String getString(@NonNull String str) {
        zzet zzf2 = zzf();
        if (zzf2 == null) {
            Log.e("GoogleTagManager", "getString called for closed container.");
            return zzfu.zzl();
        }
        try {
            return zzfu.zzm(zzfu.zzk((zzam) zzf2.zza(str).zza()));
        } catch (Exception e10) {
            String message = e10.getMessage();
            Log.e("GoogleTagManager", "Calling getString() threw an exception: " + message + " Returning default value.");
            return zzfu.zzl();
        }
    }

    public boolean isDefault() {
        return getLastRefreshTime() == 0;
    }

    public void registerFunctionCallMacroCallback(@NonNull String str, @NonNull FunctionCallMacroCallback functionCallMacroCallback) {
        if (functionCallMacroCallback != null) {
            synchronized (this.zze) {
                this.zze.put(str, functionCallMacroCallback);
            }
            return;
        }
        throw new NullPointerException("Macro handler must be non-null");
    }

    public void registerFunctionCallTagCallback(@NonNull String str, @NonNull FunctionCallTagCallback functionCallTagCallback) {
        if (functionCallTagCallback != null) {
            synchronized (this.zzf) {
                this.zzf.put(str, functionCallTagCallback);
            }
            return;
        }
        throw new NullPointerException("Tag callback must be non-null");
    }

    public void unregisterFunctionCallMacroCallback(@NonNull String str) {
        synchronized (this.zze) {
            this.zze.remove(str);
        }
    }

    public void unregisterFunctionCallTagCallback(@NonNull String str) {
        synchronized (this.zzf) {
            this.zzf.remove(str);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final FunctionCallMacroCallback zza(String str) {
        FunctionCallMacroCallback functionCallMacroCallback;
        synchronized (this.zze) {
            functionCallMacroCallback = (FunctionCallMacroCallback) this.zze.get(str);
        }
        return functionCallMacroCallback;
    }

    @VisibleForTesting
    @NonNull
    public final FunctionCallTagCallback zzb(@NonNull String str) {
        FunctionCallTagCallback functionCallTagCallback;
        synchronized (this.zzf) {
            functionCallTagCallback = (FunctionCallTagCallback) this.zzf.get(str);
        }
        return functionCallTagCallback;
    }

    @VisibleForTesting
    @NonNull
    public final String zzc() {
        return this.zzh;
    }

    @VisibleForTesting
    public final void zzd(@NonNull String str) {
        zzet zzf2 = zzf();
        if (zzf2 == null) {
            Log.e("GoogleTagManager", "evaluateTags called for closed container.");
        } else {
            zzf2.zzc(str);
        }
    }

    /* access modifiers changed from: package-private */
    public final void zze() {
        this.zzd = null;
    }

    Container(Context context, DataLayer dataLayer, String str, long j10, zzrv zzrv) {
        this.zza = context;
        this.zzc = dataLayer;
        this.zzb = str;
        this.zzg = 0;
        zzg(zzrv);
    }
}
