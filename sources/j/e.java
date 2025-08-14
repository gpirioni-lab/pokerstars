package j;

import android.view.View;
import com.google.android.material.snackbar.Snackbar;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f11708a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Snackbar f11709b;

    public /* synthetic */ e(j jVar, Snackbar snackbar) {
        this.f11708a = jVar;
        this.f11709b = snackbar;
    }

    public final void onClick(View view) {
        this.f11708a.i(this.f11709b, view);
    }
}
