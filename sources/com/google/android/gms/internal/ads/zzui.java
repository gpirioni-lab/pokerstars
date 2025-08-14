package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

final class zzui implements zztq, zztp {
    private final zztq[] zza;
    private final IdentityHashMap zzb;
    private final ArrayList zzc = new ArrayList();
    private final HashMap zzd = new HashMap();
    @Nullable
    private zztp zze;
    @Nullable
    private zzvs zzf;
    private zztq[] zzg;
    private zzvl zzh;
    private final zztd zzi;

    public zzui(zztd zztd, long[] jArr, zztq... zztqArr) {
        this.zzi = zztd;
        this.zza = zztqArr;
        this.zzh = new zztc(new zzvl[0]);
        this.zzb = new IdentityHashMap();
        this.zzg = new zztq[0];
        for (int i10 = 0; i10 < zztqArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.zza[i10] = new zzug(zztqArr[i10], j10);
            }
        }
    }

    public final long zza(long j10, zzlr zzlr) {
        zztq zztq;
        zztq[] zztqArr = this.zzg;
        if (zztqArr.length > 0) {
            zztq = zztqArr[0];
        } else {
            zztq = this.zza[0];
        }
        return zztq.zza(j10, zzlr);
    }

    public final long zzb() {
        return this.zzh.zzb();
    }

    public final long zzc() {
        return this.zzh.zzc();
    }

    public final long zzd() {
        long j10 = -9223372036854775807L;
        for (zztq zztq : this.zzg) {
            long zzd2 = zztq.zzd();
            if (zzd2 != C.TIME_UNSET) {
                if (j10 == C.TIME_UNSET) {
                    zztq[] zztqArr = this.zzg;
                    int length = zztqArr.length;
                    int i10 = 0;
                    while (i10 < length) {
                        zztq zztq2 = zztqArr[i10];
                        if (zztq2 == zztq) {
                            break;
                        } else if (zztq2.zze(zzd2) == zzd2) {
                            i10++;
                        } else {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j10 = zzd2;
                } else if (zzd2 != j10) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (!(j10 == C.TIME_UNSET || zztq.zze(j10) == j10)) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j10;
    }

    public final long zze(long j10) {
        long zze2 = this.zzg[0].zze(j10);
        int i10 = 1;
        while (true) {
            zztq[] zztqArr = this.zzg;
            if (i10 >= zztqArr.length) {
                return zze2;
            }
            if (zztqArr[i10].zze(zze2) == zze2) {
                i10++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    public final long zzf(zzxf[] zzxfArr, boolean[] zArr, zzvj[] zzvjArr, boolean[] zArr2, long j10) {
        int length;
        Integer num;
        Integer num2;
        int i10;
        zzxf[] zzxfArr2 = zzxfArr;
        zzvj[] zzvjArr2 = zzvjArr;
        int length2 = zzxfArr2.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i11 = 0;
        while (true) {
            length = zzxfArr2.length;
            num = 0;
            if (i11 >= length) {
                break;
            }
            zzvj zzvj = zzvjArr2[i11];
            if (zzvj != null) {
                num = (Integer) this.zzb.get(zzvj);
            }
            if (num == null) {
                i10 = -1;
            } else {
                i10 = num.intValue();
            }
            iArr[i11] = i10;
            zzxf zzxf = zzxfArr2[i11];
            if (zzxf != null) {
                String str = zzxf.zze().zzc;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
            i11++;
        }
        this.zzb.clear();
        zzvj[] zzvjArr3 = new zzvj[length];
        zzvj[] zzvjArr4 = new zzvj[length];
        zzxf[] zzxfArr3 = new zzxf[length];
        ArrayList arrayList = new ArrayList(this.zza.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.zza.length) {
            for (int i13 = 0; i13 < zzxfArr2.length; i13++) {
                if (iArr[i13] == i12) {
                    num2 = zzvjArr2[i13];
                } else {
                    num2 = num;
                }
                zzvjArr4[i13] = num2;
                if (iArr2[i13] == i12) {
                    zzxf zzxf2 = zzxfArr2[i13];
                    zzxf2.getClass();
                    zzcy zzcy = (zzcy) this.zzd.get(zzxf2.zze());
                    zzcy.getClass();
                    zzxfArr3[i13] = new zzuf(zzxf2, zzcy);
                } else {
                    zzxfArr3[i13] = num;
                }
            }
            int i14 = i12;
            ArrayList arrayList2 = arrayList;
            zzvj[] zzvjArr5 = zzvjArr4;
            zzxf[] zzxfArr4 = zzxfArr3;
            long zzf2 = this.zza[i12].zzf(zzxfArr3, zArr, zzvjArr4, zArr2, j11);
            if (i14 == 0) {
                j11 = zzf2;
            } else if (zzf2 != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < zzxfArr2.length; i15++) {
                boolean z11 = true;
                if (iArr2[i15] == i14) {
                    zzvj zzvj2 = zzvjArr5[i15];
                    zzvj2.getClass();
                    zzvjArr3[i15] = zzvj2;
                    this.zzb.put(zzvj2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    if (zzvjArr5[i15] != null) {
                        z11 = false;
                    }
                    zzdy.zzf(z11);
                }
            }
            if (z10) {
                arrayList2.add(this.zza[i14]);
            }
            i12 = i14 + 1;
            arrayList = arrayList2;
            zzvjArr4 = zzvjArr5;
            zzxfArr3 = zzxfArr4;
            num = null;
        }
        System.arraycopy(zzvjArr3, 0, zzvjArr2, 0, length);
        zztq[] zztqArr = (zztq[]) arrayList.toArray(new zztq[0]);
        this.zzg = zztqArr;
        this.zzh = new zztc(zztqArr);
        return j11;
    }

    public final /* bridge */ /* synthetic */ void zzg(zzvl zzvl) {
        zztq zztq = (zztq) zzvl;
        zztp zztp = this.zze;
        zztp.getClass();
        zztp.zzg(this);
    }

    public final zzvs zzh() {
        zzvs zzvs = this.zzf;
        zzvs.getClass();
        return zzvs;
    }

    public final void zzi(zztq zztq) {
        this.zzc.remove(zztq);
        if (this.zzc.isEmpty()) {
            int i10 = 0;
            for (zztq zzh2 : this.zza) {
                i10 += zzh2.zzh().zzc;
            }
            zzcy[] zzcyArr = new zzcy[i10];
            int i11 = 0;
            int i12 = 0;
            while (true) {
                zztq[] zztqArr = this.zza;
                if (i11 < zztqArr.length) {
                    zzvs zzh3 = zztqArr[i11].zzh();
                    int i13 = zzh3.zzc;
                    int i14 = 0;
                    while (i14 < i13) {
                        zzcy zzb2 = zzh3.zzb(i14);
                        zzcy zzc2 = zzb2.zzc(i11 + ":" + zzb2.zzc);
                        this.zzd.put(zzc2, zzb2);
                        zzcyArr[i12] = zzc2;
                        i14++;
                        i12++;
                    }
                    i11++;
                } else {
                    this.zzf = new zzvs(zzcyArr);
                    zztp zztp = this.zze;
                    zztp.getClass();
                    zztp.zzi(this);
                    return;
                }
            }
        }
    }

    public final void zzj(long j10, boolean z10) {
        for (zztq zzj : this.zzg) {
            zzj.zzj(j10, false);
        }
    }

    public final void zzk() throws IOException {
        for (zztq zzk : this.zza) {
            zzk.zzk();
        }
    }

    public final void zzl(zztp zztp, long j10) {
        this.zze = zztp;
        Collections.addAll(this.zzc, this.zza);
        for (zztq zzl : this.zza) {
            zzl.zzl(this, j10);
        }
    }

    public final void zzm(long j10) {
        this.zzh.zzm(j10);
    }

    public final zztq zzn(int i10) {
        zztq zztq = this.zza[i10];
        if (zztq instanceof zzug) {
            return ((zzug) zztq).zza;
        }
        return zztq;
    }

    public final boolean zzo(long j10) {
        if (this.zzc.isEmpty()) {
            return this.zzh.zzo(j10);
        }
        int size = this.zzc.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zztq) this.zzc.get(i10)).zzo(j10);
        }
        return false;
    }

    public final boolean zzp() {
        return this.zzh.zzp();
    }
}
