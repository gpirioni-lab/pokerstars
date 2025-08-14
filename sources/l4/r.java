package l4;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class r implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f12061a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f12062b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f12063c;

    public /* synthetic */ r(Context context, String str, String str2) {
        this.f12061a = context;
        this.f12062b = str;
        this.f12063c = str2;
    }

    public final Object call() {
        return t.n(this.f12061a, this.f12062b, this.f12063c);
    }
}
