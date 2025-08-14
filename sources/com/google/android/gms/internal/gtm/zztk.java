package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zztk;
import com.google.android.gms.internal.gtm.zztl;
import java.io.IOException;

public abstract class zztk<MessageType extends zztl<MessageType, BuilderType>, BuilderType extends zztk<MessageType, BuilderType>> implements zzyt {
    /* renamed from: zzv */
    public abstract zztk clone();

    /* access modifiers changed from: protected */
    public abstract zztk zzw(zztl zztl);

    public final /* bridge */ /* synthetic */ zzyt zzx(zzyu zzyu) {
        if (zzax().getClass().isInstance(zzyu)) {
            return zzw((zztl) zzyu);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public /* bridge */ /* synthetic */ zzyt zzy(zzuj zzuj, zzwt zzwt) throws IOException {
        throw null;
    }
}
