package j;

import android.view.View;
import com.google.android.material.snackbar.Snackbar;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f11690a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Snackbar f11691b;

    public /* synthetic */ a(d dVar, Snackbar snackbar) {
        this.f11690a = dVar;
        this.f11691b = snackbar;
    }

    public final void onClick(View view) {
        this.f11690a.f(this.f11691b, view);
    }
}
