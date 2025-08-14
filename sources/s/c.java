package s;

import android.view.View;
import org.json.JSONObject;
import s.j;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f14315a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14316b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f14317c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j.b f14318d;

    public /* synthetic */ c(j jVar, JSONObject jSONObject, int i10, j.b bVar) {
        this.f14315a = jVar;
        this.f14316b = jSONObject;
        this.f14317c = i10;
        this.f14318d = bVar;
    }

    public final void onClick(View view) {
        this.f14315a.Q(this.f14316b, this.f14317c, this.f14318d, view);
    }
}
