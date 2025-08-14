package com.geocomply.internal;

import androidx.annotation.Nullable;
import com.geocomply.workmanager.datatypes.Data;
import java.util.UUID;

public interface stopMyIpService {

    public enum BuildConfig {
        RESTART_JOB,
        PAUSE_JOB,
        DESTROY_JOB
    }

    @Nullable
    UUID BuildConfig(Data data);

    @Nullable
    UUID CancelReason(Data data);

    @Nullable
    UUID valueOf(Data data);
}
