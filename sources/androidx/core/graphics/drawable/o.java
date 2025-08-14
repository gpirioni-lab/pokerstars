package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

final class o extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    int f4495a;

    /* renamed from: b  reason: collision with root package name */
    Drawable.ConstantState f4496b;

    /* renamed from: c  reason: collision with root package name */
    ColorStateList f4497c = null;

    /* renamed from: d  reason: collision with root package name */
    PorterDuff.Mode f4498d = m.f4487g;

    o(@Nullable o oVar) {
        if (oVar != null) {
            this.f4495a = oVar.f4495a;
            this.f4496b = oVar.f4496b;
            this.f4497c = oVar.f4497c;
            this.f4498d = oVar.f4498d;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        return this.f4496b != null;
    }

    public int getChangingConfigurations() {
        int i10;
        int i11 = this.f4495a;
        Drawable.ConstantState constantState = this.f4496b;
        if (constantState != null) {
            i10 = constantState.getChangingConfigurations();
        } else {
            i10 = 0;
        }
        return i11 | i10;
    }

    @NonNull
    public Drawable newDrawable() {
        return newDrawable((Resources) null);
    }

    @NonNull
    public Drawable newDrawable(@Nullable Resources resources) {
        return new n(this, resources);
    }
}
