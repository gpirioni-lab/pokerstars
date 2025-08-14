package e;

import android.content.Context;
import org.json.JSONObject;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f11025a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f11026b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ JSONObject f11027c;

    public /* synthetic */ p(q qVar, Context context, JSONObject jSONObject) {
        this.f11025a = qVar;
        this.f11026b = context;
        this.f11027c = jSONObject;
    }

    public final void run() {
        this.f11025a.c(this.f11026b, this.f11027c);
    }
}
