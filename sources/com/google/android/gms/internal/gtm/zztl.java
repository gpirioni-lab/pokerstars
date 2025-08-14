package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zztk;
import com.google.android.gms.internal.gtm.zztl;
import java.io.IOException;
import java.io.OutputStream;

public abstract class zztl<MessageType extends zztl<MessageType, BuilderType>, BuilderType extends zztk<MessageType, BuilderType>> implements zzyu {
    protected int zzb = 0;

    /* access modifiers changed from: package-private */
    public int zzQ(zzzh zzzh) {
        throw null;
    }

    public final zzud zzR() {
        try {
            int zzX = zzX();
            zzud zzud = zzud.zzb;
            byte[] bArr = new byte[zzX];
            zzum zzum = new zzum(bArr, 0, zzX);
            zzaw(zzum);
            if (zzum.zzb() == 0) {
                return new zzua(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    public final void zzS(OutputStream outputStream) throws IOException {
        int zzX = zzX();
        int i10 = zzuq.zzf;
        if (zzX > 4096) {
            zzX = 4096;
        }
        zzuo zzuo = new zzuo(outputStream, zzX);
        zzaw(zzuo);
        zzuo.zzJ();
    }
}
