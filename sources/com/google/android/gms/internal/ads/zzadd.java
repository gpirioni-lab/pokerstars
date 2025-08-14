package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

public final class zzadd implements zzabb {
    public static final zzabi zza = zzadc.zza;
    private final byte[] zzb;
    private final zzfb zzc;
    private final zzabj zzd;
    private zzabe zze;
    private zzace zzf;
    private int zzg;
    @Nullable
    private zzbz zzh;
    private zzabo zzi;
    private int zzj;
    private int zzk;
    private zzadb zzl;
    private int zzm;
    private long zzn;

    public zzadd() {
        this(0);
    }

    private final long zze(zzfb zzfb, boolean z10) {
        boolean z11;
        this.zzi.getClass();
        int zzc2 = zzfb.zzc();
        while (zzc2 <= zzfb.zzd() - 16) {
            zzfb.zzG(zzc2);
            if (zzabk.zzc(zzfb, this.zzi, this.zzk, this.zzd)) {
                zzfb.zzG(zzc2);
                return this.zzd.zza;
            }
            zzc2++;
        }
        if (z10) {
            while (zzc2 <= zzfb.zzd() - this.zzj) {
                zzfb.zzG(zzc2);
                try {
                    z11 = zzabk.zzc(zzfb, this.zzi, this.zzk, this.zzd);
                } catch (IndexOutOfBoundsException unused) {
                    z11 = false;
                }
                if (zzfb.zzc() <= zzfb.zzd() && z11) {
                    zzfb.zzG(zzc2);
                    return this.zzd.zza;
                }
                zzc2++;
            }
            zzfb.zzG(zzfb.zzd());
            return -1;
        }
        zzfb.zzG(zzc2);
        return -1;
    }

    private final void zzf() {
        zzabo zzabo = this.zzi;
        int i10 = zzfk.zza;
        this.zzf.zzs((this.zzn * 1000000) / ((long) zzabo.zze), 1, this.zzm, 0, (zzacd) null);
    }

