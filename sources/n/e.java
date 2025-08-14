package n;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import b.c;

public class e extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f12428a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ URLSpan f12429b;

    public e(k kVar, Context context, URLSpan uRLSpan) {
        this.f12428a = context;
        this.f12429b = uRLSpan;
    }

    public void onClick(@NonNull View view) {
        c.n(this.f12428a, this.f12429b.getURL());
    }
}
