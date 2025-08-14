package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzih;
import java.util.EnumMap;
import java.util.Map;

public final class zzay {
    public static final zzay zza = new zzay((Boolean) null, 100);
    private final int zzb;
    private final String zzc;
    private final Boolean zzd;
    private final String zze;
    private final EnumMap<zzih.zza, Boolean> zzf;

    zzay(Boolean bool, int i10) {
        this(bool, i10, (Boolean) null, (String) null);
    }

    private final String zzh() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.zzb);
        for (zzih.zza zza2 : zzig.DMA.zza()) {
            sb2.append(":");
            sb2.append(zzih.zza(this.zzf.get(zza2)));
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzay)) {
            return false;
        }
        zzay zzay = (zzay) obj;
        if (this.zzc.equalsIgnoreCase(zzay.zzc) && zzax.zza(this.zzd, zzay.zzd)) {
            return zzax.zza(this.zze, zzay.zze);
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        Boolean bool = this.zzd;
        if (bool == null) {
            i10 = 3;
        } else if (bool == Boolean.TRUE) {
            i10 = 7;
        } else {
            i10 = 13;
        }
        String str = this.zze;
        if (str == null) {
            i11 = 17;
        } else {
            i11 = str.hashCode();
        }
        return this.zzc.hashCode() + (i10 * 29) + (i11 * 137);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(zzih.zza(this.zzb));
        for (zzih.zza zza2 : zzig.DMA.zza()) {
            sb2.append(",");
            sb2.append(zza2.zze);
            sb2.append("=");
            Boolean bool = this.zzf.get(zza2);
            if (bool == null) {
                sb2.append("uninitialized");
            } else {
                if (bool.booleanValue()) {
                    str = "granted";
                } else {
                    str = "denied";
                }
                sb2.append(str);
            }
        }
        if (this.zzd != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(this.zzd);
        }
        if (this.zze != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(this.zze);
        }
        return sb2.toString();
    }

    public final int zza() {
        return this.zzb;
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        for (Map.Entry next : this.zzf.entrySet()) {
            Boolean bool = (Boolean) next.getValue();
            if (bool != null) {
                bundle.putString(((zzih.zza) next.getKey()).zze, zzih.zza(bool.booleanValue()));
            }
        }
        Boolean bool2 = this.zzd;
        if (bool2 != null) {
            bundle.putString("is_dma_region", bool2.toString());
        }
        String str = this.zze;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final Boolean zzc() {
        return this.zzf.get(zzih.zza.AD_USER_DATA);
    }

    public final Boolean zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        for (Boolean bool : this.zzf.values()) {
            if (bool != null) {
                return true;
            }
        }
        return false;
    }

    private zzay(EnumMap<zzih.zza, Boolean> enumMap, int i10) {
        this(enumMap, i10, (Boolean) null, (String) null);
    }

    public static zzay zza(Bundle bundle, int i10) {
        Boolean bool = null;
        if (bundle == null) {
            return new zzay((Boolean) null, i10);
        }
        EnumMap enumMap = new EnumMap(zzih.zza.class);
        for (zzih.zza zza2 : zzig.DMA.zza()) {
            enumMap.put(zza2, zzih.zzb(bundle.getString(zza2.zze)));
        }
        if (bundle.containsKey("is_dma_region")) {
            bool = Boolean.valueOf(bundle.getString("is_dma_region"));
        }
        return new zzay((EnumMap<zzih.zza, Boolean>) enumMap, i10, bool, bundle.getString("cps_display_str"));
    }

    zzay(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap<zzih.zza, Boolean> enumMap = new EnumMap<>(zzih.zza.class);
        this.zzf = enumMap;
        enumMap.put(zzih.zza.AD_USER_DATA, bool);
        this.zzb = i10;
        this.zzc = zzh();
        this.zzd = bool2;
        this.zze = str;
    }

    private zzay(EnumMap<zzih.zza, Boolean> enumMap, int i10, Boolean bool, String str) {
        EnumMap<zzih.zza, Boolean> enumMap2 = new EnumMap<>(zzih.zza.class);
        this.zzf = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzb = i10;
        this.zzc = zzh();
        this.zzd = bool;
        this.zze = str;
    }

    public static zzay zza(String str) {
        if (str == null || str.length() <= 0) {
            return zza;
        }
        String[] split = str.split(":");
        int parseInt = Integer.parseInt(split[0]);
        EnumMap enumMap = new EnumMap(zzih.zza.class);
        zzih.zza[] zza2 = zzig.DMA.zza();
        int length = zza2.length;
        int i10 = 1;
        int i11 = 0;
        while (i11 < length) {
            enumMap.put(zza2[i11], zzih.zza(split[i10].charAt(0)));
            i11++;
            i10++;
        }
        return new zzay((EnumMap<zzih.zza, Boolean>) enumMap, parseInt);
    }

    public static Boolean zza(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return zzih.zzb(bundle.getString("ad_personalization"));
    }
}
