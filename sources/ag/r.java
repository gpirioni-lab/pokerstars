package ag;

import ag.q;
import android.app.Activity;
import android.location.Location;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f29208a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Location f29209b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v f29210c;

    public /* synthetic */ r(Activity activity, Location location, v vVar) {
        this.f29208a = activity;
        this.f29209b = location;
        this.f29210c = vVar;
    }

    public final void run() {
        q.c.c(this.f29208a, this.f29209b, this.f29210c);
    }
}
