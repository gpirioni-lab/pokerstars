package androidx.profileinstaller;

import android.content.Context;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileInstallerInitializer f6137a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f6138b;

    public /* synthetic */ i(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f6137a = profileInstallerInitializer;
        this.f6138b = context;
    }

    public final void run() {
        this.f6137a.g(this.f6138b);
    }
}
