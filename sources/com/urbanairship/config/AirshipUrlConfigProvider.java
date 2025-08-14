package com.urbanairship.config;

import androidx.annotation.NonNull;

public interface AirshipUrlConfigProvider {
    @NonNull
    AirshipUrlConfig getConfig();
}
