package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\b\u0018\u00002\u00020\tB#\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005H×\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0001X\u0007¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\u0005X\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0007¢\u0006\u0006\n\u0004\b\b\u0010\u0007"}, d2 = {"Lcom/appsflyer/internal/AFc1aSDK;", "Lcom/appsflyer/internal/AFd1zSDK;", "AFInAppEventType", "Lcom/appsflyer/internal/AFd1zSDK;", "AFKeystoreWrapper", "", "AFInAppEventParameterName", "Ljava/lang/String;", "valueOf", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/appsflyer/internal/AFd1zSDK;)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFc1aSDK {
    @NotNull
    public final String AFInAppEventParameterName;
    @NotNull
    public final AFd1zSDK AFInAppEventType;
    public final String valueOf;

    public AFc1aSDK(@NotNull String str, String str2, @NotNull AFd1zSDK aFd1zSDK) {
        this.AFInAppEventParameterName = str;
        this.valueOf = str2;
        this.AFInAppEventType = aFd1zSDK;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFc1aSDK)) {
            return false;
        }
        AFc1aSDK aFc1aSDK = (AFc1aSDK) obj;
        return Intrinsics.a(this.AFInAppEventParameterName, aFc1aSDK.AFInAppEventParameterName) && Intrinsics.a(this.valueOf, aFc1aSDK.valueOf) && this.AFInAppEventType == aFc1aSDK.AFInAppEventType;
    }

    public final int hashCode() {
        int hashCode = this.AFInAppEventParameterName.hashCode() * 31;
        String str = this.valueOf;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.AFInAppEventType.hashCode();
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AFc1aSDK(valueOf=");
        sb2.append(this.AFInAppEventParameterName);
        sb2.append(", AFInAppEventParameterName=");
        sb2.append(this.valueOf);
        sb2.append(", AFKeystoreWrapper=");
        sb2.append(this.AFInAppEventType);
        sb2.append(')');
        return sb2.toString();
    }
}
