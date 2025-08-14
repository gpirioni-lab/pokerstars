package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class zzflb implements Continuation {
    public final /* synthetic */ zzanh zza;
    public final /* synthetic */ int zzb;

    public /* synthetic */ zzflb(zzanh zzanh, int i10) {
        this.zza = zzanh;
        this.zzb = i10;
    }

    public final Object then(Task task) {
        zzanh zzanh = this.zza;
        int i10 = this.zzb;
        int i11 = zzflc.zza;
        if (!task.isSuccessful()) {
            return Boolean.FALSE;
        }
        zzfnd zza2 = ((zzfne) task.getResult()).zza(((zzanl) zzanh.zzal()).zzax());
        zza2.zza(i10);
        zza2.zzc();
        return Boolean.TRUE;
    }
}
