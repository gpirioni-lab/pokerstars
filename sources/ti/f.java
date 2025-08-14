package ti;

import androidx.core.util.a;
import com.urbanairship.ResultCallback;
import com.urbanairship.permission.PermissionRequestResult;

public final /* synthetic */ class f implements ResultCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f39983a;

    public /* synthetic */ f(a aVar) {
        this.f39983a = aVar;
    }

    public final void onResult(Object obj) {
        this.f39983a.accept((PermissionRequestResult) obj);
    }
}
