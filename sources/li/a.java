package li;

import com.urbanairship.push.PushManager;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class a implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f39274a;

    public /* synthetic */ a(PushManager pushManager) {
        this.f39274a = pushManager;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.f39274a.areNotificationsOptedIn());
    }
}
