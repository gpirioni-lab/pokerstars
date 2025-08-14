package com.google.android.gms.internal.gtm;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

final class zzgd implements zzgf {
    final /* synthetic */ zzgg zza;

    zzgd(zzgg zzgg) {
        this.zza = zzgg;
    }

    public final AdvertisingIdClient.Info zza() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(this.zza.zzj);
        } catch (IllegalStateException e10) {
            zzho.zzf("IllegalStateException getting Advertising Id Info", e10);
            return null;
        } catch (GooglePlayServicesRepairableException e11) {
            zzho.zzf("GooglePlayServicesRepairableException getting Advertising Id Info", e11);
            return null;
        } catch (IOException e12) {
            zzho.zzf("IOException getting Ad Id Info", e12);
            return null;
        } catch (GooglePlayServicesNotAvailableException e13) {
            this.zza.zze = false;
            zzho.zzf("GooglePlayServicesNotAvailableException getting Advertising Id Info", e13);
            return null;
        } catch (Exception e14) {
            zzho.zzf("Unknown exception. Could not get the Advertising Id Info.", e14);
            return null;
        }
    }
}
