package s;

import android.widget.CompoundButton;
import org.json.JSONObject;
import s.j;

public final /* synthetic */ class i implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f14369a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14370b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j.b f14371c;

    public /* synthetic */ i(j jVar, JSONObject jSONObject, j.b bVar) {
        this.f14369a = jVar;
        this.f14370b = jSONObject;
        this.f14371c = bVar;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f14369a.e0(this.f14370b, this.f14371c, compoundButton, z10);
    }
}
