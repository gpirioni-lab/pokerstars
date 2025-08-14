package com.urbanairship.push;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public interface PushProvider {
    @NonNull
    public static final String ADM_DELIVERY_TYPE = "adm";
    @NonNull
    public static final String FCM_DELIVERY_TYPE = "fcm";
    @NonNull
    public static final String HMS_DELIVERY_TYPE = "hms";

    @Retention(RetentionPolicy.SOURCE)
    public @interface DeliveryType {
    }

    @NonNull
    String getDeliveryType();

    int getPlatform();

    @Nullable
    String getRegistrationToken(@NonNull Context context) throws RegistrationException;

    boolean isAvailable(@NonNull Context context);

    boolean isSupported(@NonNull Context context);

    public static class RegistrationException extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f37550a;

        public RegistrationException(@NonNull String str, boolean z10, @Nullable Throwable th2) {
            super(str, th2);
            this.f37550a = z10;
        }

        public boolean isRecoverable() {
            return this.f37550a;
        }

        public RegistrationException(@NonNull String str, boolean z10) {
            super(str);
            this.f37550a = z10;
        }
    }
}
