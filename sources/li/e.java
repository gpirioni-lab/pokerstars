package li;

import com.urbanairship.ApplicationMetrics;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class e implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ApplicationMetrics f39278a;

    public /* synthetic */ e(ApplicationMetrics applicationMetrics) {
        this.f39278a = applicationMetrics;
    }

    public final Object invoke() {
        return Long.valueOf(this.f39278a.getCurrentAppVersion());
    }
}
