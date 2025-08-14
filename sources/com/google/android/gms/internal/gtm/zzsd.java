package com.google.android.gms.internal.gtm;

import android.util.Log;
import com.google.android.gms.tagmanager.zzfu;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class zzsd {
    public static zzam zza(zzam zzam) {
        zzan zzg = zzam.zzg();
        zzg.zzt(zzat.STRING);
        zzg.zzt(zzam.zzh());
        zzg.zzi();
        zzg.zza(zzam.zzr());
        zzg.zzo(zzam.zzP());
        return (zzam) zzg.zzD();
    }

    public static zzrv zzb(zzac zzac) throws zzsc {
        zzam[] zzamArr = new zzam[zzac.zzf()];
        for (int i10 = 0; i10 < zzac.zzf(); i10++) {
            zze(i10, zzac, zzamArr, new HashSet(0));
        }
        zzrx zzrx = new zzrx((zzrw) null);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < zzac.zze(); i11++) {
            arrayList.add(zzf(zzac.zzi(i11), zzac, zzamArr));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < zzac.zzc(); i12++) {
            arrayList2.add(zzf(zzac.zzh(i12), zzac, zzamArr));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i13 = 0; i13 < zzac.zza(); i13++) {
            zzrr zzf = zzf(zzac.zzg(i13), zzac, zzamArr);
            zzrx.zzb(zzf);
            arrayList3.add(zzf);
        }
        for (zzae zzae : zzac.zzq()) {
            zzsb zzsb = new zzsb((zzsa) null);
            for (Integer intValue : zzae.zzh()) {
                zzsb.zzg((zzrr) arrayList2.get(intValue.intValue()));
            }
            for (Integer intValue2 : zzae.zzg()) {
                zzsb.zzf((zzrr) arrayList2.get(intValue2.intValue()));
            }
            for (Integer intValue3 : zzae.zze()) {
                zzsb.zzd((zzrr) arrayList.get(intValue3.intValue()));
            }
            for (Integer intValue4 : zzae.zzf()) {
                zzsb.zze(zzac.zzm(intValue4.intValue()).zzq());
            }
            for (Integer intValue5 : zzae.zzk()) {
                zzsb.zzj((zzrr) arrayList.get(intValue5.intValue()));
            }
            for (Integer intValue6 : zzae.zzl()) {
                zzsb.zzk(zzac.zzm(intValue6.intValue()).zzq());
            }
            for (Integer intValue7 : zzae.zzc()) {
                zzsb.zzb((zzrr) arrayList3.get(intValue7.intValue()));
            }
            for (Integer intValue8 : zzae.zzd()) {
                zzsb.zzc(zzac.zzm(intValue8.intValue()).zzq());
            }
            for (Integer intValue9 : zzae.zzi()) {
                zzsb.zzh((zzrr) arrayList3.get(intValue9.intValue()));
            }
            for (Integer intValue10 : zzae.zzj()) {
                zzsb.zzi(zzac.zzm(intValue10.intValue()).zzq());
            }
            zzrx.zzc(zzsb.zza());
        }
        zzrx.zze(zzac.zzn());
        zzrx.zzd(zzac.zzd());
        return zzrx.zza();
    }

    public static void zzc(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    private static zzag zzd(zzam zzam) throws zzsc {
        zzxh zzxh = zzag.zza;
        if (!zzam.zzV(zzxh)) {
            zzh("Expected a ServingValue and didn't get one. Value is: ".concat(String.valueOf(zzam)));
        }
        return (zzag) zzam.zzU(zzxh);
    }

    private static zzam zze(int i10, zzac zzac, zzam[] zzamArr, Set set) throws zzsc {
        zzan zzan;
        Integer valueOf = Integer.valueOf(i10);
        if (set.contains(valueOf)) {
            String obj = set.toString();
            zzh("Value cycle detected.  Current value reference: " + i10 + ".  Previous value references: " + obj + ".");
        }
        zzan zzan2 = (zzan) ((zzam) zzg(zzac.zzr(), i10, "values")).zzZ();
        zzam zzam = zzamArr[i10];
        if (zzam != null) {
            return zzam;
        }
        set.add(valueOf);
        zzat zzat = zzat.STRING;
        switch (zzan2.zzu().ordinal()) {
            case 0:
            case 4:
            case 5:
            case 7:
                zzan = zzan2;
                break;
            case 1:
                zzag zzd = zzd((zzam) zzan2.zzD());
                zzan zzan3 = (zzan) zza((zzam) zzan2.zzD()).zzZ();
                zzan3.zzj();
                for (Integer intValue : zzd.zzf()) {
                    zzan3.zze(zze(intValue.intValue(), zzac, zzamArr, set));
                }
                zzan = zzan3;
                break;
            case 2:
                zzan = (zzan) zza((zzam) zzan2.zzD()).zzZ();
                zzag zzd2 = zzd((zzam) zzan2.zzD());
                if (zzd2.zzc() != zzd2.zzd()) {
                    int zzc = zzd2.zzc();
                    int zzd3 = zzd2.zzd();
                    zzh("Uneven map keys (" + zzc + ") and map values (" + zzd3 + ")");
                }
                zzan.zzk();
                zzan.zzl();
                for (Integer intValue2 : zzd2.zzg()) {
                    zzan.zzf(zze(intValue2.intValue(), zzac, zzamArr, set));
                }
                for (Integer intValue3 : zzd2.zzh()) {
                    zzan.zzg(zze(intValue3.intValue(), zzac, zzamArr, set));
                }
                break;
            case 3:
                zzan = (zzan) zza((zzam) zzan2.zzD()).zzZ();
                zzan.zzr(zzfu.zzm(zzfu.zzk(zze(zzd((zzam) zzan2.zzD()).zza(), zzac, zzamArr, set))));
                break;
            case 6:
                zzan = (zzan) zza((zzam) zzan2.zzD()).zzZ();
                zzag zzd4 = zzd((zzam) zzan2.zzD());
                zzan.zzm();
                for (Integer intValue4 : zzd4.zzi()) {
                    zzan.zzh(zze(intValue4.intValue(), zzac, zzamArr, set));
                }
                break;
            default:
                zzan = null;
                break;
        }
        if (zzan == null) {
            zzh("Invalid value: ".concat(zzan2.toString()));
        }
        zzamArr[i10] = (zzam) zzan.zzD();
        set.remove(Integer.valueOf(i10));
        return (zzam) zzan.zzD();
    }

    private static zzrr zzf(zzu zzu, zzac zzac, zzam[] zzamArr) throws zzsc {
        zzrt zzrt = new zzrt((zzrs) null);
        for (Integer intValue : zzu.zzc()) {
            zzaa zzaa = (zzaa) zzg(zzac.zzp(), intValue.intValue(), "properties");
            String str = (String) zzg(zzac.zzo(), zzaa.zza(), UserMetadata.KEYDATA_FILENAME);
            int zzc = zzaa.zzc();
            if (zzc < 0 || zzc >= zzamArr.length) {
                zzh("Index out of bounds detected: " + zzc + " in values");
            }
            zzam zzam = zzamArr[zzc];
            if (zzb.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzrt.zzc(zzam);
            } else {
                zzrt.zzb(str, zzam);
            }
        }
        return zzrt.zza();
    }

    private static Object zzg(List list, int i10, String str) throws zzsc {
        if (i10 < 0 || i10 >= list.size()) {
            zzh("Index out of bounds detected: " + i10 + " in " + str);
        }
        return list.get(i10);
    }

    private static void zzh(String str) throws zzsc {
        Log.e("GoogleTagManager", str);
        throw new zzsc(str);
    }
}
