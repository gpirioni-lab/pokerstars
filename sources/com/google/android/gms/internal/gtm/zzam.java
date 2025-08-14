package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.List;

public final class zzam extends zzxf {
    private static final zzxp zzd = new zzxp<Integer, zzaq>() {
        /* renamed from: zza */
        public zzaq zzb(Integer num) {
            zzaq zzb = zzaq.zzb(num.intValue());
            return zzb == null ? zzaq.ESCAPE_HTML : zzb;
        }
    };
    /* access modifiers changed from: private */
    public static final zzam zze;
    private int zzf;
    private int zzg = 1;
    private String zzh = "";
    /* access modifiers changed from: private */
    public zzxr zzi = zzxj.zzah();
    /* access modifiers changed from: private */
    public zzxr zzj = zzxj.zzah();
    /* access modifiers changed from: private */
    public zzxr zzk = zzxj.zzah();
    private String zzl = "";
    private String zzm = "";
    private long zzn;
    private boolean zzo;
    /* access modifiers changed from: private */
    public zzxr zzp = zzxj.zzah();
    /* access modifiers changed from: private */
    public zzxo zzq = zzxj.zzag();
    private boolean zzr;
    private byte zzs = 2;

    static {
        zzam zzam = new zzam();
        zze = zzam;
        zzxj.zzan(zzam.class, zzam);
    }

