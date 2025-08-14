package com.google.android.gms.tagmanager;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;

@KeepName
public class TagManagerService extends Service {
    @KeepName
    @Keep
    public static void initialize(@NonNull Context context) {
        zzbo.zze(context);
    }

    @NonNull
    public IBinder onBind(@NonNull Intent intent) {
        return zzbo.zza(this);
    }
}
