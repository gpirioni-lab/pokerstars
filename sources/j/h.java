package j;

import android.view.View;
import android.widget.ImageView;
import r.f;

public final /* synthetic */ class h implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f11717a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f11718b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f11719c;

    public /* synthetic */ h(ImageView imageView, f fVar, k kVar) {
        this.f11717a = imageView;
        this.f11718b = fVar;
        this.f11719c = kVar;
    }

    public final void onFocusChange(View view, boolean z10) {
        j.g(this.f11717a, this.f11718b, this.f11719c, view, z10);
    }
}
