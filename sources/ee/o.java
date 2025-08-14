package ee;

import ae.g1;
import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class o implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g1 f25271a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f25272b;

    public /* synthetic */ o(g1 g1Var, u uVar) {
        this.f25271a = g1Var;
        this.f25272b = uVar;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return u.Z0(this.f25271a, this.f25272b, textView, i10, keyEvent);
    }
}
