package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

class h2 extends y1 {

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<Context> f1304b;

    public h2(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f1304b = new WeakReference<>(context);
    }

    public Drawable getDrawable(int i10) throws Resources.NotFoundException {
        Drawable a10 = a(i10);
        Context context = this.f1304b.get();
        if (!(a10 == null || context == null)) {
            x1.h().x(context, i10, a10);
        }
        return a10;
    }
}
