package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.percentlayout.widget.a;

@Deprecated
public class PercentRelativeLayout extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    private final a f6079a = new a(this);

    public PercentRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public a generateDefaultLayoutParams() {
        return new a(-1, -1);
    }

    /* renamed from: b */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f6079a.e();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        this.f6079a.a(i10, i11);
        super.onMeasure(i10, i11);
        if (this.f6079a.d()) {
            super.onMeasure(i10, i11);
        }
    }

    @Deprecated
    public static class a extends RelativeLayout.LayoutParams implements a.b {

        /* renamed from: a  reason: collision with root package name */
        private a.C0089a f6080a;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6080a = a.c(context, attributeSet);
        }

        public a.C0089a a() {
            if (this.f6080a == null) {
                this.f6080a = new a.C0089a();
            }
            return this.f6080a;
        }

        /* access modifiers changed from: protected */
        public void setBaseAttributes(TypedArray typedArray, int i10, int i11) {
            a.b(this, typedArray, i10, i11);
        }

        public a(int i10, int i11) {
            super(i10, i11);
        }
    }
}
