package ze;

import android.view.View;
import androidx.fragment.app.Fragment;
import le.a0;

public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f40867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f40868b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Fragment f40869c;

    public /* synthetic */ j(a0 a0Var, String str, Fragment fragment) {
        this.f40867a = a0Var;
        this.f40868b = str;
        this.f40869c = fragment;
    }

    public final void onClick(View view) {
        m.e(this.f40867a, this.f40868b, this.f40869c, view);
    }
}
