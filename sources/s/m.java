package s;

import android.view.View;
import org.json.JSONObject;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f14445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f14446b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ JSONObject f14447c;

    public /* synthetic */ m(n nVar, int i10, JSONObject jSONObject) {
        this.f14445a = nVar;
        this.f14446b = i10;
        this.f14447c = jSONObject;
    }

    public final void onClick(View view) {
        this.f14445a.H(this.f14446b, this.f14447c, view);
    }
}
