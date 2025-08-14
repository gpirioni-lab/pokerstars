package com.google.android.gms.tagmanager;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzan;
import com.google.android.gms.internal.gtm.zzat;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@VisibleForTesting
public final class zzfu {
    private static final Long zza = new Long(0);
    private static final Double zzb = new Double(0.0d);
    private static final zzft zzc = zzft.zzd(0);
    private static final String zzd;
    private static final Boolean zze = new Boolean(false);
    private static final List zzf = new ArrayList(0);
    private static final Map zzg = new HashMap();
    private static final zzam zzh;

    static {
        String str = new String("");
        zzd = str;
        zzh = zzb(str);
    }

    public static zzam zza() {
        return zzh;
    }

    public static zzam zzb(Object obj) {
        String str;
        zzan zzg2 = zzam.zzg();
        zzat zzat = zzat.STRING;
        zzg2.zzt(zzat);
        if (obj instanceof zzam) {
            return (zzam) obj;
        }
        boolean z10 = false;
        if (obj instanceof String) {
            zzg2.zzt(zzat);
            zzg2.zzs((String) obj);
        } else if (obj instanceof List) {
            zzg2.zzt(zzat.LIST);
            List<Object> list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            boolean z11 = false;
            for (Object zzb2 : list) {
                zzam zzb3 = zzb(zzb2);
                zzam zzam = zzh;
                if (zzb3 == zzam) {
                    return zzam;
                }
                if (z11 || zzb3.zzP()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                arrayList.add(zzb3);
            }
            zzg2.zzj();
            zzg2.zzb(arrayList);
            z10 = z11;
        } else if (obj instanceof Map) {
            zzg2.zzt(zzat.MAP);
            Set<Map.Entry> entrySet = ((Map) obj).entrySet();
            ArrayList arrayList2 = new ArrayList(entrySet.size());
            ArrayList arrayList3 = new ArrayList(entrySet.size());
            boolean z12 = false;
            for (Map.Entry entry : entrySet) {
                zzam zzb4 = zzb(entry.getKey());
                zzam zzb5 = zzb(entry.getValue());
                zzam zzam2 = zzh;
                if (zzb4 == zzam2 || zzb5 == zzam2) {
                    return zzam2;
                }
                if (z12 || zzb4.zzP() || zzb5.zzP()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                arrayList2.add(zzb4);
                arrayList3.add(zzb5);
            }
            zzg2.zzk();
            zzg2.zzc(arrayList2);
            zzg2.zzl();
            zzg2.zzd(arrayList3);
            z10 = z12;
        } else if (zzq(obj)) {
            zzg2.zzt(zzat);
            zzg2.zzs(obj.toString());
        } else if (zzr(obj)) {
            zzg2.zzt(zzat.INTEGER);
            zzg2.zzq(zzo(obj));
        } else if (obj instanceof Boolean) {
            zzg2.zzt(zzat.BOOLEAN);
            zzg2.zzn(((Boolean) obj).booleanValue());
        } else {
            if (obj == null) {
                str = "null";
            } else {
                str = obj.getClass().toString();
            }
            Log.e("GoogleTagManager", "Converting to Value from unknown object type: ".concat(String.valueOf(str)));
            return zzh;
        }
        zzg2.zzo(z10);
        return (zzam) zzg2.zzD();
    }

    public static zzft zzc() {
        return zzc;
    }

    public static zzft zzd(Object obj) {
        if (obj instanceof zzft) {
            return (zzft) obj;
        }
        if (zzr(obj)) {
            return zzft.zzd(zzo(obj));
        }
        if (zzq(obj)) {
            return zzft.zzc(Double.valueOf(zzn(obj)));
        }
        return zzp(zzm(obj));
    }

    public static Boolean zze() {
        return zze;
    }

    public static Boolean zzf(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        String zzm = zzm(obj);
        if (mpsrvConstants.PYRC2LTrue.equalsIgnoreCase(zzm)) {
            return Boolean.TRUE;
        }
        if (mpsrvConstants.PYRC2LFalse.equalsIgnoreCase(zzm)) {
            return Boolean.FALSE;
        }
        return zze;
    }

    public static Double zzg() {
        return zzb;
    }

    public static Double zzh(Object obj) {
        if (zzq(obj)) {
            return Double.valueOf(zzn(obj));
        }
        zzft zzp = zzp(zzm(obj));
        if (zzp == zzc) {
            return zzb;
        }
        return Double.valueOf(zzp.doubleValue());
    }

    public static Long zzi() {
        return zza;
    }

    public static Long zzj(Object obj) {
        if (zzr(obj)) {
            return Long.valueOf(zzo(obj));
        }
        zzft zzp = zzp(zzm(obj));
        if (zzp == zzc) {
            return zza;
        }
        return Long.valueOf(zzp.zzb());
    }

    public static Object zzk(zzam zzam) {
        if (zzam == null) {
            return null;
        }
        zzat zzat = zzat.STRING;
        switch (zzam.zzh().ordinal()) {
            case 0:
                return zzam.zzq();
            case 1:
                ArrayList arrayList = new ArrayList(zzam.zza());
                for (zzam zzk : zzam.zzs()) {
                    Object zzk2 = zzk(zzk);
                    if (zzk2 == null) {
                        return null;
                    }
                    arrayList.add(zzk2);
                }
                return arrayList;
            case 2:
                if (zzam.zzc() != zzam.zzd()) {
                    Log.e("GoogleTagManager", "Converting an invalid value to object: ".concat(zzam.toString()));
                    return null;
                }
                HashMap hashMap = new HashMap(zzam.zzd());
                for (int i10 = 0; i10 < zzam.zzc(); i10++) {
                    Object zzk3 = zzk(zzam.zzl(i10));
                    Object zzk4 = zzk(zzam.zzm(i10));
                    if (zzk3 == null || zzk4 == null) {
                        return null;
                    }
                    hashMap.put(zzk3, zzk4);
                }
                return hashMap;
            case 3:
                Log.e("GoogleTagManager", "Trying to convert a macro reference to object");
                return null;
            case 4:
                Log.e("GoogleTagManager", "Trying to convert a function id to object");
                return null;
            case 5:
                return Long.valueOf(zzam.zzf());
            case 6:
                StringBuilder sb2 = new StringBuilder();
                for (zzam zzk5 : zzam.zzt()) {
                    String zzm = zzm(zzk(zzk5));
                    if (zzm == zzd) {
                        return null;
                    }
                    sb2.append(zzm);
                }
                return sb2.toString();
            case 7:
                return Boolean.valueOf(zzam.zzO());
            default:
                Log.e("GoogleTagManager", "Failed to convert a value of type: ".concat(String.valueOf(zzam.zzh())));
                return null;
        }
    }

    public static String zzl() {
        return zzd;
    }

    public static String zzm(Object obj) {
        return obj == null ? zzd : obj.toString();
    }

    private static double zzn(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        Log.e("GoogleTagManager", "getDouble received non-Number");
        return 0.0d;
    }

    private static long zzo(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        Log.e("GoogleTagManager", "getInt64 received non-Number");
        return 0;
    }

    private static zzft zzp(String str) {
        try {
            return zzft.zze(str);
        } catch (NumberFormatException unused) {
            Log.e("GoogleTagManager", "Failed to convert '" + str + "' to a number.");
            return zzc;
        }
    }

    private static boolean zzq(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Float) || ((obj instanceof zzft) && ((zzft) obj).zzf())) {
            return true;
        }
        return false;
    }

    private static boolean zzr(Object obj) {
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || ((obj instanceof zzft) && ((zzft) obj).zzg())) {
            return true;
        }
        return false;
    }
}
