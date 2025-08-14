package ze;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.pokerstars.casinog.views.d;

public final /* synthetic */ class q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextView f40882a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Drawable f40883b;

    public /* synthetic */ q0(TextView textView, Drawable drawable) {
        this.f40882a = textView;
        this.f40883b = drawable;
    }

    public final void run() {
        d.X(this.f40882a, this.f40883b);
    }
}