    private zzam() {
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ void zzA(com.google.android.gms.internal.gtm.zzam r3, java.lang.Iterable r4) {
        /*
            r3.zzat()
            com.google.android.gms.internal.gtm.zzxr r3 = r3.zzk
            byte[] r0 = com.google.android.gms.internal.gtm.zzxs.zzd
            boolean r0 = r3 instanceof java.util.ArrayList
            if (r0 == 0) goto L_0x001a
            r0 = r3
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r3.size()
            int r2 = r4.size()
            int r1 = r1 + r2
            r0.ensureCapacity(r1)
        L_0x001a:
            int r0 = r3.size()
            java.util.Iterator r4 = r4.iterator()
        L_0x0022:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x005f
            java.lang.Object r1 = r4.next()
            if (r1 != 0) goto L_0x005b
            int r4 = r3.size()
            int r4 = r4 - r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Element at index "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = " is null."
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            int r1 = r3.size()
        L_0x004d:
            int r1 = r1 + -1
            if (r1 < r0) goto L_0x0055
            r3.remove(r1)
            goto L_0x004d
        L_0x0055:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            r3.<init>(r4)
            throw r3
        L_0x005b:
            r3.add(r1)
            goto L_0x0022
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzam.zzA(com.google.android.gms.internal.gtm.zzam, java.lang.Iterable):void");
    }

    static /* synthetic */ void zzC(zzam zzam, String str) {
        str.getClass();
        zzam.zzf |= 4;
        zzam.zzl = str;
    }

    static /* synthetic */ void zzD(zzam zzam, String str) {
        str.getClass();
        zzam.zzf |= 8;
        zzam.zzm = str;
    }

    static /* synthetic */ void zzE(zzam zzam, String str) {
        str.getClass();
        zzam.zzf |= 2;
        zzam.zzh = str;
    }

    static /* synthetic */ void zzF(zzam zzam, long j10) {
        zzam.zzf |= 16;
        zzam.zzn = j10;
    }

    static /* synthetic */ void zzG(zzam zzam, boolean z10) {
        zzam.zzf |= 32;
        zzam.zzo = z10;
    }

    static /* synthetic */ void zzH(zzam zzam, zzam zzam2) {
        zzam2.getClass();
        zzxr zzxr = zzam.zzp;
        if (!zzxr.zzc()) {
            zzam.zzp = zzxj.zzai(zzxr);
        }
        zzam.zzp.add(zzam2);
    }

    static /* synthetic */ void zzJ(zzam zzam, Iterable iterable) {
        int i10;
        zzxo zzxo = zzam.zzq;
        if (!zzxo.zzc()) {
            int size = zzxo.size();
            if (size == 0) {
                i10 = 10;
            } else {
                i10 = size + size;
            }
            zzam.zzq = zzxo.zzg(i10);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzam.zzq.zzh(((zzaq) it.next()).zza());
        }
    }

    static /* synthetic */ void zzL(zzam zzam, boolean z10) {
        zzam.zzf |= 64;
        zzam.zzr = z10;
    }

    static /* synthetic */ void zzM(zzam zzam, zzam zzam2) {
        zzam2.getClass();
        zzam.zzar();
        zzam.zzi.add(zzam2);
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ void zzN(com.google.android.gms.internal.gtm.zzam r3, java.lang.Iterable r4) {
        /*
            r3.zzar()
            com.google.android.gms.internal.gtm.zzxr r3 = r3.zzi
            byte[] r0 = com.google.android.gms.internal.gtm.zzxs.zzd
            boolean r0 = r3 instanceof java.util.ArrayList
            if (r0 == 0) goto L_0x001a
            r0 = r3
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r3.size()
            int r2 = r4.size()
            int r1 = r1 + r2
            r0.ensureCapacity(r1)
        L_0x001a:
            int r0 = r3.size()
            java.util.Iterator r4 = r4.iterator()
        L_0x0022:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x005f
            java.lang.Object r1 = r4.next()
            if (r1 != 0) goto L_0x005b
            int r4 = r3.size()
            int r4 = r4 - r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Element at index "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = " is null."
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            int r1 = r3.size()
        L_0x004d:
            int r1 = r1 + -1
            if (r1 < r0) goto L_0x0055
            r3.remove(r1)
            goto L_0x004d
        L_0x0055:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            r3.<init>(r4)
            throw r3
        L_0x005b:
            r3.add(r1)
            goto L_0x0022
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzam.zzN(com.google.android.gms.internal.gtm.zzam, java.lang.Iterable):void");
    }

    private final void zzar() {
        zzxr zzxr = this.zzi;
        if (!zzxr.zzc()) {
            this.zzi = zzxj.zzai(zzxr);
        }
    }

    private final void zzas() {
        zzxr zzxr = this.zzj;
        if (!zzxr.zzc()) {
            this.zzj = zzxj.zzai(zzxr);
        }
    }

    private final void zzat() {
        zzxr zzxr = this.zzk;
        if (!zzxr.zzc()) {
            this.zzk = zzxj.zzai(zzxr);
        }
    }

    public static zzan zzg() {
        return (zzan) zze.zzY();
    }

    public static zzam zzj() {
        return zze;
    }

    static /* synthetic */ void zzu(zzam zzam, zzat zzat) {
        zzam.zzg = zzat.zza();
        zzam.zzf |= 1;
    }

    static /* synthetic */ void zzw(zzam zzam, zzam zzam2) {
        zzam2.getClass();
        zzam.zzas();
        zzam.zzj.add(zzam2);
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ void zzx(com.google.android.gms.internal.gtm.zzam r3, java.lang.Iterable r4) {
        /*
            r3.zzas()
            com.google.android.gms.internal.gtm.zzxr r3 = r3.zzj
            byte[] r0 = com.google.android.gms.internal.gtm.zzxs.zzd
            boolean r0 = r3 instanceof java.util.ArrayList
            if (r0 == 0) goto L_0x001a
            r0 = r3
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r3.size()
            int r2 = r4.size()
            int r1 = r1 + r2
            r0.ensureCapacity(r1)
        L_0x001a:
            int r0 = r3.size()
            java.util.Iterator r4 = r4.iterator()
        L_0x0022:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x005f
            java.lang.Object r1 = r4.next()
            if (r1 != 0) goto L_0x005b
            int r4 = r3.size()
            int r4 = r4 - r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Element at index "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = " is null."
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            int r1 = r3.size()
        L_0x004d:
            int r1 = r1 + -1
            if (r1 < r0) goto L_0x0055
            r3.remove(r1)
            goto L_0x004d
        L_0x0055:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            r3.<init>(r4)
            throw r3
        L_0x005b:
            r3.add(r1)
            goto L_0x0022
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzam.zzx(com.google.android.gms.internal.gtm.zzam, java.lang.Iterable):void");
    }

    static /* synthetic */ void zzz(zzam zzam, zzam zzam2) {
        zzam2.getClass();
        zzam.zzat();
        zzam.zzk.add(zzam2);
    }

    public final boolean zzO() {
        return this.zzo;
    }

    public final boolean zzP() {
        return this.zzr;
    }

    public final int zza() {
        return this.zzi.size();
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        Class<zzam> cls = zzam.class;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzs);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzxj.zzak(zze, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0005\u0005\u0001ᴌ\u0000\u0002ဈ\u0001\u0003Л\u0004Л\u0005Л\u0006ဈ\u0002\u0007ဈ\u0003\bဂ\u0004\tဇ\u0006\nࠞ\u000bЛ\fဇ\u0005", new Object[]{"zzf", "zzg", zzas.zza, "zzh", "zzi", cls, "zzj", cls, "zzk", cls, "zzl", "zzm", "zzn", "zzr", "zzq", zzap.zza, "zzp", cls, "zzo"});
        } else if (i11 == 3) {
            return new zzam();
        } else {
            if (i11 == 4) {
                return new zzan((zzal) null);
            }
            if (i11 == 5) {
                return zze;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzs = b10;
            return null;
        }
    }

    public final int zzc() {
        return this.zzj.size();
    }

    public final int zzd() {
        return this.zzk.size();
    }

    public final int zze() {
        return this.zzp.size();
    }

    public final long zzf() {
        return this.zzn;
    }

    public final zzat zzh() {
        zzat zzb = zzat.zzb(this.zzg);
        return zzb == null ? zzat.STRING : zzb;
    }

    public final zzam zzk(int i10) {
        return (zzam) this.zzi.get(i10);
    }

    public final zzam zzl(int i10) {
        return (zzam) this.zzj.get(i10);
    }

    public final zzam zzm(int i10) {
        return (zzam) this.zzk.get(i10);
    }

    public final zzam zzn(int i10) {
        return (zzam) this.zzp.get(i10);
    }

    public final String zzo() {
        return this.zzm;
    }

    public final String zzp() {
        return this.zzl;
    }

    public final String zzq() {
        return this.zzh;
    }

    public final List zzr() {
        return new zzxq(this.zzq, zzd);
    }

    public final List zzs() {
        return this.zzi;
    }

    public final List zzt() {
        return this.zzp;
    }
}
