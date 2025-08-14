package l9;

import android.view.View;
import android.widget.TextView;

public abstract class a extends b {

    /* renamed from: n  reason: collision with root package name */
    protected String f26477n;

    a(View view) {
        super(view);
    }

    /* access modifiers changed from: protected */
    public String S() {
        String r10 = r(this.f26485f);
        if (v()) {
            return r10;
        }
        return "";
    }

    public void z() {
        String r10 = r(this.f26485f);
        TextView textView = this.f26484e;
        if (textView != null) {
            textView.setText(r10);
        }
        this.f26477n = S();
    }
}
