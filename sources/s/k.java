package s;

import android.view.View;
import org.json.JSONObject;
import s.n;

public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f14424a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14425b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n.a f14426c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f14427d;

    public /* synthetic */ k(n nVar, JSONObject jSONObject, n.a aVar, String str) {
        this.f14424a = nVar;
        this.f14425b = jSONObject;
        this.f14426c = aVar;
        this.f14427d = str;
    }

    public final void onClick(View view) {
        this.f14424a.L(this.f14425b, this.f14426c, this.f14427d, view);
    }
}
