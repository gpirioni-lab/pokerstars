package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public final class zzfqi {
    private static final Map zza = new HashMap();
    /* access modifiers changed from: private */
    public final Context zzb;
    /* access modifiers changed from: private */
    public final zzfpx zzc;
    private final String zzd;
    /* access modifiers changed from: private */
    public final List zze = new ArrayList();
    private final Set zzf = new HashSet();
    /* access modifiers changed from: private */
    public final Object zzg = new Object();
    /* access modifiers changed from: private */
    public boolean zzh;
    private final Intent zzi;
    private final WeakReference zzj;
    private final IBinder.DeathRecipient zzk = new zzfqa(this);
    /* access modifiers changed from: private */
    public final AtomicInteger zzl = new AtomicInteger(0);
    /* access modifiers changed from: private */
    @Nullable
    public ServiceConnection zzm;
    /* access modifiers changed from: private */
    @Nullable
    public IInterface zzn;
    private final zzfpf zzo;

    public zzfqi(Context context, zzfpx zzfpx, String str, Intent intent, zzfpf zzfpf, @Nullable zzfqd zzfqd) {
        this.zzb = context;
        this.zzc = zzfpx;
        this.zzd = "OverlayDisplayService";
        this.zzi = intent;
        this.zzo = zzfpf;
        this.zzj = new WeakReference((Object) null);
    }

    public static /* synthetic */ void zzj(zzfqi zzfqi) {
        zzfqi.zzc.zzc("reportBinderDeath", new Object[0]);
        zzfqd zzfqd = (zzfqd) zzfqi.zzj.get();
        if (zzfqd != null) {
            zzfqi.zzc.zzc("calling onBinderDied", new Object[0]);
            zzfqd.zza();
        } else {
            zzfqi.zzc.zzc("%s : Binder has died.", zzfqi.zzd);
            for (zzfpy zzc2 : zzfqi.zze) {
                zzc2.zzc(zzfqi.zzv());
            }
            zzfqi.zze.clear();
        }
        synchronized (zzfqi.zzg) {
            zzfqi.zzw();
        }
    }

    static /* bridge */ /* synthetic */ void zzn(zzfqi zzfqi, TaskCompletionSource taskCompletionSource) {
        zzfqi.zzf.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new zzfpz(zzfqi, taskCompletionSource));
    }

    static /* bridge */ /* synthetic */ void zzp(zzfqi zzfqi, zzfpy zzfpy) {
        if (zzfqi.zzn == null && !zzfqi.zzh) {
            zzfqi.zzc.zzc("Initiate binding to the service.", new Object[0]);
            zzfqi.zze.add(zzfpy);
            zzfqh zzfqh = new zzfqh(zzfqi, (zzfqg) null);
            zzfqi.zzm = zzfqh;
            zzfqi.zzh = true;
            if (!zzfqi.zzb.bindService(zzfqi.zzi, zzfqh, 1)) {
                zzfqi.zzc.zzc("Failed to bind to the service.", new Object[0]);
                zzfqi.zzh = false;
                for (zzfpy zzc2 : zzfqi.zze) {
                    zzc2.zzc(new zzfqj());
                }
                zzfqi.zze.clear();
            }
        } else if (zzfqi.zzh) {
            zzfqi.zzc.zzc("Waiting to bind to the service.", new Object[0]);
            zzfqi.zze.add(zzfpy);
        } else {
            zzfpy.run();
        }
    }

    static /* bridge */ /* synthetic */ void zzq(zzfqi zzfqi) {
        zzfqi.zzc.zzc("linkToDeath", new Object[0]);
        try {
            zzfqi.zzn.asBinder().linkToDeath(zzfqi.zzk, 0);
        } catch (RemoteException e10) {
            zzfqi.zzc.zzb(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void zzr(zzfqi zzfqi) {
        zzfqi.zzc.zzc("unlinkToDeath", new Object[0]);
        zzfqi.zzn.asBinder().unlinkToDeath(zzfqi.zzk, 0);
    }

    private final RemoteException zzv() {
        return new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died."));
    }

    /* access modifiers changed from: private */
    public final void zzw() {
        for (TaskCompletionSource trySetException : this.zzf) {
            trySetException.trySetException(zzv());
        }
        this.zzf.clear();
    }

    public final Handler zzc() {
        Handler handler;
        Map map = zza;
        synchronized (map) {
            if (!map.containsKey(this.zzd)) {
                HandlerThread handlerThread = new HandlerThread(this.zzd, 10);
                handlerThread.start();
                map.put(this.zzd, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) map.get(this.zzd);
        }
        return handler;
    }

    @Nullable
    public final IInterface zze() {
        return this.zzn;
    }

    public final void zzs(zzfpy zzfpy, @Nullable TaskCompletionSource taskCompletionSource) {
        zzc().post(new zzfqb(this, zzfpy.zzb(), taskCompletionSource, zzfpy));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzt(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.zzg) {
            this.zzf.remove(taskCompletionSource);
        }
    }

    public final void zzu() {
        zzc().post(new zzfqc(this));
    }
}
