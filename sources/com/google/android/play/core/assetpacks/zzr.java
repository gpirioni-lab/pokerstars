package com.google.android.play.core.assetpacks;

import com.google.android.play.core.internal.zzcr;
import com.google.android.play.core.internal.zzcs;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class zzr implements zzcs {
    public final /* synthetic */ Object zza() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(zzn.zza);
        zzcr.zza(newSingleThreadExecutor);
        return newSingleThreadExecutor;
    }
}
