package nd;

import com.pokerstars.mpbba.impl.utils.PermissionHelper;
import nd.h0;

public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f27328a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f27329b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PermissionHelper.PermissionResult f27330c;

    public /* synthetic */ i0(String str, int i10, PermissionHelper.PermissionResult permissionResult) {
        this.f27328a = str;
        this.f27329b = i10;
        this.f27330c = permissionResult;
    }

    public final void run() {
        h0.b.C0399b.b(this.f27328a, this.f27329b, this.f27330c);
    }
}
