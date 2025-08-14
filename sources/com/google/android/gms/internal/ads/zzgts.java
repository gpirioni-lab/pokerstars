package com.google.android.gms.internal.ads;

import com.plaid.internal.f;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

final class zzgts extends zzgqi {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE, f.SDK_ASSET_ILLUSTRATION_INFOCARD_BANKSTATEMENT_VALUE, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    /* access modifiers changed from: private */
    public final zzgqi zzd;
    /* access modifiers changed from: private */
    public final zzgqi zze;
    private final int zzf;
    private final int zzg;

    private zzgts(zzgqi zzgqi, zzgqi zzgqi2) {
        this.zzd = zzgqi;
        this.zze = zzgqi2;
        int zzd2 = zzgqi.zzd();
        this.zzf = zzd2;
        this.zzc = zzd2 + zzgqi2.zzd();
        this.zzg = Math.max(zzgqi.zzf(), zzgqi2.zzf()) + 1;
    }

    static zzgqi zzC(zzgqi zzgqi, zzgqi zzgqi2) {
        if (zzgqi2.zzd() == 0) {
            return zzgqi;
        }
        if (zzgqi.zzd() == 0) {
            return zzgqi2;
        }
        int zzd2 = zzgqi.zzd() + zzgqi2.zzd();
        if (zzd2 < 128) {
            return zzD(zzgqi, zzgqi2);
        }
        if (zzgqi instanceof zzgts) {
            zzgts zzgts = (zzgts) zzgqi;
            if (zzgts.zze.zzd() + zzgqi2.zzd() < 128) {
                return new zzgts(zzgts.zzd, zzD(zzgts.zze, zzgqi2));
            } else if (zzgts.zzd.zzf() > zzgts.zze.zzf() && zzgts.zzg > zzgqi2.zzf()) {
                return new zzgts(zzgts.zzd, new zzgts(zzgts.zze, zzgqi2));
            }
        }
        if (zzd2 >= zzc(Math.max(zzgqi.zzf(), zzgqi2.zzf()) + 1)) {
            return new zzgts(zzgqi, zzgqi2);
        }
        return zzgto.zza(new zzgto((zzgtn) null), zzgqi, zzgqi2);
    }

    private static zzgqi zzD(zzgqi zzgqi, zzgqi zzgqi2) {
        int zzd2 = zzgqi.zzd();
        int zzd3 = zzgqi2.zzd();
        byte[] bArr = new byte[(zzd2 + zzd3)];
        zzgqi.zzz(bArr, 0, 0, zzd2);
        zzgqi2.zzz(bArr, 0, zzd2, zzd3);
        return new zzgqe(bArr);
    }

