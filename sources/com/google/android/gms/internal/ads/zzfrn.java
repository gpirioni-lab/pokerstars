package com.google.android.gms.internal.ads;

final class zzfrn extends zzfre {
    private final Object zza;

    zzfrn(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzfrn) {
            return this.zza.equals(((zzfrn) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        String obj = this.zza.toString();
        return "Optional.of(" + obj + ")";
    }

    public final zzfre zza(zzfqw zzfqw) {
        Object apply = zzfqw.apply(this.zza);
        zzfri.zzc(apply, "the Function passed to Optional.transform() must not return null.");
        return new zzfrn(apply);
    }

    public final Object zzb(Object obj) {
        return this.zza;
    }
}
