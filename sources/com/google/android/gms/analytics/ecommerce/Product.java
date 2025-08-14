package com.google.android.gms.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.zzd;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.Preconditions;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.util.HashMap;
import java.util.Map;

@VisibleForTesting
public class Product {
    final Map zza = new HashMap();

    @NonNull
    public Product setBrand(@NonNull String str) {
        zzb("br", str);
        return this;
    }

    @NonNull
    public Product setCategory(@NonNull String str) {
        zzb(OTCCPAGeolocationConstants.CA, str);
        return this;
    }

    @NonNull
    public Product setCouponCode(@NonNull String str) {
        zzb("cc", str);
        return this;
    }

    @NonNull
    public Product setCustomDimension(int i10, @NonNull String str) {
        zzb(zzd.zzc(i10), str);
        return this;
    }

    @NonNull
    public Product setCustomMetric(int i10, int i11) {
        zzb(zzd.zzf(i10), Integer.toString(i11));
        return this;
    }

    @NonNull
    public Product setId(@NonNull String str) {
        zzb(TtmlNode.ATTR_ID, str);
        return this;
    }

    @NonNull
    public Product setName(@NonNull String str) {
        zzb("nm", str);
        return this;
    }

    @NonNull
    public Product setPosition(int i10) {
        zzb("ps", Integer.toString(i10));
        return this;
    }

    @NonNull
    public Product setPrice(double d10) {
        zzb("pr", Double.toString(d10));
        return this;
    }

    @NonNull
    public Product setQuantity(int i10) {
        zzb("qt", Integer.toString(i10));
        return this;
    }

    @NonNull
    public Product setVariant(@NonNull String str) {
        zzb("va", str);
        return this;
    }

    @NonNull
    public String toString() {
        return zzj.zzb(this.zza);
    }

    @NonNull
    public final Map zza(@NonNull String str) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.zza.entrySet()) {
            hashMap.put(str.concat(String.valueOf((String) entry.getKey())), (String) entry.getValue());
        }
        return hashMap;
    }

    /* access modifiers changed from: package-private */
    public final void zzb(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.zza.put(str, str2);
    }
}
