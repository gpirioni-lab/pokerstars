package ui;

import com.urbanairship.analytics.Analytics;
import com.urbanairship.push.PushManager;
import java.util.Map;

public final /* synthetic */ class f implements Analytics.AnalyticsHeaderDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f40074a;

    public /* synthetic */ f(PushManager pushManager) {
        this.f40074a = pushManager;
    }

    public final Map onCreateAnalyticsHeaders() {
        return this.f40074a.r();
    }
}
