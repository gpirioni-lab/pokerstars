package androidx.appcompat.widget;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.widget.LinearLayoutCompat;

public class a2 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: j  reason: collision with root package name */
    private static final Interpolator f1187j = new DecelerateInterpolator();

    /* renamed from: a  reason: collision with root package name */
    Runnable f1188a;

    /* renamed from: b  reason: collision with root package name */
    private c f1189b;

    /* renamed from: c  reason: collision with root package name */
    LinearLayoutCompat f1190c;

    /* renamed from: d  reason: collision with root package name */
    private Spinner f1191d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1192e;

    /* renamed from: f  reason: collision with root package name */
    int f1193f;

    /* renamed from: g  reason: collision with root package name */
    int f1194g;

    /* renamed from: h  reason: collision with root package name */
    private int f1195h;

    /* renamed from: i  reason: collision with root package name */
    private int f1196i;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f1197a;

        a(View view) {
            this.f1197a = view;
        }

        public void run() {
            a2.this.smoothScrollTo(this.f1197a.getLeft() - ((a2.this.getWidth() - this.f1197a.getWidth()) / 2), 0);
            a2.this.f1188a = null;
        }
    }

    private class b extends BaseAdapter {
        b() {
        }

        public int getCount() {
            return a2.this.f1190c.getChildCount();
        }

        public Object getItem(int i10) {
            return ((d) a2.this.f1190c.getChildAt(i10)).b();
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return a2.this.c((a.c) getItem(i10), true);
            }
            ((d) view).a((a.c) getItem(i10));
            return view;
        }
    }

    private class c implements View.OnClickListener {
        c() {
        }

        public void onClick(View view) {
            boolean z10;
            ((d) view).b().e();
            int childCount = a2.this.f1190c.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = a2.this.f1190c.getChildAt(i10);
                if (childAt == view) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                childAt.setSelected(z10);
            }
        }
    }

    private class d extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1201a;

        /* renamed from: b  reason: collision with root package name */
        private a.c f1202b;

        /* renamed from: c  reason: collision with root package name */
        private TextView f1203c;

        /* renamed from: d  reason: collision with root package name */
        private ImageView f1204d;

        /* renamed from: e  reason: collision with root package name */
        private View f1205e;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public d(android.content.Context r6, androidx.appcompat.app.a.c r7, boolean r8) {
            /*
                r4 = this;
                androidx.appcompat.widget.a2.this = r5
                int r5 = c0.a.f8212d
                r0 = 0
                r4.<init>(r6, r0, r5)
                r1 = 1
                int[] r1 = new int[r1]
                r2 = 16842964(0x10100d4, float:2.3694152E-38)
                r3 = 0
                r1[r3] = r2
                r4.f1201a = r1
                r4.f1202b = r7
                androidx.appcompat.widget.i2 r5 = androidx.appcompat.widget.i2.v(r6, r0, r1, r5, r3)
                boolean r6 = r5.s(r3)
                if (r6 == 0) goto L_0x0026
                android.graphics.drawable.Drawable r6 = r5.g(r3)
                r4.setBackgroundDrawable(r6)
            L_0x0026:
                r5.w()
                if (r8 == 0) goto L_0x0031
                r5 = 8388627(0x800013, float:1.175497E-38)
                r4.setGravity(r5)
            L_0x0031:
                r4.c()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.a2.d.<init>(androidx.appcompat.widget.a2, android.content.Context, androidx.appcompat.app.a$c, boolean):void");
        }

        public void a(a.c cVar) {
            this.f1202b = cVar;
            c();
        }

        public a.c b() {
            return this.f1202b;
        }

        public void c() {
            a.c cVar = this.f1202b;
            View b10 = cVar.b();
            CharSequence charSequence = null;
            if (b10 != null) {
                ViewParent parent = b10.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b10);
                    }
                    addView(b10);
                }
                this.f1205e = b10;
                TextView textView = this.f1203c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1204d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1204d.setImageDrawable((Drawable) null);
                    return;
                }
                return;
            }
            View view = this.f1205e;
            if (view != null) {
                removeView(view);
                this.f1205e = null;
            }
            Drawable c10 = cVar.c();
            CharSequence d10 = cVar.d();
            if (c10 != null) {
                if (this.f1204d == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1204d = appCompatImageView;
                }
                this.f1204d.setImageDrawable(c10);
                this.f1204d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1204d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1204d.setImageDrawable((Drawable) null);
                }
            }
            boolean z10 = !TextUtils.isEmpty(d10);
            if (z10) {
                if (this.f1203c == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null, c0.a.f8213e);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1203c = appCompatTextView;
                }
                this.f1203c.setText(d10);
                this.f1203c.setVisibility(0);
            } else {
                TextView textView2 = this.f1203c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1203c.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1204d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            if (!z10) {
                charSequence = cVar.a();
            }
            o2.a(this, charSequence);
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        public void onMeasure(int i10, int i11) {
            int i12;
            super.onMeasure(i10, i11);
            if (a2.this.f1193f > 0 && getMeasuredWidth() > (i12 = a2.this.f1193f)) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
            }
        }

        public void setSelected(boolean z10) {
            boolean z11;
            if (isSelected() != z10) {
                z11 = true;
            } else {
                z11 = false;
            }
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    private Spinner b() {
        r0 r0Var = new r0(getContext(), (AttributeSet) null, c0.a.f8216h);
        r0Var.setLayoutParams(new LinearLayoutCompat.a(-2, -1));
        r0Var.setOnItemSelectedListener(this);
        return r0Var;
    }

    private boolean d() {
        Spinner spinner = this.f1191d;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (!d()) {
            if (this.f1191d == null) {
                this.f1191d = b();
            }
            removeView(this.f1190c);
            addView(this.f1191d, new ViewGroup.LayoutParams(-2, -1));
            if (this.f1191d.getAdapter() == null) {
                this.f1191d.setAdapter(new b());
            }
            Runnable runnable = this.f1188a;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.f1188a = null;
            }
            this.f1191d.setSelection(this.f1196i);
        }
    }

    private boolean f() {
        if (!d()) {
            return false;
        }
        removeView(this.f1191d);
        addView(this.f1190c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1191d.getSelectedItemPosition());
        return false;
    }

    public void a(int i10) {
        View childAt = this.f1190c.getChildAt(i10);
        Runnable runnable = this.f1188a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1188a = aVar;
        post(aVar);
    }

    /* access modifiers changed from: package-private */
    public d c(a.c cVar, boolean z10) {
        d dVar = new d(getContext(), cVar, z10);
        if (z10) {
            dVar.setBackgroundDrawable((Drawable) null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1195h));
        } else {
            dVar.setFocusable(true);
            if (this.f1189b == null) {
                this.f1189b = new c();
            }
            dVar.setOnClickListener(this.f1189b);
        }
        return dVar;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1188a;
        if (runnable != null) {
            post(runnable);
        }
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(getContext());
        setContentHeight(b10.f());
        this.f1194g = b10.e();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1188a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).b().e();
    }

    public void onMeasure(int i10, int i11) {
        boolean z10;
        int mode = View.MeasureSpec.getMode(i10);
        boolean z11 = true;
        if (mode == 1073741824) {
            z10 = true;
        } else {
            z10 = false;
        }
        setFillViewport(z10);
        int childCount = this.f1190c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1193f = -1;
        } else {
            if (childCount > 2) {
                this.f1193f = (int) (((float) View.MeasureSpec.getSize(i10)) * 0.4f);
            } else {
                this.f1193f = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f1193f = Math.min(this.f1193f, this.f1194g);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1195h, 1073741824);
        if (z10 || !this.f1192e) {
            z11 = false;
        }
        if (z11) {
            this.f1190c.measure(0, makeMeasureSpec);
            if (this.f1190c.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                e();
            } else {
                f();
            }
        } else {
            f();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z10 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f1196i);
        }
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z10) {
        this.f1192e = z10;
    }

    public void setContentHeight(int i10) {
        this.f1195h = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        boolean z10;
        this.f1196i = i10;
        int childCount = this.f1190c.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f1190c.getChildAt(i11);
            if (i11 == i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            childAt.setSelected(z10);
            if (z10) {
                a(i10);
            }
        }
        Spinner spinner = this.f1191d;
        if (spinner != null && i10 >= 0) {
            spinner.setSelection(i10);
        }
    }
}
