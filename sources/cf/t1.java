package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;

public final /* synthetic */ class t1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JsonObject f30056a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f30057b;

    public /* synthetic */ t1(JsonObject jsonObject, Fragment fragment) {
        this.f30056a = jsonObject;
        this.f30057b = fragment;
    }

    public final void onClick(View view) {
        u1.x(this.f30056a, this.f30057b, view);
    }
}
