package com.urbanairship.modules.location;

public interface AirshipLocationClient {
    boolean isBackgroundLocationAllowed();

    boolean isLocationUpdatesEnabled();

    boolean isOptIn();

    void setBackgroundLocationAllowed(boolean z10);

    void setLocationUpdatesEnabled(boolean z10);
}
