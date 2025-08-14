package we;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.snackbar.Snackbar;
import we.i2;

public final /* synthetic */ class j2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f28697a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f28698b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Snackbar f28699c;

    public /* synthetic */ j2(View.OnClickListener onClickListener, ViewGroup viewGroup, Snackbar snackbar) {
        this.f28697a = onClickListener;
        this.f28698b = viewGroup;
        this.f28699c = snackbar;
    }

    public final void onClick(View view) {
        i2.c.b(this.f28697a, this.f28698b, this.f28699c, view);
    }
}
