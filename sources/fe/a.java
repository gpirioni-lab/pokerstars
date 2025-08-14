package fe;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class a implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f25325a;

    public /* synthetic */ a(b bVar) {
        this.f25325a = bVar;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return b.s(this.f25325a, textView, i10, keyEvent);
    }
}
