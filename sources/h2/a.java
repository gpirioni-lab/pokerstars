package h2;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f11557a;

    public a(@NonNull View view, AttributeSet attributeSet, int i10, int i11) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, f2.a.f11151b, i10, i11);
            this.f11557a = obtainStyledAttributes.getInteger(f2.a.f11152c, Integer.MAX_VALUE);
            obtainStyledAttributes.recycle();
        }
    }

    public int a() {
        return this.f11557a;
    }
}
