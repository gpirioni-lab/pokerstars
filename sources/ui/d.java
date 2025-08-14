package ui;

import androidx.core.util.a;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.push.PushManager;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f40072a;

    public /* synthetic */ d(Runnable runnable) {
        this.f40072a = runnable;
    }

    public final void accept(Object obj) {
        PushManager.w(this.f40072a, (PermissionRequestResult) obj);
    }
}
