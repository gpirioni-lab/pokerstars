package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.b;
import c0.j;

public abstract class a {

    public interface b {
        void onMenuVisibilityChanged(boolean z10);
    }

    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract void h(boolean z10);

    public abstract int i();

    public abstract Context j();

    public boolean k() {
        return false;
    }

    public void l(Configuration configuration) {
    }

    /* access modifiers changed from: package-private */
    public void m() {
    }

    public abstract boolean n(int i10, KeyEvent keyEvent);

    public boolean o(KeyEvent keyEvent) {
        return false;
    }

    public boolean p() {
        return false;
    }

    public abstract void q(boolean z10);

    public abstract void r(boolean z10);

    public abstract void s(boolean z10);

    public abstract void t(int i10);

    public abstract void u(@Nullable Drawable drawable);

    public abstract void v(boolean z10);

    public abstract void w(boolean z10);

    public abstract void x(CharSequence charSequence);

    public androidx.appcompat.view.b y(b.a aVar) {
        return null;
    }

    /* renamed from: androidx.appcompat.app.a$a  reason: collision with other inner class name */
    public static class C0013a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f555a = 8388627;

        public C0013a(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f8448t);
            this.f555a = obtainStyledAttributes.getInt(j.f8453u, 0);
            obtainStyledAttributes.recycle();
        }

        public C0013a(int i10, int i11) {
            super(i10, i11);
        }

        public C0013a(C0013a aVar) {
            super(aVar);
            this.f555a = aVar.f555a;
        }

        public C0013a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }
}
