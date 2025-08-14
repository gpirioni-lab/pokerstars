package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;

public final /* synthetic */ class o1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Fragment f29930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JsonObject f29931b;

    public /* synthetic */ o1(Fragment fragment, JsonObject jsonObject) {
        this.f29930a = fragment;
        this.f29931b = jsonObject;
    }

    public final void onClick(View view) {
        q1.E(this.f29930a, this.f29931b, view);
    }
}
