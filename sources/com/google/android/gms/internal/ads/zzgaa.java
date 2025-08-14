package com.google.android.gms.internal.ads;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public final class zzgaa {
    private final List zza = new ArrayList();
    private final zzgjt zzb = zzgjt.zza;
    private boolean zzc = false;

    /* access modifiers changed from: private */
    public final void zzd() {
        for (zzfzy zzj : this.zza) {
            zzj.zza = false;
        }
    }

    public final zzgaa zza(zzfzy zzfzy) {
        if (zzfzy.zzf == null) {
            if (zzfzy.zza) {
                zzd();
            }
            zzfzy.zzf = this;
            this.zza.add(zzfzy);
            return this;
        }
        throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
    }

    public final zzgad zzb() throws GeneralSecurityException {
        byte b10;
        Object obj;
        if (!this.zzc) {
            this.zzc = true;
            zzgna zzd = zzgnd.zzd();
            List list = this.zza;
            int i10 = 0;
            while (i10 < list.size() - 1) {
                if (((zzfzy) list.get(i10)).zze != zzfzz.zza || ((zzfzy) list.get(i10 + 1)).zze == zzfzz.zza) {
                    i10++;
                } else {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
            HashSet hashSet = new HashSet();
            Integer num = null;
            for (zzfzy zzfzy : this.zza) {
                zzfzu unused = zzfzy.zzb;
                if (zzfzy.zze != null) {
                    int i11 = 3;
                    if (zzfzy.zze == zzfzz.zza) {
                        b10 = 0;
                        while (true) {
                            if (b10 != 0 && !hashSet.contains(Integer.valueOf(b10))) {
                                break;
                            }
                            SecureRandom secureRandom = new SecureRandom();
                            byte[] bArr = new byte[4];
                            byte b11 = 0;
                            while (b11 == 0) {
                                secureRandom.nextBytes(bArr);
                                byte b12 = bArr[0] & Ascii.DEL;
                                byte b13 = bArr[1] & UnsignedBytes.MAX_VALUE;
                                byte b14 = bArr[2] & UnsignedBytes.MAX_VALUE;
                                b11 = (b12 << Ascii.CAN) | (b13 << 16) | (b14 << 8) | (bArr[3] & UnsignedBytes.MAX_VALUE);
                            }
                            b10 = b11;
                        }
                    } else {
                        zzfzz unused2 = zzfzy.zze;
                        b10 = 0;
                    }
                    Integer valueOf = Integer.valueOf(b10);
                    if (!hashSet.contains(valueOf)) {
                        hashSet.add(valueOf);
                        zzfzp unused3 = zzfzy.zzc;
                        zzgah zzh = zzfzy.zzd;
                        zzfzu zzc2 = zzfzy.zzc();
                        if (!zzfzu.zza.equals(zzc2)) {
                            if (zzfzu.zzb.equals(zzc2)) {
                                i11 = 4;
                            } else if (zzfzu.zzc.equals(zzc2)) {
                                i11 = 5;
                            } else {
                                throw new IllegalStateException("Unknown key status");
                            }
                        }
                        if (zzh instanceof zzgfz) {
                            obj = ((zzgfz) zzh).zza();
                        } else {
                            obj = zzggi.zzc().zzd(zzh, zzghd.class);
                        }
                        zzghd zzghd = (zzghd) obj;
                        zzgmq zza2 = zzgar.zza(zzghd.zzc());
                        zzgnb zzd2 = zzgnc.zzd();
                        zzd2.zzb(b10);
                        zzd2.zzd(i11);
                        zzd2.zza(zza2);
                        zzd2.zzc(zzghd.zzc().zzf());
                        zzd.zza((zzgnc) zzd2.zzal());
                        if (zzfzy.zza) {
                            if (num == null) {
                                num = valueOf;
                            } else {
                                throw new GeneralSecurityException("Two primaries were set");
                            }
                        }
                    } else {
                        throw new GeneralSecurityException("Id " + b10 + " is used twice in the keyset");
                    }
                } else {
                    throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
                }
            }
            if (num != null) {
                zzd.zzb(num.intValue());
                return zzgad.zzb((zzgnd) zzd.zzal(), this.zzb);
            }
            throw new GeneralSecurityException("No primary was set");
        }
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }
}
