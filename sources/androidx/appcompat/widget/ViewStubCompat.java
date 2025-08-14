package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.j;
import java.lang.ref.WeakReference;

public final class ViewStubCompat extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f1171a;

    /* renamed from: b  reason: collision with root package name */
    private int f1172b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<View> f1173c;

    /* renamed from: d  reason: collision with root package name */
    private LayoutInflater f1174d;

    /* renamed from: e  reason: collision with root package name */
    private a f1175e;

    public interface a {
        void a(ViewStubCompat viewStubCompat, View view);
    }

    public ViewStubCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public View a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        } else if (this.f1171a != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f1174d;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f1171a, viewGroup, false);
            int i10 = this.f1172b;
            if (i10 != -1) {
                inflate.setId(i10);
            }
            int indexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            } else {
                viewGroup.addView(inflate, indexOfChild);
            }
            this.f1173c = new WeakReference<>(inflate);
            a aVar = this.f1175e;
            if (aVar != null) {
                aVar.a(this, inflate);
            }
            return inflate;
        } else {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
    }

    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f1172b;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f1174d;
    }

    public int getLayoutResource() {
        return this.f1171a;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i10) {
        this.f1172b = i10;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f1174d = layoutInflater;
    }

    public void setLayoutResource(int i10) {
        this.f1171a = i10;
    }

    public void setOnInflateListener(a aVar) {
        this.f1175e = aVar;
    }

    public void setVisibility(int i10) {
        WeakReference<View> weakReference = this.f1173c;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view != null) {
                view.setVisibility(i10);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i10);
        if (i10 == 0 || i10 == 4) {
            a();
        }
    }

    public ViewStubCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1171a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.Y3, i10, 0);
        this.f1172b = obtainStyledAttributes.getResourceId(j.f8362b4, -1);
        this.f1171a = obtainStyledAttributes.getResourceId(j.f8356a4, 0);
        setId(obtainStyledAttributes.getResourceId(j.Z3, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
