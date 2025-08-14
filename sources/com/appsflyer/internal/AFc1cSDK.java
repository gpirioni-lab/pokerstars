package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class AFc1cSDK {
    @NotNull
    final String AFInAppEventParameterName;
    @NotNull
    final String valueOf;

    public AFc1cSDK(@NotNull String str, @NotNull String str2) {
        this.AFInAppEventParameterName = str;
        this.valueOf = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFc1cSDK)) {
            return false;
        }
        AFc1cSDK aFc1cSDK = (AFc1cSDK) obj;
        return Intrinsics.a(this.AFInAppEventParameterName, aFc1cSDK.AFInAppEventParameterName) && Intrinsics.a(this.valueOf, aFc1cSDK.valueOf);
    }

    public final int hashCode() {
        return (this.AFInAppEventParameterName.hashCode() * 31) + this.valueOf.hashCode();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HostConfig(prefix=");
        sb2.append(this.AFInAppEventParameterName);
        sb2.append(", host=");
        sb2.append(this.valueOf);
        sb2.append(')');
        return sb2.toString();
    }
}
