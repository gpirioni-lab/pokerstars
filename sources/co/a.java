package co;

import java.util.concurrent.ThreadFactory;
import okhttp3.internal.Util;

public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f41496a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f41497b;

    public /* synthetic */ a(String str, boolean z10) {
        this.f41496a = str;
        this.f41497b = z10;
    }

    public final Thread newThread(Runnable runnable) {
        return Util.threadFactory$lambda$1(this.f41496a, this.f41497b, runnable);
    }
}
