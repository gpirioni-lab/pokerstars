package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.internal.ViewUtils;
import com.google.common.primitives.UnsignedBytes;
import java.util.Arrays;
import java.util.Collections;
import net.sf.scuba.smartcards.ISO7816;

public final class zzaik implements zzaio {
    private static final byte[] zza = {73, ISO7816.INS_REHABILITATE_CHV, 51};
    private final boolean zzb;
    private final zzfa zzc = new zzfa(new byte[7], 7);
    private final zzfb zzd = new zzfb(Arrays.copyOf(zza, 10));
    @Nullable
    private final String zze;
    private String zzf;
    private zzace zzg;
    private zzace zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private boolean zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private long zzr;
    private int zzs;
    private long zzt;
    private zzace zzu;
    private long zzv;

    public zzaik(boolean z10, @Nullable String str) {
        zzh();
        this.zzn = -1;
        this.zzo = -1;
        this.zzr = C.TIME_UNSET;
        this.zzt = C.TIME_UNSET;
        this.zzb = z10;
        this.zze = str;
    }

    public static boolean zzf(int i10) {
        return (i10 & 65526) == 65520;
    }

    private final void zzg() {
        this.zzm = false;
        zzh();
    }

    private final void zzh() {
        this.zzi = 0;
        this.zzj = 0;
        this.zzk = 256;
    }

    private final void zzi() {
        this.zzi = 3;
        this.zzj = 0;
    }

    private final void zzj(zzace zzace, long j10, int i10, int i11) {
        this.zzi = 4;
        this.zzj = i10;
        this.zzu = zzace;
        this.zzv = j10;
        this.zzs = i11;
    }

    private final boolean zzk(zzfb zzfb, byte[] bArr, int i10) {
        int min = Math.min(zzfb.zza(), i10 - this.zzj);
        zzfb.zzC(bArr, this.zzj, min);
        int i11 = this.zzj + min;
        this.zzj = i11;
        if (i11 == i10) {
            return true;
        }
        return false;
    }

    private static final boolean zzl(byte b10, byte b11) {
        return zzf((b11 & UnsignedBytes.MAX_VALUE) | 65280);
    }

    private static final boolean zzm(zzfb zzfb, byte[] bArr, int i10) {
        if (zzfb.zza() < i10) {
            return false;
        }
        zzfb.zzC(bArr, 0, i10);
        return true;
    }

