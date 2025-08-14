package o;

import android.view.View;
import o.g;
import org.json.JSONObject;
import r.q;

public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f13017a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f13018b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g.b f13019c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q f13020d;

    public /* synthetic */ e(g gVar, JSONObject jSONObject, g.b bVar, q qVar) {
        this.f13017a = gVar;
        this.f13018b = jSONObject;
        this.f13019c = bVar;
        this.f13020d = qVar;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f13017a.H(this.f13018b, this.f13019c, this.f13020d, view, z10);
    }
}
