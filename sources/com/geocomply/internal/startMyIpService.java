package com.geocomply.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.UUID;

public interface startMyIpService {

    public interface BuildConfig {
        void values(HashMap<String, Object> hashMap, int i10, int i11);
    }

    boolean CancelReason();

    boolean CancelReason(@NonNull UUID uuid, @NonNull BuildConfig buildConfig);

    @Nullable
    UUID getCode(@NonNull isGeolocationInProgress isgeolocationinprogress, long j10);
}
