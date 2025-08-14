package l4;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class l implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f12021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f12022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f12023c;

    public /* synthetic */ l(Context context, String str, String str2) {
        this.f12021a = context;
        this.f12022b = str;
        this.f12023c = str2;
    }

    public final Object call() {
        return t.L(this.f12021a, this.f12022b, this.f12023c);
    }
}
