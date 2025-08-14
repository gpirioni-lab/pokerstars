package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class zzwy {
    private static final zzwy zzb = new zzwy(true);
    final zzzu zza = new zzzk(16);
    private boolean zzc;
    private boolean zzd;

    private zzwy() {
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0111, code lost:
        r0 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0114, code lost:
        return r5 + r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int zza(com.google.android.gms.internal.gtm.zzaao r4, int r5, java.lang.Object r6) {
        /*
            int r5 = r5 << 3
            int r5 = com.google.android.gms.internal.gtm.zzuq.zzD(r5)
            com.google.android.gms.internal.gtm.zzaao r0 = com.google.android.gms.internal.gtm.zzaao.GROUP
            if (r4 != r0) goto L_0x0019
            r0 = r6
            com.google.android.gms.internal.gtm.zzyu r0 = (com.google.android.gms.internal.gtm.zzyu) r0
            byte[] r1 = com.google.android.gms.internal.gtm.zzxs.zzd
            boolean r1 = r0 instanceof com.google.android.gms.internal.gtm.zztm
            if (r1 != 0) goto L_0x0015
            int r5 = r5 + r5
            goto L_0x0019
        L_0x0015:
            com.google.android.gms.internal.gtm.zztm r0 = (com.google.android.gms.internal.gtm.zztm) r0
            r4 = 0
            throw r4
        L_0x0019:
            com.google.android.gms.internal.gtm.zzaap r0 = com.google.android.gms.internal.gtm.zzaap.INT
            int r4 = r4.ordinal()
            r0 = 4
            r1 = 8
            switch(r4) {
                case 0: goto L_0x010c;
                case 1: goto L_0x0106;
                case 2: goto L_0x00fb;
                case 3: goto L_0x00f0;
                case 4: goto L_0x00e5;
                case 5: goto L_0x00df;
                case 6: goto L_0x00d9;
                case 7: goto L_0x00d2;
                case 8: goto L_0x00ba;
                case 9: goto L_0x00b3;
                case 10: goto L_0x009d;
                case 11: goto L_0x0086;
                case 12: goto L_0x007a;
                case 13: goto L_0x005e;
                case 14: goto L_0x0057;
                case 15: goto L_0x0050;
                case 16: goto L_0x003f;
                case 17: goto L_0x002d;
                default: goto L_0x0025;
            }
        L_0x0025:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "There is no way to get here, but the compiler thinks otherwise."
            r4.<init>(r5)
            throw r4
        L_0x002d:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            long r2 = r0 + r0
            r4 = 63
            long r0 = r0 >> r4
            long r0 = r0 ^ r2
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzE(r0)
            goto L_0x0113
        L_0x003f:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r6 = r4 + r4
            int r4 = r4 >> 31
            r4 = r4 ^ r6
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0113
        L_0x0050:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.longValue()
            goto L_0x0111
        L_0x0057:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.intValue()
            goto L_0x0113
        L_0x005e:
            boolean r4 = r6 instanceof com.google.android.gms.internal.gtm.zzxl
            if (r4 == 0) goto L_0x006e
            com.google.android.gms.internal.gtm.zzxl r6 = (com.google.android.gms.internal.gtm.zzxl) r6
            int r4 = r6.zza()
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzz(r4)
            goto L_0x0113
        L_0x006e:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzz(r4)
            goto L_0x0113
        L_0x007a:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x0113
        L_0x0086:
            boolean r4 = r6 instanceof com.google.android.gms.internal.gtm.zzud
            if (r4 == 0) goto L_0x0095
            com.google.android.gms.internal.gtm.zzud r6 = (com.google.android.gms.internal.gtm.zzud) r6
            int r4 = r6.zzd()
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x00c8
        L_0x0095:
            byte[] r6 = (byte[]) r6
            int r4 = r6.length
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x00c8
        L_0x009d:
            boolean r4 = r6 instanceof com.google.android.gms.internal.gtm.zzxz
            if (r4 == 0) goto L_0x00ac
            com.google.android.gms.internal.gtm.zzxz r6 = (com.google.android.gms.internal.gtm.zzxz) r6
            int r4 = r6.zza()
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
            goto L_0x00c8
        L_0x00ac:
            com.google.android.gms.internal.gtm.zzyu r6 = (com.google.android.gms.internal.gtm.zzyu) r6
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzA(r6)
            goto L_0x0113
        L_0x00b3:
            com.google.android.gms.internal.gtm.zzyu r6 = (com.google.android.gms.internal.gtm.zzyu) r6
            int r0 = r6.zzX()
            goto L_0x0113
        L_0x00ba:
            boolean r4 = r6 instanceof com.google.android.gms.internal.gtm.zzud
            if (r4 == 0) goto L_0x00cb
            com.google.android.gms.internal.gtm.zzud r6 = (com.google.android.gms.internal.gtm.zzud) r6
            int r4 = r6.zzd()
            int r6 = com.google.android.gms.internal.gtm.zzuq.zzD(r4)
        L_0x00c8:
            int r0 = r6 + r4
            goto L_0x0113
        L_0x00cb:
            java.lang.String r6 = (java.lang.String) r6
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzC(r6)
            goto L_0x0113
        L_0x00d2:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.booleanValue()
            r0 = 1
            goto L_0x0113
        L_0x00d9:
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.intValue()
            goto L_0x0113
        L_0x00df:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.longValue()
            goto L_0x0111
        L_0x00e5:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzz(r4)
            goto L_0x0113
        L_0x00f0:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzE(r0)
            goto L_0x0113
        L_0x00fb:
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            int r0 = com.google.android.gms.internal.gtm.zzuq.zzE(r0)
            goto L_0x0113
        L_0x0106:
            java.lang.Float r6 = (java.lang.Float) r6
            r6.floatValue()
            goto L_0x0113
        L_0x010c:
            java.lang.Double r6 = (java.lang.Double) r6
            r6.doubleValue()
        L_0x0111:
            r0 = 8
        L_0x0113:
            int r5 = r5 + r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwy.zza(com.google.android.gms.internal.gtm.zzaao, int, java.lang.Object):int");
    }

    public static int zzb(zzwx zzwx, Object obj) {
        zzaao zzd2 = zzwx.zzd();
        int zza2 = zzwx.zza();
        if (!zzwx.zzg()) {
            return zza(zzd2, zza2, obj);
        }
        zzwx.zzf();
        int i10 = 0;
        for (Object zza3 : (List) obj) {
            i10 += zza(zzd2, zza2, zza3);
        }
        return i10;
    }

    public static zzwy zze() {
        return zzb;
    }

    private static Object zzn(Object obj) {
        if (obj instanceof zzyz) {
            return ((zzyz) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzo(Map.Entry entry) {
        Object obj;
        zzwx zzwx = (zzwx) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzxz) {
            zzxz zzxz = (zzxz) value;
            throw null;
        } else if (zzwx.zzg()) {
            Object zzf = zzf(zzwx);
            if (zzf == null) {
                zzf = new ArrayList();
            }
            for (Object zzn : (List) value) {
                ((List) zzf).add(zzn(zzn));
            }
            this.zza.put(zzwx, zzf);
        } else if (zzwx.zze() == zzaap.MESSAGE) {
            Object zzf2 = zzf(zzwx);
            if (zzf2 == null) {
                this.zza.put(zzwx, zzn(value));
                return;
            }
            if (zzf2 instanceof zzyz) {
                obj = zzwx.zzc((zzyz) zzf2, (zzyz) value);
            } else {
                zzyt zzav = ((zzyu) zzf2).zzav();
                zzwx.zzb(zzav, (zzyu) value);
                obj = zzav.zzD();
            }
            this.zza.put(zzwx, obj);
        } else {
            this.zza.put(zzwx, zzn(value));
        }
    }

    private static boolean zzp(Map.Entry entry) {
        zzwx zzwx = (zzwx) entry.getKey();
        if (zzwx.zze() != zzaap.MESSAGE) {
            return true;
        }
        if (!zzwx.zzg()) {
            return zzq(entry.getValue());
        }
        for (Object zzq : (List) entry.getValue()) {
            if (!zzq(zzq)) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzq(Object obj) {
        if (obj instanceof zzyv) {
            return ((zzyv) obj).zzay();
        }
        if (obj instanceof zzxz) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzr(Map.Entry entry) {
        zzwx zzwx = (zzwx) entry.getKey();
        Object value = entry.getValue();
        if (zzwx.zze() != zzaap.MESSAGE || zzwx.zzg()) {
            return zzb(zzwx, value);
        }
        zzwx.zzf();
        if (value instanceof zzxz) {
            int zzD = zzuq.zzD(((zzwx) entry.getKey()).zza());
            int zza2 = ((zzxz) value).zza();
            int zzD2 = zzuq.zzD(zza2) + zza2;
            int zzD3 = zzuq.zzD(24);
            int zzD4 = zzuq.zzD(16);
            int zzD5 = zzuq.zzD(8);
            return zzD5 + zzD5 + zzD4 + zzD + zzD3 + zzD2;
        }
        int zzD6 = zzuq.zzD(((zzwx) entry.getKey()).zza());
        int zzD7 = zzuq.zzD(24) + zzuq.zzA((zzyu) value);
        int zzD8 = zzuq.zzD(16);
        int zzD9 = zzuq.zzD(8);
        return zzD9 + zzD9 + zzD8 + zzD6 + zzD7;
    }

    private static final void zzs(zzwx zzwx, Object obj) {
        boolean z10;
        zzaao zzd2 = zzwx.zzd();
        byte[] bArr = zzxs.zzd;
        obj.getClass();
        zzaao zzaao = zzaao.DOUBLE;
        zzaap zzaap = zzaap.INT;
        switch (zzd2.zza().ordinal()) {
            case 0:
                z10 = obj instanceof Integer;
                break;
            case 1:
                z10 = obj instanceof Long;
                break;
            case 2:
                z10 = obj instanceof Float;
                break;
            case 3:
                z10 = obj instanceof Double;
                break;
            case 4:
                z10 = obj instanceof Boolean;
                break;
            case 5:
                z10 = obj instanceof String;
                break;
            case 6:
                if ((obj instanceof zzud) || (obj instanceof byte[])) {
                    return;
                }
            case 7:
                if ((obj instanceof Integer) || (obj instanceof zzxl)) {
                    return;
                }
            case 8:
                if ((obj instanceof zzyu) || (obj instanceof zzxz)) {
                    return;
                }
        }
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzwx.zza()), zzwx.zzd().zza(), obj.getClass().getName()}));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzwy)) {
            return false;
        }
        return this.zza.equals(((zzwy) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzc() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.zza.zzb(); i11++) {
            i10 += zzr(this.zza.zzg(i11));
        }
        for (Map.Entry zzr : this.zza.zzc()) {
            i10 += zzr(zzr);
        }
        return i10;
    }

    /* renamed from: zzd */
    public final zzwy clone() {
        zzwy zzwy = new zzwy();
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            Map.Entry zzg = this.zza.zzg(i10);
            zzwy.zzk((zzwx) zzg.getKey(), zzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzc()) {
            zzwy.zzk((zzwx) entry.getKey(), entry.getValue());
        }
        zzwy.zzd = this.zzd;
        return zzwy;
    }

    public final Object zzf(zzwx zzwx) {
        Object obj = this.zza.get(zzwx);
        if (!(obj instanceof zzxz)) {
            return obj;
        }
        zzxz zzxz = (zzxz) obj;
        throw null;
    }

    public final Iterator zzg() {
        if (this.zzd) {
            return new zzxy(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    public final void zzh(zzwx zzwx, Object obj) {
        List list;
        if (((zzxg) zzwx).zzd) {
            zzs(zzwx, obj);
            Object zzf = zzf(zzwx);
            if (zzf == null) {
                list = new ArrayList();
                this.zza.put(zzwx, list);
            } else {
                list = (List) zzf;
            }
            list.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public final void zzi() {
        if (!this.zzc) {
            for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
                Map.Entry zzg = this.zza.zzg(i10);
                if (zzg.getValue() instanceof zzxj) {
                    ((zzxj) zzg.getValue()).zzal();
                }
            }
            this.zza.zza();
            this.zzc = true;
        }
    }

    public final void zzj(zzwy zzwy) {
        for (int i10 = 0; i10 < zzwy.zza.zzb(); i10++) {
            zzo(zzwy.zza.zzg(i10));
        }
        for (Map.Entry zzo : zzwy.zza.zzc()) {
            zzo(zzo);
        }
    }

    public final void zzk(zzwx zzwx, Object obj) {
        if (!zzwx.zzg()) {
            zzs(zzwx, obj);
        } else if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                zzs(zzwx, arrayList.get(i10));
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof zzxz) {
            this.zzd = true;
        }
        this.zza.put(zzwx, obj);
    }

    public final boolean zzl() {
        return this.zzc;
    }

    public final boolean zzm() {
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            if (!zzp(this.zza.zzg(i10))) {
                return false;
            }
        }
        for (Map.Entry zzp : this.zza.zzc()) {
            if (!zzp(zzp)) {
                return false;
            }
        }
        return true;
    }

    private zzwy(boolean z10) {
        zzi();
        zzi();
    }
}
