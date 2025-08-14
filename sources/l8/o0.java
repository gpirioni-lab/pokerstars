package l8;

import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.core.view.n0;
import i8.a;
import l9.d;
import p9.c;
import s9.z;
import y7.q;

public class o0 extends d {
    public o0(View view) {
        super(view);
        T();
    }

    public void I(String str) {
        if (z.a(str)) {
            a aVar = a.f18524a;
            this.f26483d.setText(aVar.a(str, aVar.b(str), androidx.core.content.a.getColor(getContext(), q.controller_message_markdown_hyperlink_text_color)));
            this.f26483d.setMovementMethod(LinkMovementMethod.getInstance());
            n0.l(this.f26483d);
            return;
        }
        super.I(str);
        if (c.b(str)) {
            this.f26483d.setMovementMethod(new j8.a((k8.a) null));
        }
    }

    public void Q() {
        C(this.f26483d.getText().toString());
    }

    public void T() {
        m9.a.d(this.f26483d, q.conversation_controller_message_text_color);
    }
}