    public final void zza(zzfb zzfb) throws zzcd {
        int i10;
        byte b10;
        int i11;
        boolean z10;
        int i12;
        zzfb zzfb2 = zzfb;
        this.zzg.getClass();
        int i13 = zzfk.zza;
        while (zzfb.zza() > 0) {
            int i14 = this.zzi;
            int i15 = 13;
            int i16 = 2;
            if (i14 == 0) {
                byte[] zzI = zzfb.zzI();
                int zzc2 = zzfb.zzc();
                int zzd2 = zzfb.zzd();
                while (true) {
                    if (zzc2 >= zzd2) {
                        zzfb2.zzG(zzc2);
                        break;
                    }
                    i10 = zzc2 + 1;
                    b10 = zzI[zzc2] & UnsignedBytes.MAX_VALUE;
                    if (this.zzk == 512 && zzl((byte) -1, (byte) b10)) {
                        if (this.zzm) {
                            break;
                        }
                        int i17 = i10 - 2;
                        zzfb2.zzG(i17 + 1);
                        if (zzm(zzfb2, this.zzc.zza, 1)) {
                            this.zzc.zzj(4);
                            int zzd3 = this.zzc.zzd(1);
                            int i18 = this.zzn;
                            if (i18 == -1 || zzd3 == i18) {
                                if (this.zzo != -1) {
                                    if (!zzm(zzfb2, this.zzc.zza, 1)) {
                                        break;
                                    }
                                    this.zzc.zzj(i16);
                                    if (this.zzc.zzd(4) == this.zzo) {
                                        zzfb2.zzG(i17 + 2);
                                    }
                                }
                                if (!zzm(zzfb2, this.zzc.zza, 4)) {
                                    break;
                                }
                                this.zzc.zzj(14);
                                int zzd4 = this.zzc.zzd(i15);
                                if (zzd4 >= 7) {
                                    byte[] zzI2 = zzfb.zzI();
                                    int zzd5 = zzfb.zzd();
                                    int i19 = i17 + zzd4;
                                    if (i19 < zzd5) {
                                        byte b11 = zzI2[i19];
                                        if (b11 != -1) {
                                            if (b11 == 73) {
                                                int i20 = i19 + 1;
                                                if (i20 != zzd5) {
                                                    if (zzI2[i20] == 68) {
                                                        int i21 = i19 + 2;
                                                        if (i21 != zzd5) {
                                                            if (zzI2[i21] == 51) {
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        } else {
                                            int i22 = i19 + 1;
                                            if (i22 == zzd5) {
                                                break;
                                            }
                                            byte b12 = zzI2[i22];
                                            if (zzl((byte) -1, b12) && ((b12 & 8) >> 3) == zzd3) {
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    int i23 = this.zzk;
                    byte b13 = i23 | b10;
                    if (b13 == 329) {
                        i11 = ViewUtils.EDGE_TO_EDGE_FLAGS;
                    } else if (b13 == 511) {
                        i11 = 512;
                    } else if (b13 != 836) {
                        if (b13 == 1075) {
                            this.zzi = 2;
                            this.zzj = 3;
                            this.zzs = 0;
                            this.zzd.zzG(0);
                            zzfb2.zzG(i10);
                            break;
                        } else if (i23 != 256) {
                            this.zzk = 256;
                            zzc2 = i10 - 1;
                            i15 = 13;
                            i16 = 2;
                        } else {
                            zzc2 = i10;
                            i15 = 13;
                            i16 = 2;
                        }
                    } else {
                        i11 = 1024;
                    }
                    this.zzk = i11;
                    zzc2 = i10;
                    i15 = 13;
                    i16 = 2;
                }
                this.zzp = (b10 & 8) >> 3;
                if (1 != ((b10 & 1) ^ 1)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                this.zzl = z10;
                if (!this.zzm) {
                    this.zzi = 1;
                    this.zzj = 0;
                } else {
                    zzi();
                }
                zzfb2.zzG(i10);
            } else if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 != 3) {
                        int min = Math.min(zzfb.zza(), this.zzs - this.zzj);
                        this.zzu.zzq(zzfb2, min);
                        int i24 = this.zzj + min;
                        this.zzj = i24;
                        int i25 = this.zzs;
                        if (i24 == i25) {
                            long j10 = this.zzt;
                            if (j10 != C.TIME_UNSET) {
                                this.zzu.zzs(j10, 1, i25, 0, (zzacd) null);
                                this.zzt += this.zzv;
                            }
                            zzh();
                        }
                    } else {
                        if (true != this.zzl) {
                            i12 = 5;
                        } else {
                            i12 = 7;
                        }
                        if (zzk(zzfb2, this.zzc.zza, i12)) {
                            this.zzc.zzj(0);
                            if (!this.zzq) {
                                int zzd6 = this.zzc.zzd(2) + 1;
                                if (zzd6 != 2) {
                                    zzes.zzf("AdtsReader", "Detected audio object type: " + zzd6 + ", but assuming AAC LC.");
                                }
                                this.zzc.zzl(5);
                                int zzd7 = this.zzc.zzd(3);
                                int i26 = this.zzo;
                                byte[] bArr = {(byte) (((i26 >> 1) & 7) | 16), (byte) (((zzd7 << 3) & 120) | ((i26 << 7) & 128))};
                                zzzy zza2 = zzzz.zza(bArr);
                                zzak zzak = new zzak();
                                zzak.zzH(this.zzf);
                                zzak.zzS(MimeTypes.AUDIO_AAC);
                                zzak.zzx(zza2.zzc);
                                zzak.zzw(zza2.zzb);
                                zzak.zzT(zza2.zza);
                                zzak.zzI(Collections.singletonList(bArr));
                                zzak.zzK(this.zze);
                                zzam zzY = zzak.zzY();
                                this.zzr = 1024000000 / ((long) zzY.zzA);
                                this.zzg.zzk(zzY);
                                this.zzq = true;
                            } else {
                                this.zzc.zzl(10);
                            }
                            this.zzc.zzl(4);
                            int zzd8 = this.zzc.zzd(13) - 7;
                            if (this.zzl) {
                                zzd8 -= 2;
                            }
                            zzj(this.zzg, this.zzr, 0, zzd8);
                        }
                    }
                } else if (zzk(zzfb2, this.zzd.zzI(), 10)) {
                    this.zzh.zzq(this.zzd, 10);
                    this.zzd.zzG(6);
                    zzj(this.zzh, 0, 10, 10 + this.zzd.zzk());
                }
            } else if (zzfb.zza() != 0) {
                zzfa zzfa = this.zzc;
                zzfa.zza[0] = zzfb.zzI()[zzfb.zzc()];
                zzfa.zzj(2);
                int zzd9 = this.zzc.zzd(4);
                int i27 = this.zzo;
                if (i27 == -1 || zzd9 == i27) {
                    if (!this.zzm) {
                        this.zzm = true;
                        this.zzn = this.zzp;
                        this.zzo = zzd9;
                    }
                    zzi();
                } else {
                    zzg();
                }
            }
        }
    }

    public final void zzb(zzabe zzabe, zzaka zzaka) {
        zzaka.zzc();
        this.zzf = zzaka.zzb();
        zzace zzv2 = zzabe.zzv(zzaka.zza(), 1);
        this.zzg = zzv2;
        this.zzu = zzv2;
        if (this.zzb) {
            zzaka.zzc();
            zzace zzv3 = zzabe.zzv(zzaka.zza(), 5);
            this.zzh = zzv3;
            zzak zzak = new zzak();
            zzak.zzH(zzaka.zzb());
            zzak.zzS(MimeTypes.APPLICATION_ID3);
            zzv3.zzk(zzak.zzY());
            return;
        }
        this.zzh = new zzaba();
    }

    public final void zzc(boolean z10) {
    }

    public final void zzd(long j10, int i10) {
        if (j10 != C.TIME_UNSET) {
            this.zzt = j10;
        }
    }

    public final void zze() {
        this.zzt = C.TIME_UNSET;
        zzg();
    }
}
