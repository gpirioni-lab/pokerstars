package com.urbanairship.modules.accengage;

import androidx.annotation.NonNull;
import com.urbanairship.AirshipComponent;
import com.urbanairship.modules.Module;
import java.util.Collections;

public class AccengageModule extends Module {

    /* renamed from: c  reason: collision with root package name */
    private final AccengageNotificationHandler f37475c;

    public AccengageModule(@NonNull AirshipComponent airshipComponent, @NonNull AccengageNotificationHandler accengageNotificationHandler) {
        super(Collections.singleton(airshipComponent));
        this.f37475c = accengageNotificationHandler;
    }

    @NonNull
    public AccengageNotificationHandler getAccengageNotificationHandler() {
        return this.f37475c;
    }
}
