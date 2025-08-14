package xc;

import android.content.Intent;
import com.ngapp.dependencies.urbanairship.DelayedExternalUrlAction;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Intent f28851a;

    public /* synthetic */ a(Intent intent) {
        this.f28851a = intent;
    }

    public final void run() {
        DelayedExternalUrlAction.e(this.f28851a);
    }
}
