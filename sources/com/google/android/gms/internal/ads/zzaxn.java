package com.google.android.gms.internal.ads;

final class zzaxn implements zzgru {
    static final zzgru zza = new zzaxn();

    private zzaxn() {
    }

    public final boolean zza(int i10) {
        zzaxo zzaxo;
        zzaxo zzaxo2 = zzaxo.AD_INITIATER_UNSPECIFIED;
        switch (i10) {
            case 0:
                zzaxo = zzaxo.AD_INITIATER_UNSPECIFIED;
                break;
            case 1:
                zzaxo = zzaxo.BANNER;
                break;
            case 2:
                zzaxo = zzaxo.DFP_BANNER;
                break;
            case 3:
                zzaxo = zzaxo.INTERSTITIAL;
                break;
            case 4:
                zzaxo = zzaxo.DFP_INTERSTITIAL;
                break;
            case 5:
                zzaxo = zzaxo.NATIVE_EXPRESS;
                break;
            case 6:
                zzaxo = zzaxo.AD_LOADER;
                break;
            case 7:
                zzaxo = zzaxo.REWARD_BASED_VIDEO_AD;
                break;
            case 8:
                zzaxo = zzaxo.BANNER_SEARCH_ADS;
                break;
            case 9:
                zzaxo = zzaxo.GOOGLE_MOBILE_ADS_SDK_ADAPTER;
                break;
            case 10:
                zzaxo = zzaxo.APP_OPEN;
                break;
            case 11:
                zzaxo = zzaxo.REWARDED_INTERSTITIAL;
                break;
            default:
                zzaxo = null;
                break;
        }
        return zzaxo != null;
    }
}
