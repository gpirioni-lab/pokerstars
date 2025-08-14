package cf;

import android.widget.CompoundButton;
import android.widget.ToggleButton;

public final /* synthetic */ class c8 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d8 f29522a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ToggleButton f29523b;

    public /* synthetic */ c8(d8 d8Var, ToggleButton toggleButton) {
        this.f29522a = d8Var;
        this.f29523b = toggleButton;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        d8.x(this.f29522a, this.f29523b, compoundButton, z10);
    }
}
