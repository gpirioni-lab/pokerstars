package mg;

import android.content.Context;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f39338a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f39339b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f39340c;

    public /* synthetic */ b(c cVar, Context context, String str) {
        this.f39338a = cVar;
        this.f39339b = context;
        this.f39340c = str;
    }

    public final Object call() {
        return this.f39338a.i(this.f39339b, this.f39340c);
    }
}
