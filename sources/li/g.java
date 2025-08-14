package li;

import com.urbanairship.UAirship;
import com.urbanairship.config.AirshipUrlConfig;

public final /* synthetic */ class g implements AirshipUrlConfig.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UAirship f39280a;

    public /* synthetic */ g(UAirship uAirship) {
        this.f39280a = uAirship;
    }

    public final void onUrlConfigUpdated() {
        this.f39280a.h();
    }
}
