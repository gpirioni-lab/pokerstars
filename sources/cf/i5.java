package cf;

import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

public final /* synthetic */ class i5 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m5 f29720a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SwitchCompat f29721b;

    public /* synthetic */ i5(m5 m5Var, SwitchCompat switchCompat) {
        this.f29720a = m5Var;
        this.f29721b = switchCompat;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        m5.j0(this.f29720a, this.f29721b, compoundButton, z10);
    }
}
