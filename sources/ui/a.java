package ui;

import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.push.PushManager;

public final /* synthetic */ class a implements androidx.core.util.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f40068a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f40069b;

    public /* synthetic */ a(PushManager pushManager, Runnable runnable) {
        this.f40068a = pushManager;
        this.f40069b = runnable;
    }

    public final void accept(Object obj) {
        this.f40068a.x(this.f40069b, (PermissionStatus) obj);
    }
}
