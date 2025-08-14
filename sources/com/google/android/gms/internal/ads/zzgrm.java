package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgrm;
import com.google.android.gms.internal.ads.zzgrq;
import java.io.IOException;

public class zzgrm<MessageType extends zzgrq<MessageType, BuilderType>, BuilderType extends zzgrm<MessageType, BuilderType>> extends zzgpq<MessageType, BuilderType> {
    protected zzgrq zza;
    private final zzgrq zzb;

    protected zzgrm(MessageType messagetype) {
        this.zzb = messagetype;
        if (!messagetype.zzaY()) {
            this.zza = messagetype.zzaD();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zza(Object obj, Object obj2) {
        zzgti.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    /* renamed from: zzai */
    public final zzgrm zzah() {
        zzgrm zzgrm = (zzgrm) this.zzb.zzb(5, (Object) null, (Object) null);
        zzgrm.zza = zzan();
        return zzgrm;
    }

    public final zzgrm zzaj(zzgrq zzgrq) {
        if (!this.zzb.equals(zzgrq)) {
            if (!this.zza.zzaY()) {
                zzaq();
            }
            zza(this.zza, zzgrq);
        }
        return this;
    }

    public final zzgrm zzak(byte[] bArr, int i10, int i11, zzgrc zzgrc) throws zzgsc {
        if (!this.zza.zzaY()) {
            zzaq();
        }
        try {
            zzgti.zza().zzb(this.zza.getClass()).zzi(this.zza, bArr, 0, i11, new zzgpu(zzgrc));
            return this;
        } catch (zzgsc e10) {
            throw e10;
        } catch (IndexOutOfBoundsException unused) {
            throw zzgsc.zzj();
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        }
    }

    public final MessageType zzal() {
        MessageType zzam = zzan();
        if (zzam.zzaX()) {
            return zzam;
        }
        throw new zzguj(zzam);
    }

    /* renamed from: zzam */
    public MessageType zzan() {
        if (!this.zza.zzaY()) {
            return this.zza;
        }
        this.zza.zzaS();
        return this.zza;
    }

    /* access modifiers changed from: protected */
    public final void zzap() {
        if (!this.zza.zzaY()) {
            zzaq();
        }
    }

    /* access modifiers changed from: protected */
    public void zzaq() {
        zzgrq zzaD = this.zzb.zzaD();
        zza(zzaD, this.zza);
        this.zza = zzaD;
    }

    public final /* synthetic */ zzgta zzbf() {
        throw null;
    }
}
