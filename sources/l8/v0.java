package l8;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import l9.d;
import m9.a;
import y7.q;

public class v0 extends d {
    public v0(View view) {
        super(view);
        T();
    }

    public void Q() {
        C(this.f26483d.getText().toString());
    }

    public void T() {
        a.d(this.f26483d, q.unread_indicator_bubble_text_color);
        a.b(this.f26483d, q.unread_indicator_bubble_background_color);
    }

    public void m(Bundle bundle, n8.d dVar) {
        super.m(bundle, dVar);
        String string = bundle.getString("EXTRA_MESSAGE_TEXT", (String) null);
        if (!TextUtils.isEmpty(string)) {
            I(string);
        }
        Q();
    }
}
