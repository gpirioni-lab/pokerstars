package com.appsflyer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public interface AFb1cSDK {

    public static final class AFa1ySDK {
        public final float AFInAppEventType;
        public final String valueOf;

        public AFa1ySDK(float f10, String str) {
            this.AFInAppEventType = f10;
            this.valueOf = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AFa1ySDK)) {
                return false;
            }
            AFa1ySDK aFa1ySDK = (AFa1ySDK) obj;
            return Intrinsics.a(Float.valueOf(this.AFInAppEventType), Float.valueOf(aFa1ySDK.AFInAppEventType)) && Intrinsics.a(this.valueOf, aFa1ySDK.valueOf);
        }

        public final int hashCode() {
            int floatToIntBits = Float.floatToIntBits(this.AFInAppEventType) * 31;
            String str = this.valueOf;
            return floatToIntBits + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BatteryData(level=");
            sb2.append(this.AFInAppEventType);
            sb2.append(", charging=");
            sb2.append(this.valueOf);
            sb2.append(')');
            return sb2.toString();
        }
    }

    @NotNull
    AFa1ySDK valueOf(@NotNull Context context);
}
