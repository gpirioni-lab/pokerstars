package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;

public final /* synthetic */ class p1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Fragment f29944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JsonObject f29945b;

    public /* synthetic */ p1(Fragment fragment, JsonObject jsonObject) {
        this.f29944a = fragment;
        this.f29945b = jsonObject;
    }

    public final void onClick(View view) {
        q1.C(this.f29944a, this.f29945b, view);
    }
}