    public final int zza(zzabc zzabc, zzabx zzabx) throws IOException {
        boolean zzn2;
        zzaca zzaca;
        zzabc zzabc2 = zzabc;
        int i10 = this.zzg;
        boolean z10 = true;
        if (i10 == 0) {
            zzabc.zzj();
            long zze2 = zzabc.zze();
            zzbz zza2 = zzabl.zza(zzabc2, true);
            ((zzaar) zzabc2).zzo((int) (zzabc.zze() - zze2), false);
            this.zzh = zza2;
            this.zzg = 1;
            return 0;
        } else if (i10 == 1) {
            ((zzaar) zzabc2).zzm(this.zzb, 0, 42, false);
            zzabc.zzj();
            this.zzg = 2;
            return 0;
        } else if (i10 == 2) {
            zzfb zzfb = new zzfb(4);
            ((zzaar) zzabc2).zzn(zzfb.zzI(), 0, 4, false);
            if (zzfb.zzt() == 1716281667) {
                this.zzg = 3;
                return 0;
            }
            throw zzcd.zza("Failed to read FLAC stream marker.", (Throwable) null);
        } else if (i10 == 3) {
            zzabo zzabo = this.zzi;
            do {
                zzabc.zzj();
                zzfa zzfa = new zzfa(new byte[4], 4);
                zzaar zzaar = (zzaar) zzabc2;
                zzaar.zzm(zzfa.zza, 0, 4, false);
                zzn2 = zzfa.zzn();
                int zzd2 = zzfa.zzd(7);
                int zzd3 = zzfa.zzd(24) + 4;
                if (zzd2 == 0) {
                    byte[] bArr = new byte[38];
                    zzaar.zzn(bArr, 0, 38, false);
                    zzabo = new zzabo(bArr, 4);
                } else if (zzabo == null) {
                    throw new IllegalArgumentException();
                } else if (zzd2 == 3) {
                    zzfb zzfb2 = new zzfb(zzd3);
                    zzaar.zzn(zzfb2.zzI(), 0, zzd3, false);
                    zzabo = zzabo.zzf(zzabl.zzb(zzfb2));
                } else if (zzd2 == 4) {
                    zzfb zzfb3 = new zzfb(zzd3);
                    zzaar.zzn(zzfb3.zzI(), 0, zzd3, false);
                    zzfb3.zzH(4);
                    zzabo = zzabo.zzg(Arrays.asList(zzack.zzc(zzfb3, false, false).zzb));
                } else if (zzd2 == 6) {
                    zzfb zzfb4 = new zzfb(zzd3);
                    zzaar.zzn(zzfb4.zzI(), 0, zzd3, false);
                    zzfb4.zzH(4);
                    zzabo = zzabo.zze(zzfud.zzm(zzadx.zzb(zzfb4)));
                } else {
                    zzaar.zzo(zzd3, false);
                }
                int i11 = zzfk.zza;
                this.zzi = zzabo;
            } while (!zzn2);
            zzabo.getClass();
            this.zzj = Math.max(zzabo.zzc, 6);
            this.zzf.zzk(this.zzi.zzc(this.zzb, this.zzh));
            this.zzg = 4;
            return 0;
        } else if (i10 != 4) {
            this.zzf.getClass();
            zzabo zzabo2 = this.zzi;
            zzabo2.getClass();
            zzadb zzadb = this.zzl;
            if (zzadb != null && zzadb.zze()) {
                return zzadb.zza(zzabc2, zzabx);
            }
            if (this.zzn == -1) {
                this.zzn = zzabk.zzb(zzabc2, zzabo2);
                return 0;
            }
            zzfb zzfb5 = this.zzc;
            int zzd4 = zzfb5.zzd();
            if (zzd4 < 32768) {
                int zza3 = zzabc2.zza(zzfb5.zzI(), zzd4, 32768 - zzd4);
                if (zza3 != -1) {
                    z10 = false;
                }
                if (!z10) {
                    this.zzc.zzF(zzd4 + zza3);
                } else if (this.zzc.zza() == 0) {
                    zzf();
                    return -1;
                }
            } else {
                z10 = false;
            }
            zzfb zzfb6 = this.zzc;
            int zzc2 = zzfb6.zzc();
            int i12 = this.zzm;
            int i13 = this.zzj;
            if (i12 < i13) {
                zzfb6.zzH(Math.min(i13 - i12, zzfb6.zza()));
            }
            long zze3 = zze(this.zzc, z10);
            zzfb zzfb7 = this.zzc;
            int zzc3 = zzfb7.zzc() - zzc2;
            zzfb7.zzG(zzc2);
            zzacc.zzb(this.zzf, this.zzc, zzc3);
            this.zzm += zzc3;
            if (zze3 != -1) {
                zzf();
                this.zzm = 0;
                this.zzn = zze3;
            }
            zzfb zzfb8 = this.zzc;
            if (zzfb8.zza() >= 16) {
                return 0;
            }
            int zza4 = zzfb8.zza();
            System.arraycopy(zzfb8.zzI(), zzfb8.zzc(), zzfb8.zzI(), 0, zza4);
            this.zzc.zzG(0);
            this.zzc.zzF(zza4);
            return 0;
        } else {
            zzabc.zzj();
            zzfb zzfb9 = new zzfb(2);
            ((zzaar) zzabc2).zzm(zzfb9.zzI(), 0, 2, false);
            int zzp = zzfb9.zzp();
            if ((zzp >> 2) == 16382) {
                zzabc.zzj();
                this.zzk = zzp;
                zzabe zzabe = this.zze;
                int i14 = zzfk.zza;
                long zzf2 = zzabc.zzf();
                long zzd5 = zzabc.zzd();
                zzabo zzabo3 = this.zzi;
                zzabo3.getClass();
                if (zzabo3.zzk != null) {
                    zzaca = new zzabm(zzabo3, zzf2);
                } else if (zzd5 == -1 || zzabo3.zzj <= 0) {
                    zzaca = new zzabz(zzabo3.zza(), 0);
                } else {
                    zzadb zzadb2 = new zzadb(zzabo3, this.zzk, zzf2, zzd5);
                    this.zzl = zzadb2;
                    zzaca = zzadb2.zzb();
                }
                zzabe.zzN(zzaca);
                this.zzg = 5;
                return 0;
            }
            zzabc.zzj();
            throw zzcd.zza("First frame does not start with sync code.", (Throwable) null);
        }
    }

    public final void zzb(zzabe zzabe) {
        this.zze = zzabe;
        this.zzf = zzabe.zzv(0, 1);
        zzabe.zzC();
    }

    public final void zzc(long j10, long j11) {
        long j12 = 0;
        if (j10 == 0) {
            this.zzg = 0;
        } else {
            zzadb zzadb = this.zzl;
            if (zzadb != null) {
                zzadb.zzd(j11);
            }
        }
        if (j11 != 0) {
            j12 = -1;
        }
        this.zzn = j12;
        this.zzm = 0;
        this.zzc.zzD(0);
    }

    public final boolean zzd(zzabc zzabc) throws IOException {
        zzabl.zza(zzabc, false);
        zzfb zzfb = new zzfb(4);
        ((zzaar) zzabc).zzm(zzfb.zzI(), 0, 4, false);
        if (zzfb.zzt() == 1716281667) {
            return true;
        }
        return false;
    }

    public zzadd(int i10) {
        this.zzb = new byte[42];
        this.zzc = new zzfb(new byte[32768], 0);
        this.zzd = new zzabj();
        this.zzg = 0;
    }
}