    static int zzc(int i10) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i10 >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i10];
    }

    public final boolean equals(Object obj) {
        boolean z10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgqi)) {
            return false;
        }
        zzgqi zzgqi = (zzgqi) obj;
        if (this.zzc != zzgqi.zzd()) {
            return false;
        }
        if (this.zzc == 0) {
            return true;
        }
        int zzr = zzr();
        int zzr2 = zzgqi.zzr();
        if (zzr != 0 && zzr2 != 0 && zzr != zzr2) {
            return false;
        }
        zzgtq zzgtq = new zzgtq(this, (zzgtp) null);
        zzgqd zza2 = zzgtq.next();
        zzgtq zzgtq2 = new zzgtq(zzgqi, (zzgtp) null);
        zzgqd zza3 = zzgtq2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int zzd2 = zza2.zzd() - i10;
            int zzd3 = zza3.zzd() - i11;
            int min = Math.min(zzd2, zzd3);
            if (i10 == 0) {
                z10 = zza2.zzg(zza3, i11, min);
            } else {
                z10 = zza3.zzg(zza2, i10, min);
            }
            if (!z10) {
                return false;
            }
            i12 += min;
            int i13 = this.zzc;
            if (i12 < i13) {
                if (min == zzd2) {
                    zza2 = zzgtq.next();
                    i10 = 0;
                } else {
                    i10 += min;
                }
                if (min == zzd3) {
                    zza3 = zzgtq2.next();
                    i11 = 0;
                } else {
                    i11 += min;
                }
            } else if (i12 == i13) {
                return true;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public final /* synthetic */ Iterator iterator() {
        return new zzgtm(this);
    }

    public final byte zza(int i10) {
        zzgqi.zzy(i10, this.zzc);
        return zzb(i10);
    }

    /* access modifiers changed from: package-private */
    public final byte zzb(int i10) {
        int i11 = this.zzf;
        if (i10 < i11) {
            return this.zzd.zzb(i10);
        }
        return this.zze.zzb(i10 - i11);
    }

    public final int zzd() {
        return this.zzc;
    }

    /* access modifiers changed from: protected */
    public final void zze(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            this.zzd.zze(bArr, i10, i11, i12);
        } else if (i10 >= i14) {
            this.zze.zze(bArr, i10 - i14, i11, i12);
        } else {
            int i15 = i14 - i10;
            this.zzd.zze(bArr, i10, i11, i15);
            this.zze.zze(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    /* access modifiers changed from: protected */
    public final int zzf() {
        return this.zzg;
    }

    /* access modifiers changed from: protected */
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    /* access modifiers changed from: protected */
    public final int zzi(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzi(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzi(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzi(this.zzd.zzi(i10, i11, i15), 0, i12 - i15);
    }

    /* access modifiers changed from: protected */
    public final int zzj(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.zzf;
        if (i13 <= i14) {
            return this.zzd.zzj(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.zze.zzj(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.zze.zzj(this.zzd.zzj(i10, i11, i15), 0, i12 - i15);
    }

    public final zzgqi zzk(int i10, int i11) {
        int zzq = zzgqi.zzq(i10, i11, this.zzc);
        if (zzq == 0) {
            return zzgqi.zzb;
        }
        if (zzq == this.zzc) {
            return this;
        }
        int i12 = this.zzf;
        if (i11 <= i12) {
            return this.zzd.zzk(i10, i11);
        }
        if (i10 >= i12) {
            return this.zze.zzk(i10 - i12, i11 - i12);
        }
        zzgqi zzgqi = this.zzd;
        return new zzgts(zzgqi.zzk(i10, zzgqi.zzd()), this.zze.zzk(0, i11 - this.zzf));
    }

    public final zzgqq zzl() {
        ArrayList<ByteBuffer> arrayList = new ArrayList<>();
        zzgtq zzgtq = new zzgtq(this, (zzgtp) null);
        while (zzgtq.hasNext()) {
            arrayList.add(zzgtq.next().zzn());
        }
        int i10 = zzgqq.zzd;
        boolean z10 = false;
        int i11 = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            i11 += byteBuffer.remaining();
            if (byteBuffer.hasArray()) {
                z10 |= true;
            } else if (byteBuffer.isDirect()) {
                z10 |= true;
            } else {
                z10 |= true;
            }
        }
        if (z10) {
            return new zzgqm(arrayList, i11, true, (zzgql) null);
        }
        return zzgqq.zzH(new zzgsd(arrayList), 4096);
    }

    /* access modifiers changed from: protected */
    public final String zzm(Charset charset) {
        return new String(zzA(), charset);
    }

    public final ByteBuffer zzn() {
        throw null;
    }

    /* access modifiers changed from: package-private */
    public final void zzo(zzgpx zzgpx) throws IOException {
        this.zzd.zzo(zzgpx);
        this.zze.zzo(zzgpx);
    }

    public final boolean zzp() {
        int zzj = this.zzd.zzj(0, 0, this.zzf);
        zzgqi zzgqi = this.zze;
        if (zzgqi.zzj(zzj, 0, zzgqi.zzd()) == 0) {
            return true;
        }
        return false;
    }

    public final zzgqc zzs() {
        return new zzgtm(this);
    }
}
