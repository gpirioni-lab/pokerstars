package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.List;

final class zzuk implements zzzg {
    private final zzuj zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzuk(zzuj zzuj) {
        byte[] bArr = zzxs.zzd;
        this.zza = zzuj;
        zzuj.zzc = this;
    }

    private final Object zzR(zzzh zzzh, zzwt zzwt) throws IOException {
        Object zze = zzzh.zze();
        zzT(zze, zzzh, zzwt);
        zzzh.zzf(zze);
        return zze;
    }

    private final Object zzS(zzzh zzzh, zzwt zzwt) throws IOException {
        Object zze = zzzh.zze();
        zzU(zze, zzzh, zzwt);
        zzzh.zzf(zze);
        return zze;
    }

    private final void zzT(Object obj, zzzh zzzh, zzwt zzwt) throws IOException {
        int i10 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzzh.zzh(obj, this, zzwt);
            if (this.zzb != this.zzc) {
                throw zzxu.zzg();
            }
        } finally {
            this.zzc = i10;
        }
    }

    private final void zzU(Object obj, zzzh zzzh, zzwt zzwt) throws IOException {
        int zzn = this.zza.zzn();
        zzuj zzuj = this.zza;
        if (zzuj.zza < zzuj.zzb) {
            int zze = zzuj.zze(zzn);
            this.zza.zza++;
            zzzh.zzh(obj, this, zzwt);
            this.zza.zzz(0);
            zzuj zzuj2 = this.zza;
            zzuj2.zza--;
            zzuj2.zzA(zze);
            return;
        }
        throw new zzxu("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    private final void zzV(int i10) throws IOException {
        if (this.zza.zzd() != i10) {
            throw zzxu.zzj();
        }
    }

    private final void zzW(int i10) throws IOException {
        if ((this.zzb & 7) != i10) {
            throw zzxu.zza();
        }
    }

    private static final void zzX(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw zzxu.zzg();
        }
    }

    private static final void zzY(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw zzxu.zzg();
        }
    }

    public static zzuk zzq(zzuj zzuj) {
        zzuk zzuk = zzuj.zzc;
        return zzuk != null ? zzuk : new zzuk(zzuj);
    }

    public final void zzA(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzxk.zzh(this.zza.zzf());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzxk.zzh(this.zza.zzf());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzB(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                int zzn = this.zza.zzn();
                zzX(zzn);
                int zzd2 = this.zza.zzd() + zzn;
                do {
                    zzxk.zzh(this.zza.zzg());
                } while (this.zza.zzd() < zzd2);
            } else if (i10 == 5) {
                do {
                    zzxk.zzh(this.zza.zzg());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 2) {
                int zzn2 = this.zza.zzn();
                zzX(zzn2);
                int zzd3 = this.zza.zzd() + zzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzd() < zzd3);
            } else if (i11 == 5) {
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzC(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            int i10 = this.zzb & 7;
            if (i10 == 1) {
                do {
                    zzyj.zzf(this.zza.zzo());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzn = this.zza.zzn();
                zzY(zzn);
                int zzd2 = this.zza.zzd() + zzn;
                do {
                    zzyj.zzf(this.zza.zzo());
                } while (this.zza.zzd() < zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzn2 = this.zza.zzn();
                zzY(zzn2);
                int zzd3 = this.zza.zzd() + zzn2;
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                } while (this.zza.zzd() < zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzD(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzxa) {
            zzxa zzxa = (zzxa) list;
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                int zzn = this.zza.zzn();
                zzX(zzn);
                int zzd2 = this.zza.zzd() + zzn;
                do {
                    zzxa.zze(this.zza.zzc());
                } while (this.zza.zzd() < zzd2);
            } else if (i10 == 5) {
                do {
                    zzxa.zze(this.zza.zzc());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 2) {
                int zzn2 = this.zza.zzn();
                zzX(zzn2);
                int zzd3 = this.zza.zzd() + zzn2;
                do {
                    list.add(Float.valueOf(this.zza.zzc()));
                } while (this.zza.zzd() < zzd3);
            } else if (i11 == 5) {
                do {
                    list.add(Float.valueOf(this.zza.zzc()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else {
                throw zzxu.zza();
            }
        }
    }

    @Deprecated
    public final void zzE(List list, zzzh zzzh, zzwt zzwt) throws IOException {
        int zzm;
        int i10 = this.zzb;
        if ((i10 & 7) == 3) {
            do {
                list.add(zzR(zzzh, zzwt));
                if (!this.zza.zzC() && this.zzd == 0) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == i10);
            this.zzd = zzm;
            return;
        }
        throw zzxu.zza();
    }

    public final void zzF(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzxk.zzh(this.zza.zzh());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzxk.zzh(this.zza.zzh());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzG(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzyj.zzf(this.zza.zzp());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzyj.zzf(this.zza.zzp());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzH(List list, zzzh zzzh, zzwt zzwt) throws IOException {
        int zzm;
        int i10 = this.zzb;
        if ((i10 & 7) == 2) {
            do {
                list.add(zzS(zzzh, zzwt));
                if (!this.zza.zzC() && this.zzd == 0) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == i10);
            this.zzd = zzm;
            return;
        }
        throw zzxu.zza();
    }

    public final void zzI(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            int i10 = this.zzb & 7;
            if (i10 == 2) {
                int zzn = this.zza.zzn();
                zzX(zzn);
                int zzd2 = this.zza.zzd() + zzn;
                do {
                    zzxk.zzh(this.zza.zzk());
                } while (this.zza.zzd() < zzd2);
            } else if (i10 == 5) {
                do {
                    zzxk.zzh(this.zza.zzk());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 2) {
                int zzn2 = this.zza.zzn();
                zzX(zzn2);
                int zzd3 = this.zza.zzd() + zzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzk()));
                } while (this.zza.zzd() < zzd3);
            } else if (i11 == 5) {
                do {
                    list.add(Integer.valueOf(this.zza.zzk()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzJ(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            int i10 = this.zzb & 7;
            if (i10 == 1) {
                do {
                    zzyj.zzf(this.zza.zzt());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzn = this.zza.zzn();
                zzY(zzn);
                int zzd2 = this.zza.zzd() + zzn;
                do {
                    zzyj.zzf(this.zza.zzt());
                } while (this.zza.zzd() < zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzt()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzn2 = this.zza.zzn();
                zzY(zzn2);
                int zzd3 = this.zza.zzd() + zzn2;
                do {
                    list.add(Long.valueOf(this.zza.zzt()));
                } while (this.zza.zzd() < zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzK(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzxk.zzh(this.zza.zzl());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzxk.zzh(this.zza.zzl());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzl()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzl()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzL(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzyj.zzf(this.zza.zzu());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzyj.zzf(this.zza.zzu());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzu()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzu()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzM(List list, boolean z10) throws IOException {
        String str;
        int zzm;
        int zzm2;
        if ((this.zzb & 7) != 2) {
            throw zzxu.zza();
        } else if ((list instanceof zzyc) && !z10) {
            zzyc zzyc = (zzyc) list;
            do {
                zzyc.zzi(zzp());
                if (!this.zza.zzC()) {
                    zzm2 = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm2 == this.zzb);
            this.zzd = zzm2;
        } else {
            do {
                if (z10) {
                    str = zzu();
                } else {
                    str = zzt();
                }
                list.add(str);
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            this.zzd = zzm;
        }
    }

    public final void zzN(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzxk) {
            zzxk zzxk = (zzxk) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzxk.zzh(this.zza.zzn());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzxk.zzh(this.zza.zzn());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzn()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzn()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzO(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzyj) {
            zzyj zzyj = (zzyj) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzyj.zzf(this.zza.zzv());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzyj.zzf(this.zza.zzv());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzv()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzv()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final boolean zzP() throws IOException {
        zzW(0);
        return this.zza.zzD();
    }

    public final boolean zzQ() throws IOException {
        int i10;
        if (this.zza.zzC() || (i10 = this.zzb) == this.zzc) {
            return false;
        }
        return this.zza.zzE(i10);
    }

    public final double zza() throws IOException {
        zzW(1);
        return this.zza.zzb();
    }

    public final float zzb() throws IOException {
        zzW(5);
        return this.zza.zzc();
    }

    public final int zzc() throws IOException {
        int i10 = this.zzd;
        if (i10 != 0) {
            this.zzb = i10;
            this.zzd = 0;
        } else {
            i10 = this.zza.zzm();
            this.zzb = i10;
        }
        if (i10 == 0 || i10 == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return i10 >>> 3;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() throws IOException {
        zzW(0);
        return this.zza.zzf();
    }

    public final int zzf() throws IOException {
        zzW(5);
        return this.zza.zzg();
    }

    public final int zzg() throws IOException {
        zzW(0);
        return this.zza.zzh();
    }

    public final int zzh() throws IOException {
        zzW(5);
        return this.zza.zzk();
    }

    public final int zzi() throws IOException {
        zzW(0);
        return this.zza.zzl();
    }

    public final int zzj() throws IOException {
        zzW(0);
        return this.zza.zzn();
    }

    public final long zzk() throws IOException {
        zzW(1);
        return this.zza.zzo();
    }

    public final long zzl() throws IOException {
        zzW(0);
        return this.zza.zzp();
    }

    public final long zzm() throws IOException {
        zzW(1);
        return this.zza.zzt();
    }

    public final long zzn() throws IOException {
        zzW(0);
        return this.zza.zzu();
    }

    public final long zzo() throws IOException {
        zzW(0);
        return this.zza.zzv();
    }

    public final zzud zzp() throws IOException {
        zzW(2);
        return this.zza.zzw();
    }

    @Deprecated
    public final Object zzr(Class cls, zzwt zzwt) throws IOException {
        zzW(3);
        return zzR(zzzd.zza().zzb(cls), zzwt);
    }

    public final Object zzs(Class cls, zzwt zzwt) throws IOException {
        zzW(2);
        return zzS(zzzd.zza().zzb(cls), zzwt);
    }

    public final String zzt() throws IOException {
        zzW(2);
        return this.zza.zzx();
    }

    public final String zzu() throws IOException {
        zzW(2);
        return this.zza.zzy();
    }

    public final void zzv(Object obj, zzzh zzzh, zzwt zzwt) throws IOException {
        zzW(3);
        zzT(obj, zzzh, zzwt);
    }

    public final void zzw(Object obj, zzzh zzzh, zzwt zzwt) throws IOException {
        zzW(2);
        zzU(obj, zzzh, zzwt);
    }

    public final void zzx(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzts) {
            zzts zzts = (zzts) list;
            int i10 = this.zzb & 7;
            if (i10 == 0) {
                do {
                    zzts.zze(this.zza.zzD());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzd2 = this.zza.zzd() + this.zza.zzn();
                do {
                    zzts.zze(this.zza.zzD());
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 0) {
                do {
                    list.add(Boolean.valueOf(this.zza.zzD()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzd3 = this.zza.zzd() + this.zza.zzn();
                do {
                    list.add(Boolean.valueOf(this.zza.zzD()));
                } while (this.zza.zzd() < zzd3);
                zzV(zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }

    public final void zzy(List list) throws IOException {
        int zzm;
        if ((this.zzb & 7) == 2) {
            do {
                list.add(zzp());
                if (!this.zza.zzC()) {
                    zzm = this.zza.zzm();
                } else {
                    return;
                }
            } while (zzm == this.zzb);
            this.zzd = zzm;
            return;
        }
        throw zzxu.zza();
    }

    public final void zzz(List list) throws IOException {
        int zzm;
        int zzm2;
        if (list instanceof zzwq) {
            zzwq zzwq = (zzwq) list;
            int i10 = this.zzb & 7;
            if (i10 == 1) {
                do {
                    zzwq.zze(this.zza.zzb());
                    if (!this.zza.zzC()) {
                        zzm2 = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm2 == this.zzb);
                this.zzd = zzm2;
            } else if (i10 == 2) {
                int zzn = this.zza.zzn();
                zzY(zzn);
                int zzd2 = this.zza.zzd() + zzn;
                do {
                    zzwq.zze(this.zza.zzb());
                } while (this.zza.zzd() < zzd2);
            } else {
                throw zzxu.zza();
            }
        } else {
            int i11 = this.zzb & 7;
            if (i11 == 1) {
                do {
                    list.add(Double.valueOf(this.zza.zzb()));
                    if (!this.zza.zzC()) {
                        zzm = this.zza.zzm();
                    } else {
                        return;
                    }
                } while (zzm == this.zzb);
                this.zzd = zzm;
            } else if (i11 == 2) {
                int zzn2 = this.zza.zzn();
                zzY(zzn2);
                int zzd3 = this.zza.zzd() + zzn2;
                do {
                    list.add(Double.valueOf(this.zza.zzb()));
                } while (this.zza.zzd() < zzd3);
            } else {
                throw zzxu.zza();
            }
        }
    }
}
