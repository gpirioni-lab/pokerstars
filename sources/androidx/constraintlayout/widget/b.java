package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p1.e;
import p1.i;

public abstract class b extends View {

    /* renamed from: a  reason: collision with root package name */
    protected int[] f3711a = new int[32];

    /* renamed from: b  reason: collision with root package name */
    protected int f3712b;

    /* renamed from: c  reason: collision with root package name */
    protected Context f3713c;

    /* renamed from: d  reason: collision with root package name */
    protected i f3714d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f3715e = false;

    /* renamed from: f  reason: collision with root package name */
    protected String f3716f;

    /* renamed from: g  reason: collision with root package name */
    protected String f3717g;

    /* renamed from: h  reason: collision with root package name */
    private View[] f3718h = null;

    /* renamed from: i  reason: collision with root package name */
    protected HashMap<Integer, String> f3719i = new HashMap<>();

    public b(Context context) {
        super(context);
        this.f3713c = context;
        n((AttributeSet) null);
    }

    private void e(String str) {
        if (str != null && str.length() != 0 && this.f3713c != null) {
            String trim = str.trim();
            if (getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
            }
            int l10 = l(trim);
            if (l10 != 0) {
                this.f3719i.put(Integer.valueOf(l10), trim);
                f(l10);
                return;
            }
            Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
        }
    }

    private void f(int i10) {
        if (i10 != getId()) {
            int i11 = this.f3712b + 1;
            int[] iArr = this.f3711a;
            if (i11 > iArr.length) {
                this.f3711a = Arrays.copyOf(iArr, iArr.length * 2);
            }
            int[] iArr2 = this.f3711a;
            int i12 = this.f3712b;
            iArr2[i12] = i10;
            this.f3712b = i12 + 1;
        }
    }

    private void g(String str) {
        if (str != null && str.length() != 0 && this.f3713c != null) {
            String trim = str.trim();
            ConstraintLayout constraintLayout = null;
            if (getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) getParent();
            }
            if (constraintLayout == null) {
                Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }
            int childCount = constraintLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = constraintLayout.getChildAt(i10);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.b) && trim.equals(((ConstraintLayout.b) layoutParams).f3648c0)) {
                    if (childAt.getId() == -1) {
                        Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                    } else {
                        f(childAt.getId());
                    }
                }
            }
        }
    }

    private int k(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        if (str == null || constraintLayout == null || (resources = this.f3713c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                String str2 = null;
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int l(String str) {
        ConstraintLayout constraintLayout;
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        } else {
            constraintLayout = null;
        }
        int i10 = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                i10 = ((Integer) designInformation).intValue();
            }
        }
        if (i10 == 0 && constraintLayout != null) {
            i10 = k(constraintLayout, str);
        }
        if (i10 == 0) {
            try {
                i10 = h.class.getField(str).getInt((Object) null);
            } catch (Exception unused) {
            }
        }
        if (i10 == 0) {
            return this.f3713c.getResources().getIdentifier(str, TtmlNode.ATTR_ID, this.f3713c.getPackageName());
        }
        return i10;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f3711a, this.f3712b);
    }

    /* access modifiers changed from: protected */
    public void h() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ConstraintLayout)) {
            i((ConstraintLayout) parent);
        }
    }

    /* access modifiers changed from: protected */
    public void i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f3712b; i10++) {
            View viewById = constraintLayout.getViewById(this.f3711a[i10]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void j(ConstraintLayout constraintLayout) {
    }

    /* access modifiers changed from: protected */
    public View[] m(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f3718h;
        if (viewArr == null || viewArr.length != this.f3712b) {
            this.f3718h = new View[this.f3712b];
        }
        for (int i10 = 0; i10 < this.f3712b; i10++) {
            this.f3718h[i10] = constraintLayout.getViewById(this.f3711a[i10]);
        }
        return this.f3718h;
    }

    /* access modifiers changed from: protected */
    public void n(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f4012n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.G1) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f3716f = string;
                    setIds(string);
                } else if (index == i.H1) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f3717g = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void o(e eVar, boolean z10) {
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3716f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f3717g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    public void onDraw(Canvas canvas) {
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.f3715e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void p(ConstraintLayout constraintLayout) {
    }

    public void q(ConstraintLayout constraintLayout) {
    }

    public void r(ConstraintLayout constraintLayout) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0022, code lost:
        r1 = r5.f3719i.get(java.lang.Integer.valueOf(r1));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(androidx.constraintlayout.widget.ConstraintLayout r6) {
        /*
            r5 = this;
            boolean r0 = r5.isInEditMode()
            if (r0 == 0) goto L_0x000b
            java.lang.String r0 = r5.f3716f
            r5.setIds(r0)
        L_0x000b:
            p1.i r0 = r5.f3714d
            if (r0 != 0) goto L_0x0010
            return
        L_0x0010:
            r0.c()
            r0 = 0
        L_0x0014:
            int r1 = r5.f3712b
            if (r0 >= r1) goto L_0x0053
            int[] r1 = r5.f3711a
            r1 = r1[r0]
            android.view.View r2 = r6.getViewById(r1)
            if (r2 != 0) goto L_0x0045
            java.util.HashMap<java.lang.Integer, java.lang.String> r3 = r5.f3719i
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r3.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            int r3 = r5.k(r6, r1)
            if (r3 == 0) goto L_0x0045
            int[] r2 = r5.f3711a
            r2[r0] = r3
            java.util.HashMap<java.lang.Integer, java.lang.String> r2 = r5.f3719i
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r2.put(r4, r1)
            android.view.View r2 = r6.getViewById(r3)
        L_0x0045:
            if (r2 == 0) goto L_0x0050
            p1.i r1 = r5.f3714d
            p1.e r2 = r6.getViewWidget(r2)
            r1.a(r2)
        L_0x0050:
            int r0 = r0 + 1
            goto L_0x0014
        L_0x0053:
            p1.i r0 = r5.f3714d
            p1.f r6 = r6.mLayoutWidget
            r0.b(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.b.s(androidx.constraintlayout.widget.ConstraintLayout):void");
    }

    /* access modifiers changed from: protected */
    public void setIds(String str) {
        this.f3716f = str;
        if (str != null) {
            int i10 = 0;
            this.f3712b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i10);
                if (indexOf == -1) {
                    e(str.substring(i10));
                    return;
                } else {
                    e(str.substring(i10, indexOf));
                    i10 = indexOf + 1;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void setReferenceTags(String str) {
        this.f3717g = str;
        if (str != null) {
            int i10 = 0;
            this.f3712b = 0;
            while (true) {
                int indexOf = str.indexOf(44, i10);
                if (indexOf == -1) {
                    g(str.substring(i10));
                    return;
                } else {
                    g(str.substring(i10, indexOf));
                    i10 = indexOf + 1;
                }
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f3716f = null;
        this.f3712b = 0;
        for (int f10 : iArr) {
            f(f10);
        }
    }

    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f3716f == null) {
            f(i10);
        }
    }

    public void t() {
        if (this.f3714d != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                ((ConstraintLayout.b) layoutParams).f3686v0 = (e) this.f3714d;
            }
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3713c = context;
        n(attributeSet);
    }
}
