package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class AFc1dSDK<Body> implements ResponseNetwork<Body> {
    @NonNull
    private final Body AFInAppEventParameterName;
    @NonNull
    public final AFc1kSDK AFInAppEventType;
    @NonNull
    final Map<String, List<String>> AFKeystoreWrapper;
    final int valueOf;
    final boolean values;

    public AFc1dSDK(@NonNull Body body, int i10, boolean z10, Map<String, List<String>> map, @NonNull AFc1kSDK aFc1kSDK) {
        this.AFInAppEventParameterName = body;
        this.valueOf = i10;
        this.values = z10;
        this.AFKeystoreWrapper = new HashMap(map);
        this.AFInAppEventType = aFc1kSDK;
    }

    @Nullable
    public final String AFKeystoreWrapper(@NonNull String str) {
        List<String> headerField = getHeaderField(str);
        if (headerField == null || headerField.isEmpty()) {
            return null;
        }
        Iterator<String> it = headerField.iterator();
        StringBuilder sb2 = new StringBuilder(it.next());
        while (it.hasNext()) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        return sb2.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFc1dSDK aFc1dSDK = (AFc1dSDK) obj;
        if (this.valueOf == aFc1dSDK.valueOf && this.values == aFc1dSDK.values && this.AFInAppEventParameterName.equals(aFc1dSDK.AFInAppEventParameterName) && this.AFKeystoreWrapper.equals(aFc1dSDK.AFKeystoreWrapper)) {
            return this.AFInAppEventType.equals(aFc1dSDK.AFInAppEventType);
        }
        return false;
    }

    @NonNull
    public Body getBody() {
        return this.AFInAppEventParameterName;
    }

    @Nullable
    public List<String> getHeaderField(@NonNull String str) {
        for (String next : this.AFKeystoreWrapper.keySet()) {
            if (next != null && next.equalsIgnoreCase(str)) {
                return this.AFKeystoreWrapper.get(next);
            }
        }
        return null;
    }

    public int getStatusCode() {
        return this.valueOf;
    }

    public int hashCode() {
        return (((((((this.AFInAppEventParameterName.hashCode() * 31) + this.valueOf) * 31) + (this.values ? 1 : 0)) * 31) + this.AFKeystoreWrapper.hashCode()) * 31) + this.AFInAppEventType.hashCode();
    }

    public boolean isSuccessful() {
        return this.values;
    }
}
