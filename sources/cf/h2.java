package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import cf.j2;
import com.google.gson.JsonObject;

public final /* synthetic */ class h2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JsonObject f29694a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f29695b;

    public /* synthetic */ h2(JsonObject jsonObject, Fragment fragment) {
        this.f29694a = jsonObject;
        this.f29695b = fragment;
    }

    public final void onClick(View view) {
        j2.a.e(this.f29694a, this.f29695b, view);
    }
}
