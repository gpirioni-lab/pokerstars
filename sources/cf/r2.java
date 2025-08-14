package cf;

import android.view.View;
import com.google.gson.JsonObject;

public final /* synthetic */ class r2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s2 f30005a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JsonObject f30006b;

    public /* synthetic */ r2(s2 s2Var, JsonObject jsonObject) {
        this.f30005a = s2Var;
        this.f30006b = jsonObject;
    }

    public final void onClick(View view) {
        s2.x(this.f30005a, this.f30006b, view);
    }
}
