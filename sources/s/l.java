package s;

import android.widget.CompoundButton;
import org.json.JSONObject;
import s.n;

public final /* synthetic */ class l implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f14428a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14429b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n.a f14430c;

    public /* synthetic */ l(n nVar, JSONObject jSONObject, n.a aVar) {
        this.f14428a = nVar;
        this.f14429b = jSONObject;
        this.f14430c = aVar;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f14428a.K(this.f14429b, this.f14430c, compoundButton, z10);
    }
}
