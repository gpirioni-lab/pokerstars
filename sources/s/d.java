package s;

import android.widget.CompoundButton;
import org.json.JSONObject;
import s.j;

public final /* synthetic */ class d implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f14322a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14323b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j.b f14324c;

    public /* synthetic */ d(j jVar, JSONObject jSONObject, j.b bVar) {
        this.f14322a = jVar;
        this.f14323b = jSONObject;
        this.f14324c = bVar;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f14322a.S(this.f14323b, this.f14324c, compoundButton, z10);
    }
}
