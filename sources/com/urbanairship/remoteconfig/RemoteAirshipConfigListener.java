package com.urbanairship.remoteconfig;

import androidx.annotation.NonNull;

public interface RemoteAirshipConfigListener {
    void onRemoteConfigUpdated(@NonNull RemoteAirshipConfig remoteAirshipConfig);
}
