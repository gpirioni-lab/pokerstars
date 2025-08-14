package com.google.android.gms.internal.gtm;

public final class zzzx extends RuntimeException {
    public zzzx(zzyu zzyu) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzxu zza() {
        return new zzxu(getMessage());
    }
}
