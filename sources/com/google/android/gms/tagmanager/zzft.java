package com.google.android.gms.tagmanager;

final class zzft extends Number implements Comparable {
    private double zza;
    private long zzb;
    private final boolean zzc = false;

    private zzft(double d10) {
        this.zza = d10;
    }

    public static zzft zzc(Double d10) {
        return new zzft(d10.doubleValue());
    }

    public static zzft zzd(long j10) {
        return new zzft(j10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        return new com.google.android.gms.tagmanager.zzft(java.lang.Double.parseDouble(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.valueOf(r3).concat(" is not a valid TypedNumber"));
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x000a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.tagmanager.zzft zze(java.lang.String r3) throws java.lang.NumberFormatException {
        /*
            com.google.android.gms.tagmanager.zzft r0 = new com.google.android.gms.tagmanager.zzft     // Catch:{ NumberFormatException -> 0x000a }
            long r1 = java.lang.Long.parseLong(r3)     // Catch:{ NumberFormatException -> 0x000a }
            r0.<init>((long) r1)     // Catch:{ NumberFormatException -> 0x000a }
            return r0
        L_0x000a:
            com.google.android.gms.tagmanager.zzft r0 = new com.google.android.gms.tagmanager.zzft     // Catch:{ NumberFormatException -> 0x0014 }
            double r1 = java.lang.Double.parseDouble(r3)     // Catch:{ NumberFormatException -> 0x0014 }
            r0.<init>((double) r1)     // Catch:{ NumberFormatException -> 0x0014 }
            return r0
        L_0x0014:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = " is not a valid TypedNumber"
            java.lang.String r3 = r3.concat(r1)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzft.zze(java.lang.String):com.google.android.gms.tagmanager.zzft");
    }

    public final byte byteValue() {
        return (byte) ((int) zzb());
    }

    public final double doubleValue() {
        return this.zzc ? (double) this.zzb : this.zza;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzft) && compareTo((zzft) obj) == 0;
    }

    public final float floatValue() {
        return (float) doubleValue();
    }

    public final int hashCode() {
        return new Long(zzb()).hashCode();
    }

    public final int intValue() {
        return (int) zzb();
    }

    public final long longValue() {
        return zzb();
    }

    public final short shortValue() {
        return (short) ((int) zzb());
    }

    public final String toString() {
        return this.zzc ? Long.toString(this.zzb) : Double.toString(this.zza);
    }

    /* renamed from: zza */
    public final int compareTo(zzft zzft) {
        if (!this.zzc || !zzft.zzc) {
            return Double.compare(doubleValue(), zzft.doubleValue());
        }
        return new Long(this.zzb).compareTo(Long.valueOf(zzft.zzb));
    }

    public final long zzb() {
        return this.zzc ? this.zzb : (long) this.zza;
    }

    public final boolean zzf() {
        return !this.zzc;
    }

    public final boolean zzg() {
        return this.zzc;
    }

    private zzft(long j10) {
        this.zzb = j10;
    }
}
