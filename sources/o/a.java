package o;

import android.view.View;
import o.c;

public final /* synthetic */ class a implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f12955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f12956b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c.C0183c f12957c;

    public /* synthetic */ a(c cVar, String str, c.C0183c cVar2) {
        this.f12955a = cVar;
        this.f12956b = str;
        this.f12957c = cVar2;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f12955a.H(this.f12956b, this.f12957c, view, z10);
    }
}
