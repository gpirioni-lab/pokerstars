package s;

import android.widget.CompoundButton;
import org.json.JSONObject;
import s.j;

public final /* synthetic */ class h implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f14364a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14365b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j.b f14366c;

    public /* synthetic */ h(j jVar, JSONObject jSONObject, j.b bVar) {
        this.f14364a = jVar;
        this.f14365b = jSONObject;
        this.f14366c = bVar;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f14364a.b0(this.f14365b, this.f14366c, compoundButton, z10);
    }
}
