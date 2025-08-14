package com.urbanairship.modules.location;

import androidx.annotation.NonNull;
import com.urbanairship.AirshipComponent;
import com.urbanairship.modules.Module;
import java.util.Collections;

public class LocationModule extends Module {

    /* renamed from: c  reason: collision with root package name */
    private final AirshipLocationClient f37476c;

    public LocationModule(@NonNull AirshipComponent airshipComponent, @NonNull AirshipLocationClient airshipLocationClient) {
        super(Collections.singleton(airshipComponent));
        this.f37476c = airshipLocationClient;
    }

    @NonNull
    public AirshipLocationClient getLocationClient() {
        return this.f37476c;
    }
}
