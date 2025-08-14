package cf;

import android.widget.CompoundButton;

public final /* synthetic */ class e2 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f2 f29553a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f29554b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f29555c;

    public /* synthetic */ e2(f2 f2Var, String str, String str2) {
        this.f29553a = f2Var;
        this.f29554b = str;
        this.f29555c = str2;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        f2.y(this.f29553a, this.f29554b, this.f29555c, compoundButton, z10);
    }
}
