package ti;

import androidx.core.util.a;
import com.urbanairship.ResultCallback;
import com.urbanairship.permission.PermissionStatus;

public final /* synthetic */ class g implements ResultCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f39984a;

    public /* synthetic */ g(a aVar) {
        this.f39984a = aVar;
    }

    public final void onResult(Object obj) {
        this.f39984a.accept((PermissionStatus) obj);
    }
}
