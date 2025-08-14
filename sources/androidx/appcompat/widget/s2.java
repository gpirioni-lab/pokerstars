package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import c0.d;
import c0.f;
import c0.g;
import c0.i;

class s2 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1486a;

    /* renamed from: b  reason: collision with root package name */
    private final View f1487b;

    /* renamed from: c  reason: collision with root package name */
    private final TextView f1488c;

    /* renamed from: d  reason: collision with root package name */
    private final WindowManager.LayoutParams f1489d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f1490e = new Rect();

    /* renamed from: f  reason: collision with root package name */
    private final int[] f1491f = new int[2];

    /* renamed from: g  reason: collision with root package name */
    private final int[] f1492g = new int[2];

    s2(@NonNull Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1489d = layoutParams;
        this.f1486a = context;
        View inflate = LayoutInflater.from(context).inflate(g.f8329s, (ViewGroup) null);
        this.f1487b = inflate;
        this.f1488c = (TextView) inflate.findViewById(f.f8303s);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = i.f8345a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i10, int i11, boolean z10, WindowManager.LayoutParams layoutParams) {
        int i12;
        int i13;
        int i14;
        int i15;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1486a.getResources().getDimensionPixelOffset(d.f8256m);
        if (view.getWidth() < dimensionPixelOffset) {
            i10 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1486a.getResources().getDimensionPixelOffset(d.f8255l);
            i13 = i11 + dimensionPixelOffset2;
            i12 = i11 - dimensionPixelOffset2;
        } else {
            i13 = view.getHeight();
            i12 = 0;
        }
        layoutParams.gravity = 49;
        Resources resources = this.f1486a.getResources();
        if (z10) {
            i14 = d.f8258o;
        } else {
            i14 = d.f8257n;
        }
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i14);
        View b10 = b(view);
        if (b10 == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        b10.getWindowVisibleDisplayFrame(this.f1490e);
        Rect rect = this.f1490e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources2 = this.f1486a.getResources();
            int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
            if (identifier != 0) {
                i15 = resources2.getDimensionPixelSize(identifier);
            } else {
                i15 = 0;
            }
            DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
            this.f1490e.set(0, i15, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        b10.getLocationOnScreen(this.f1492g);
        view.getLocationOnScreen(this.f1491f);
        int[] iArr = this.f1491f;
        int i16 = iArr[0];
        int[] iArr2 = this.f1492g;
        int i17 = i16 - iArr2[0];
        iArr[0] = i17;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i17 + i10) - (b10.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1487b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f1487b.getMeasuredHeight();
        int i18 = this.f1491f[1];
        int i19 = ((i12 + i18) - dimensionPixelOffset3) - measuredHeight;
        int i20 = i18 + i13 + dimensionPixelOffset3;
        if (z10) {
            if (i19 >= 0) {
                layoutParams.y = i19;
            } else {
                layoutParams.y = i20;
            }
        } else if (measuredHeight + i20 <= this.f1490e.height()) {
            layoutParams.y = i20;
        } else {
            layoutParams.y = i19;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* access modifiers changed from: package-private */
    public void c() {
        if (d()) {
            ((WindowManager) this.f1486a.getSystemService("window")).removeView(this.f1487b);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        return this.f1487b.getParent() != null;
    }

    /* access modifiers changed from: package-private */
    public void e(View view, int i10, int i11, boolean z10, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f1488c.setText(charSequence);
        a(view, i10, i11, z10, this.f1489d);
        ((WindowManager) this.f1486a.getSystemService("window")).addView(this.f1487b, this.f1489d);
    }
}
