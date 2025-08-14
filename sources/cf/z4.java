package cf;

import android.widget.CompoundButton;

public final /* synthetic */ class z4 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b5 f30357a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CompoundButton.OnCheckedChangeListener f30358b;

    public /* synthetic */ z4(b5 b5Var, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f30357a = b5Var;
        this.f30358b = onCheckedChangeListener;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        b5.d0(this.f30357a, this.f30358b, compoundButton, z10);
    }
}
