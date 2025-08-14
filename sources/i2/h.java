package i2;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.emoji2.text.e;

@RequiresApi
class h implements TransformationMethod {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final TransformationMethod f11679a;

    h(@Nullable TransformationMethod transformationMethod) {
        this.f11679a = transformationMethod;
    }

    public TransformationMethod a() {
        return this.f11679a;
    }

    public CharSequence getTransformation(@Nullable CharSequence charSequence, @NonNull View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f11679a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || e.b().d() != 1) {
            return charSequence;
        }
        return e.b().o(charSequence);
    }

    public void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i10, Rect rect) {
        TransformationMethod transformationMethod = this.f11679a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i10, rect);
        }
    }
}
