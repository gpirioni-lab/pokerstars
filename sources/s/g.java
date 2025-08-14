package s;

import android.view.View;
import org.json.JSONObject;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f14360a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14361b;

    public /* synthetic */ g(j jVar, JSONObject jSONObject) {
        this.f14360a = jVar;
        this.f14361b = jSONObject;
    }

    public final void onClick(View view) {
        this.f14360a.R(this.f14361b, view);
    }
}
