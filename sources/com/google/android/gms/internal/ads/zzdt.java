package com.google.android.gms.internal.ads;

import java.nio.ShortBuffer;
import java.util.Arrays;

final class zzdt {
    private final int zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final float zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final short[] zzi;
    private short[] zzj;
    private int zzk;
    private short[] zzl;
    private int zzm;
    private short[] zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;

    public zzdt(int i10, int i11, float f10, float f11, int i12) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = f10;
        this.zzd = f11;
        this.zze = ((float) i10) / ((float) i12);
        this.zzf = i10 / 400;
        int i13 = i10 / 65;
        this.zzg = i13;
        int i14 = i13 + i13;
        this.zzh = i14;
        this.zzi = new short[i14];
        int i15 = i14 * i11;
        this.zzj = new short[i15];
        this.zzl = new short[i15];
        this.zzn = new short[i15];
    }

    private final int zzg(short[] sArr, int i10, int i11, int i12) {
        int i13 = i10 * this.zzb;
        int i14 = 1;
        int i15 = 255;
        int i16 = 0;
        int i17 = 0;
        while (i11 <= i12) {
            int i18 = 0;
            for (int i19 = 0; i19 < i11; i19++) {
                i18 += Math.abs(sArr[i13 + i19] - sArr[(i13 + i11) + i19]);
            }
            int i20 = i18 * i16;
            int i21 = i14 * i11;
            if (i20 < i21) {
                i14 = i18;
            }
            if (i20 < i21) {
                i16 = i11;
            }
            int i22 = i18 * i15;
            int i23 = i17 * i11;
            if (i22 > i23) {
                i17 = i18;
            }
            if (i22 > i23) {
                i15 = i11;
            }
            i11++;
        }
        this.zzu = i14 / i16;
        this.zzv = i17 / i15;
        return i16;
    }

    private final void zzh(short[] sArr, int i10, int i11) {
        short[] zzl2 = zzl(this.zzl, this.zzm, i11);
        this.zzl = zzl2;
        int i12 = this.zzb;
        System.arraycopy(sArr, i10 * i12, zzl2, this.zzm * i12, i12 * i11);
        this.zzm += i11;
    }

    private final void zzi(short[] sArr, int i10, int i11) {
        int i12 = this.zzh / i11;
        int i13 = this.zzb;
        int i14 = i11 * i13;
        int i15 = i10 * i13;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                i17 += sArr[(i16 * i14) + i15 + i18];
            }
            this.zzi[i16] = (short) (i17 / i14);
        }
    }

    private static void zzj(int i10, int i11, short[] sArr, int i12, short[] sArr2, int i13, short[] sArr3, int i14) {
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = (i13 * i11) + i15;
            int i17 = (i14 * i11) + i15;
            int i18 = (i12 * i11) + i15;
            for (int i19 = 0; i19 < i10; i19++) {
                sArr[i18] = (short) (((sArr2[i16] * (i10 - i19)) + (sArr3[i17] * i19)) / i10);
                i18 += i11;
                i16 += i11;
                i17 += i11;
            }
        }
    }

    private final void zzk() {
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20 = this.zzm;
        float f10 = this.zzc;
        float f11 = this.zzd;
        float f12 = f10 / f11;
        float f13 = this.zze * f11;
        double d10 = (double) f12;
        float f14 = 1.0f;
        int i21 = 1;
        if (d10 > 1.00001d || d10 < 0.99999d) {
            int i22 = this.zzk;
            if (i22 >= this.zzh) {
                int i23 = 0;
                while (true) {
                    int i24 = this.zzr;
                    if (i24 > 0) {
                        int min = Math.min(this.zzh, i24);
                        zzh(this.zzj, i23, min);
                        this.zzr -= min;
                        i23 += min;
                    } else {
                        short[] sArr = this.zzj;
                        int i25 = this.zza;
                        if (i25 > 4000) {
                            i14 = i25 / 4000;
                        } else {
                            i14 = 1;
                        }
                        if (this.zzb == i21 && i14 == i21) {
                            i15 = zzg(sArr, i23, this.zzf, this.zzg);
                        } else {
                            zzi(sArr, i23, i14);
                            int zzg2 = zzg(this.zzi, 0, this.zzf / i14, this.zzg / i14);
                            if (i14 != i21) {
                                int i26 = zzg2 * i14;
                                int i27 = i14 * 4;
                                int i28 = this.zzf;
                                int i29 = i26 - i27;
                                if (i29 >= i28) {
                                    i28 = i29;
                                }
                                int i30 = i26 + i27;
                                int i31 = this.zzg;
                                if (i30 > i31) {
                                    i30 = i31;
                                }
                                if (this.zzb == i21) {
                                    i15 = zzg(sArr, i23, i28, i30);
                                } else {
                                    zzi(sArr, i23, i21);
                                    i15 = zzg(this.zzi, 0, i28, i30);
                                }
                            } else {
                                i15 = zzg2;
                            }
                        }
                        int i32 = this.zzu;
                        int i33 = this.zzv;
                        if (i32 == 0 || (i19 = this.zzs) == 0 || i33 > i32 * 3 || i32 + i32 <= this.zzt * 3) {
                            i16 = i15;
                        } else {
                            i16 = i19;
                        }
                        this.zzt = i32;
                        this.zzs = i15;
                        if (d10 > 1.0d) {
                            short[] sArr2 = this.zzj;
                            if (f12 >= 2.0f) {
                                i18 = (int) (((float) i16) / (-1.0f + f12));
                            } else {
                                this.zzr = (int) ((((float) i16) * (2.0f - f12)) / (-1.0f + f12));
                                i18 = i16;
                            }
                            short[] zzl2 = zzl(this.zzl, this.zzm, i18);
                            this.zzl = zzl2;
                            int i34 = i18;
                            short[] sArr3 = sArr2;
                            zzj(i18, this.zzb, zzl2, this.zzm, sArr3, i23, sArr3, i23 + i16);
                            this.zzm += i34;
                            i23 += i16 + i34;
                        } else {
                            int i35 = i16;
                            short[] sArr4 = this.zzj;
                            if (f12 < 0.5f) {
                                i17 = (int) ((((float) i35) * f12) / (f14 - f12));
                            } else {
                                this.zzr = (int) ((((float) i35) * ((f12 + f12) - 4.0f)) / (f14 - f12));
                                i17 = i35;
                            }
                            int i36 = i35 + i17;
                            short[] zzl3 = zzl(this.zzl, this.zzm, i36);
                            this.zzl = zzl3;
                            int i37 = this.zzb;
                            System.arraycopy(sArr4, i23 * i37, zzl3, this.zzm * i37, i37 * i35);
                            zzj(i17, this.zzb, this.zzl, this.zzm + i35, sArr4, i23 + i35, sArr4, i23);
                            this.zzm += i36;
                            i23 += i17;
                        }
                    }
                    if (this.zzh + i23 > i22) {
                        break;
                    }
                    f14 = 1.0f;
                    i21 = 1;
                }
                int i38 = this.zzk - i23;
                short[] sArr5 = this.zzj;
                int i39 = this.zzb;
                System.arraycopy(sArr5, i23 * i39, sArr5, 0, i39 * i38);
                this.zzk = i38;
                f14 = 1.0f;
            }
        } else {
            zzh(this.zzj, 0, this.zzk);
            this.zzk = 0;
        }
        if (f13 != f14 && this.zzm != i20) {
            int i40 = this.zza;
            int i41 = (int) (((float) i40) / f13);
            while (true) {
                if (i41 <= 16384 && i40 <= 16384) {
                    break;
                }
                i41 /= 2;
                i40 /= 2;
            }
            int i42 = this.zzm - i20;
            short[] zzl4 = zzl(this.zzn, this.zzo, i42);
            this.zzn = zzl4;
            short[] sArr6 = this.zzl;
            int i43 = this.zzb;
            System.arraycopy(sArr6, i20 * i43, zzl4, this.zzo * i43, i43 * i42);
            this.zzm = i20;
            this.zzo += i42;
            int i44 = 0;
            while (true) {
                i10 = this.zzo;
                i11 = i10 - 1;
                if (i44 >= i11) {
                    break;
                }
                while (true) {
                    i12 = this.zzp + 1;
                    int i45 = i12 * i41;
                    i13 = this.zzq;
                    if (i45 <= i13 * i40) {
                        break;
                    }
                    this.zzl = zzl(this.zzl, this.zzm, 1);
                    int i46 = 0;
                    while (true) {
                        int i47 = this.zzb;
                        if (i46 >= i47) {
                            break;
                        }
                        short[] sArr7 = this.zzl;
                        int i48 = this.zzm * i47;
                        short[] sArr8 = this.zzn;
                        int i49 = (i44 * i47) + i46;
                        short s10 = sArr8[i49];
                        short s11 = sArr8[i49 + i47];
                        int i50 = this.zzp;
                        int i51 = i50 * i41;
                        int i52 = (i50 + 1) * i41;
                        int i53 = i52 - (this.zzq * i40);
                        int i54 = i52 - i51;
                        sArr7[i48 + i46] = (short) (((s10 * i53) + ((i54 - i53) * s11)) / i54);
                        i46++;
                    }
                    this.zzq++;
                    this.zzm++;
                }
                this.zzp = i12;
                if (i12 == i40) {
                    this.zzp = 0;
                    if (i13 == i41) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zzdy.zzf(z10);
                    this.zzq = 0;
                }
                i44++;
            }
            if (i11 != 0) {
                short[] sArr9 = this.zzn;
                int i55 = this.zzb;
                System.arraycopy(sArr9, i11 * i55, sArr9, 0, (i10 - i11) * i55);
                this.zzo -= i11;
            }
        }
    }

    private final short[] zzl(short[] sArr, int i10, int i11) {
        int length = sArr.length;
        int i12 = this.zzb;
        int i13 = length / i12;
        if (i10 + i11 <= i13) {
            return sArr;
        }
        return Arrays.copyOf(sArr, (((i13 * 3) / 2) + i11) * i12);
    }

    public final int zza() {
        int i10 = this.zzm * this.zzb;
        return i10 + i10;
    }

    public final int zzb() {
        int i10 = this.zzk * this.zzb;
        return i10 + i10;
    }

    public final void zzc() {
        this.zzk = 0;
        this.zzm = 0;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        this.zzu = 0;
        this.zzv = 0;
    }

    public final void zzd(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.zzb, this.zzm);
        shortBuffer.put(this.zzl, 0, this.zzb * min);
        int i10 = this.zzm - min;
        this.zzm = i10;
        short[] sArr = this.zzl;
        int i11 = this.zzb;
        System.arraycopy(sArr, min * i11, sArr, 0, i10 * i11);
    }

    public final void zze() {
        int i10;
        int i11 = this.zzk;
        float f10 = this.zzc;
        float f11 = this.zzd;
        int i12 = this.zzm + ((int) ((((((float) i11) / (f10 / f11)) + ((float) this.zzo)) / (this.zze * f11)) + 0.5f));
        short[] sArr = this.zzj;
        int i13 = this.zzh;
        this.zzj = zzl(sArr, i11, i13 + i13 + i11);
        int i14 = 0;
        while (true) {
            int i15 = this.zzh;
            i10 = i15 + i15;
            int i16 = this.zzb;
            if (i14 >= i10 * i16) {
                break;
            }
            this.zzj[(i16 * i11) + i14] = 0;
            i14++;
        }
        this.zzk += i10;
        zzk();
        if (this.zzm > i12) {
            this.zzm = i12;
        }
        this.zzk = 0;
        this.zzr = 0;
        this.zzo = 0;
    }

    public final void zzf(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i10 = this.zzb;
        int i11 = remaining / i10;
        int i12 = i10 * i11;
        short[] zzl2 = zzl(this.zzj, this.zzk, i11);
        this.zzj = zzl2;
        shortBuffer.get(zzl2, this.zzk * this.zzb, (i12 + i12) / 2);
        this.zzk += i11;
        zzk();
    }
}
