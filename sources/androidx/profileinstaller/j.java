package androidx.profileinstaller;

import android.content.Context;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f6139a;

    public /* synthetic */ j(Context context) {
        this.f6139a = context;
    }

    public final void run() {
        ProfileInstallerInitializer.j(this.f6139a);
    }
}
