package cf;

import ae.h4;
import android.widget.CompoundButton;

public final /* synthetic */ class b2 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c2 f29411a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f29412b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f29413c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ h4 f29414d;

    public /* synthetic */ b2(c2 c2Var, String str, String str2, h4 h4Var) {
        this.f29411a = c2Var;
        this.f29412b = str;
        this.f29413c = str2;
        this.f29414d = h4Var;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        c2.B(this.f29411a, this.f29412b, this.f29413c, this.f29414d, compoundButton, z10);
    }
}
