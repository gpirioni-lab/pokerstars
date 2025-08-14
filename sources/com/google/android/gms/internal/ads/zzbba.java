package com.google.android.gms.internal.ads;

import android.os.Environment;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzbba implements Callable {
    public static final /* synthetic */ zzbba zza = new zzbba();

    private /* synthetic */ zzbba() {
    }

    public final Object call() {
        return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
    }
}
