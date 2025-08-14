package cf;

import android.widget.CompoundButton;

public final /* synthetic */ class u2 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v2 f30084a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f30085b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f30086c;

    public /* synthetic */ u2(v2 v2Var, String str, String str2) {
        this.f30084a = v2Var;
        this.f30085b = str;
        this.f30086c = str2;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        v2.y(this.f30084a, this.f30085b, this.f30086c, compoundButton, z10);
    }
}
