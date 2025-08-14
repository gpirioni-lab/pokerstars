package o;

import android.view.View;
import o.q;
import org.json.JSONObject;

public final /* synthetic */ class o implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f13068a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f13069b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q.c f13070c;

    public /* synthetic */ o(q qVar, JSONObject jSONObject, q.c cVar) {
        this.f13068a = qVar;
        this.f13069b = jSONObject;
        this.f13070c = cVar;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f13068a.J(this.f13069b, this.f13070c, view, z10);
    }
}
