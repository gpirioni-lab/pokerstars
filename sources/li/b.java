package li;

import com.urbanairship.PrivacyManager;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PrivacyManager f39275a;

    public /* synthetic */ b(PrivacyManager privacyManager) {
        this.f39275a = privacyManager;
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f39275a.isEnabled(((Integer) obj).intValue()));
    }
}
