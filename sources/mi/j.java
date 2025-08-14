package mi;

import android.net.Uri;
import com.urbanairship.actions.WalletLoadingActivity;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WalletLoadingActivity f39359a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f39360b;

    public /* synthetic */ j(WalletLoadingActivity walletLoadingActivity, Uri uri) {
        this.f39359a = walletLoadingActivity;
        this.f39360b = uri;
    }

    public final void run() {
        this.f39359a.y(this.f39360b);
    }
}
