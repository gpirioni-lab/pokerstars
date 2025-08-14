package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zzxd;
import com.google.android.gms.internal.gtm.zzxj;
import java.io.IOException;

public class zzxd<MessageType extends zzxj<MessageType, BuilderType>, BuilderType extends zzxd<MessageType, BuilderType>> extends zztk<MessageType, BuilderType> {
    protected zzxj zza;
    private final zzxj zzb;

    protected zzxd(MessageType messagetype) {
        this.zzb = messagetype;
        if (!messagetype.zzaq()) {
            this.zza = messagetype.zzad();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zza(Object obj, Object obj2) {
        zzzd.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    public final zzxd zzA(zzxj zzxj) {
        if (!this.zzb.equals(zzxj)) {
            if (!this.zza.zzaq()) {
                zzH();
            }
            zza(this.zza, zzxj);
        }
        return this;
    }

    /* renamed from: zzB */
    public final MessageType zzD() {
        MessageType zzC = zzE();
        if (zzC.zzay()) {
            return zzC;
        }
        throw new zzzx(zzC);
    }

    /* renamed from: zzC */
    public MessageType zzE() {
        if (!this.zza.zzaq()) {
            return this.zza;
        }
        this.zza.zzal();
        return this.zza;
    }

    /* access modifiers changed from: protected */
    public final void zzG() {
        if (!this.zza.zzaq()) {
            zzH();
        }
    }

    /* access modifiers changed from: protected */
    public void zzH() {
        zzxj zzad = this.zzb.zzad();
        zza(zzad, this.zza);
        this.zza = zzad;
    }

    public final /* synthetic */ zzyu zzax() {
        return this.zzb;
    }

    public final boolean zzay() {
        return zzxj.zzap(this.zza, false);
    }

    /* access modifiers changed from: protected */
    public final /* synthetic */ zztk zzw(zztl zztl) {
        zzA((zzxj) zztl);
        return this;
    }

    public final /* bridge */ /* synthetic */ zzyt zzy(zzuj zzuj, zzwt zzwt) throws IOException {
        if (!this.zza.zzaq()) {
            zzH();
        }
        try {
            zzzd.zza().zzb(this.zza.getClass()).zzh(this.zza, zzuk.zzq(zzuj), zzwt);
            return this;
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof IOException) {
                throw ((IOException) e10.getCause());
            }
            throw e10;
        }
    }

    /* renamed from: zzz */
    public final zzxd zzv() {
        zzxd zzxd = (zzxd) this.zzb.zzb(5, (Object) null, (Object) null);
        zzxd.zza = zzE();
        return zzxd;
    }
}
