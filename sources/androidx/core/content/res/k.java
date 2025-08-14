package androidx.core.content.res;

import android.graphics.Typeface;
import androidx.core.content.res.h;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.e f4455a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Typeface f4456b;

    public /* synthetic */ k(h.e eVar, Typeface typeface) {
        this.f4455a = eVar;
        this.f4456b = typeface;
    }

    public final void run() {
        this.f4455a.lambda$callbackSuccessAsync$0(this.f4456b);
    }
}
