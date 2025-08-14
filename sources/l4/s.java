package l4;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f12070a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f12071b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f12072c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f12073d;

    public /* synthetic */ s(WeakReference weakReference, Context context, int i10, String str) {
        this.f12070a = weakReference;
        this.f12071b = context;
        this.f12072c = i10;
        this.f12073d = str;
    }

    public final Object call() {
        return t.K(this.f12070a, this.f12071b, this.f12072c, this.f12073d);
    }
}
