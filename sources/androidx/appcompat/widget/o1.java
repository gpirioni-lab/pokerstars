package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.view.menu.p;
import androidx.core.view.n0;
import androidx.core.widget.n;
import c0.j;
import java.lang.reflect.Method;

public class o1 implements p {
    private static Method G;
    private static Method H;
    private static Method I;
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* renamed from: a  reason: collision with root package name */
    private Context f1397a;

    /* renamed from: b  reason: collision with root package name */
    private ListAdapter f1398b;

    /* renamed from: c  reason: collision with root package name */
    l1 f1399c;

    /* renamed from: d  reason: collision with root package name */
    private int f1400d;

    /* renamed from: e  reason: collision with root package name */
    private int f1401e;

    /* renamed from: f  reason: collision with root package name */
    private int f1402f;

    /* renamed from: g  reason: collision with root package name */
    private int f1403g;

    /* renamed from: h  reason: collision with root package name */
    private int f1404h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1405i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1406j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1407k;

    /* renamed from: l  reason: collision with root package name */
    private int f1408l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1409m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1410n;

    /* renamed from: o  reason: collision with root package name */
    int f1411o;

    /* renamed from: p  reason: collision with root package name */
    private View f1412p;

    /* renamed from: q  reason: collision with root package name */
    private int f1413q;

    /* renamed from: r  reason: collision with root package name */
    private DataSetObserver f1414r;

    /* renamed from: s  reason: collision with root package name */
    private View f1415s;

    /* renamed from: t  reason: collision with root package name */
    private Drawable f1416t;

    /* renamed from: u  reason: collision with root package name */
    private AdapterView.OnItemClickListener f1417u;

    /* renamed from: v  reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1418v;

    /* renamed from: w  reason: collision with root package name */
    final i f1419w;

    /* renamed from: x  reason: collision with root package name */
    private final h f1420x;

    /* renamed from: y  reason: collision with root package name */
    private final g f1421y;

    /* renamed from: z  reason: collision with root package name */
    private final e f1422z;

    class a implements Runnable {
        a() {
        }

        public void run() {
            View r10 = o1.this.r();
            if (r10 != null && r10.getWindowToken() != null) {
                o1.this.show();
            }
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            l1 l1Var;
            if (i10 != -1 && (l1Var = o1.this.f1399c) != null) {
                l1Var.setListSelectionHidden(false);
            }
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @RequiresApi
    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    @RequiresApi
    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    private class e implements Runnable {
        e() {
        }

        public void run() {
            o1.this.p();
        }
    }

    private class f extends DataSetObserver {
        f() {
        }

        public void onChanged() {
            if (o1.this.a()) {
                o1.this.show();
            }
        }

        public void onInvalidated() {
            o1.this.dismiss();
        }
    }

    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1 && !o1.this.y() && o1.this.F.getContentView() != null) {
                o1 o1Var = o1.this;
                o1Var.B.removeCallbacks(o1Var.f1419w);
                o1.this.f1419w.run();
            }
        }
    }

    private class h implements View.OnTouchListener {
        h() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = o1.this.F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < o1.this.F.getWidth() && y10 >= 0 && y10 < o1.this.F.getHeight()) {
                o1 o1Var = o1.this;
                o1Var.B.postDelayed(o1Var.f1419w, 250);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                o1 o1Var2 = o1.this;
                o1Var2.B.removeCallbacks(o1Var2.f1419w);
                return false;
            }
        }
    }

    private class i implements Runnable {
        i() {
        }

        public void run() {
            l1 l1Var = o1.this.f1399c;
            if (l1Var != null && n0.Y(l1Var) && o1.this.f1399c.getCount() > o1.this.f1399c.getChildCount()) {
                int childCount = o1.this.f1399c.getChildCount();
                o1 o1Var = o1.this;
                if (childCount <= o1Var.f1411o) {
                    o1Var.F.setInputMethodMode(2);
                    o1.this.show();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            Class<PopupWindow> cls = PopupWindow.class;
            try {
                G = cls.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                I = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            Class<PopupWindow> cls2 = PopupWindow.class;
            try {
                H = cls2.getDeclaredMethod("getMaxAvailableHeight", new Class[]{View.class, Integer.TYPE, Boolean.TYPE});
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public o1(@NonNull Context context) {
        this(context, (AttributeSet) null, c0.a.H);
    }

    private void A() {
        View view = this.f1412p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1412p);
            }
        }
    }

    private void M(boolean z10) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = G;
            if (method != null) {
                try {
                    method.invoke(this.F, new Object[]{Boolean.valueOf(z10)});
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            d.b(this.F, z10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v23, resolved type: androidx.appcompat.widget.l1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v24, resolved type: androidx.appcompat.widget.l1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: android.widget.LinearLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: androidx.appcompat.widget.l1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int o() {
        /*
            r12 = this;
            androidx.appcompat.widget.l1 r0 = r12.f1399c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = -1
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L_0x00bf
            android.content.Context r0 = r12.f1397a
            androidx.appcompat.widget.o1$a r5 = new androidx.appcompat.widget.o1$a
            r5.<init>()
            r12.A = r5
            boolean r5 = r12.E
            r5 = r5 ^ r3
            androidx.appcompat.widget.l1 r5 = r12.q(r0, r5)
            r12.f1399c = r5
            android.graphics.drawable.Drawable r6 = r12.f1416t
            if (r6 == 0) goto L_0x0022
            r5.setSelector(r6)
        L_0x0022:
            androidx.appcompat.widget.l1 r5 = r12.f1399c
            android.widget.ListAdapter r6 = r12.f1398b
            r5.setAdapter(r6)
            androidx.appcompat.widget.l1 r5 = r12.f1399c
            android.widget.AdapterView$OnItemClickListener r6 = r12.f1417u
            r5.setOnItemClickListener(r6)
            androidx.appcompat.widget.l1 r5 = r12.f1399c
            r5.setFocusable(r3)
            androidx.appcompat.widget.l1 r5 = r12.f1399c
            r5.setFocusableInTouchMode(r3)
            androidx.appcompat.widget.l1 r5 = r12.f1399c
            androidx.appcompat.widget.o1$b r6 = new androidx.appcompat.widget.o1$b
            r6.<init>()
            r5.setOnItemSelectedListener(r6)
            androidx.appcompat.widget.l1 r5 = r12.f1399c
            androidx.appcompat.widget.o1$g r6 = r12.f1421y
            r5.setOnScrollListener(r6)
            android.widget.AdapterView$OnItemSelectedListener r5 = r12.f1418v
            if (r5 == 0) goto L_0x0054
            androidx.appcompat.widget.l1 r6 = r12.f1399c
            r6.setOnItemSelectedListener(r5)
        L_0x0054:
            androidx.appcompat.widget.l1 r5 = r12.f1399c
            android.view.View r6 = r12.f1412p
            if (r6 == 0) goto L_0x00b8
            android.widget.LinearLayout r7 = new android.widget.LinearLayout
            r7.<init>(r0)
            r7.setOrientation(r3)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r8 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2, r4, r8)
            int r8 = r12.f1413q
            if (r8 == 0) goto L_0x008f
            if (r8 == r3) goto L_0x0088
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "Invalid hint position "
            r0.append(r5)
            int r5 = r12.f1413q
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "ListPopupWindow"
            android.util.Log.e(r5, r0)
            goto L_0x0095
        L_0x0088:
            r7.addView(r5, r0)
            r7.addView(r6)
            goto L_0x0095
        L_0x008f:
            r7.addView(r6)
            r7.addView(r5, r0)
        L_0x0095:
            int r0 = r12.f1401e
            if (r0 < 0) goto L_0x009c
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L_0x009e
        L_0x009c:
            r0 = 0
            r5 = 0
        L_0x009e:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r5)
            r6.measure(r0, r4)
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            int r5 = r6.getMeasuredHeight()
            int r6 = r0.topMargin
            int r5 = r5 + r6
            int r0 = r0.bottomMargin
            int r5 = r5 + r0
            r0 = r5
            r5 = r7
            goto L_0x00b9
        L_0x00b8:
            r0 = 0
        L_0x00b9:
            android.widget.PopupWindow r6 = r12.F
            r6.setContentView(r5)
            goto L_0x00dd
        L_0x00bf:
            android.widget.PopupWindow r0 = r12.F
            android.view.View r0 = r0.getContentView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r0 = r12.f1412p
            if (r0 == 0) goto L_0x00dc
            android.view.ViewGroup$LayoutParams r5 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r5 = (android.widget.LinearLayout.LayoutParams) r5
            int r0 = r0.getMeasuredHeight()
            int r6 = r5.topMargin
            int r0 = r0 + r6
            int r5 = r5.bottomMargin
            int r0 = r0 + r5
            goto L_0x00dd
        L_0x00dc:
            r0 = 0
        L_0x00dd:
            android.widget.PopupWindow r5 = r12.F
            android.graphics.drawable.Drawable r5 = r5.getBackground()
            if (r5 == 0) goto L_0x00f9
            android.graphics.Rect r6 = r12.C
            r5.getPadding(r6)
            android.graphics.Rect r5 = r12.C
            int r6 = r5.top
            int r5 = r5.bottom
            int r5 = r5 + r6
            boolean r7 = r12.f1405i
            if (r7 != 0) goto L_0x00ff
            int r6 = -r6
            r12.f1403g = r6
            goto L_0x00ff
        L_0x00f9:
            android.graphics.Rect r5 = r12.C
            r5.setEmpty()
            r5 = 0
        L_0x00ff:
            android.widget.PopupWindow r6 = r12.F
            int r6 = r6.getInputMethodMode()
            r7 = 2
            if (r6 != r7) goto L_0x0109
            goto L_0x010a
        L_0x0109:
            r3 = 0
        L_0x010a:
            android.view.View r4 = r12.r()
            int r6 = r12.f1403g
            int r3 = r12.s(r4, r6, r3)
            boolean r4 = r12.f1409m
            if (r4 != 0) goto L_0x017b
            int r4 = r12.f1400d
            if (r4 != r2) goto L_0x011d
            goto L_0x017b
        L_0x011d:
            int r4 = r12.f1401e
            r6 = -2
            if (r4 == r6) goto L_0x0144
            r1 = 1073741824(0x40000000, float:2.0)
            if (r4 == r2) goto L_0x012b
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r1)
            goto L_0x015c
        L_0x012b:
            android.content.Context r2 = r12.f1397a
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            android.graphics.Rect r4 = r12.C
            int r6 = r4.left
            int r4 = r4.right
            int r6 = r6 + r4
            int r2 = r2 - r6
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
            goto L_0x015c
        L_0x0144:
            android.content.Context r2 = r12.f1397a
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            android.graphics.Rect r4 = r12.C
            int r6 = r4.left
            int r4 = r4.right
            int r6 = r6 + r4
            int r2 = r2 - r6
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
        L_0x015c:
            r7 = r1
            androidx.appcompat.widget.l1 r6 = r12.f1399c
            r8 = 0
            r9 = -1
            int r10 = r3 - r0
            r11 = -1
            int r1 = r6.d(r7, r8, r9, r10, r11)
            if (r1 <= 0) goto L_0x0179
            androidx.appcompat.widget.l1 r2 = r12.f1399c
            int r2 = r2.getPaddingTop()
            androidx.appcompat.widget.l1 r3 = r12.f1399c
            int r3 = r3.getPaddingBottom()
            int r2 = r2 + r3
            int r5 = r5 + r2
            int r0 = r0 + r5
        L_0x0179:
            int r1 = r1 + r0
            return r1
        L_0x017b:
            int r3 = r3 + r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.o1.o():int");
    }

    private int s(View view, int i10, boolean z10) {
        if (Build.VERSION.SDK_INT > 23) {
            return c.a(this.F, view, i10, z10);
        }
        Method method = H;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.F, new Object[]{view, Integer.valueOf(i10), Boolean.valueOf(z10)})).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.F.getMaxAvailableHeight(view, i10);
    }

    public void B(@Nullable View view) {
        this.f1415s = view;
    }

    public void C(int i10) {
        this.F.setAnimationStyle(i10);
    }

    public void D(int i10) {
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            this.f1401e = rect.left + rect.right + i10;
            return;
        }
        P(i10);
    }

    public void E(int i10) {
        this.f1408l = i10;
    }

    public void F(@Nullable Rect rect) {
        this.D = rect != null ? new Rect(rect) : null;
    }

    public void G(int i10) {
        this.F.setInputMethodMode(i10);
    }

    public void H(boolean z10) {
        this.E = z10;
        this.F.setFocusable(z10);
    }

    public void I(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void J(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.f1417u = onItemClickListener;
    }

    public void K(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1418v = onItemSelectedListener;
    }

    public void L(boolean z10) {
        this.f1407k = true;
        this.f1406j = z10;
    }

    public void N(int i10) {
        this.f1413q = i10;
    }

    public void O(int i10) {
        l1 l1Var = this.f1399c;
        if (a() && l1Var != null) {
            l1Var.setListSelectionHidden(false);
            l1Var.setSelection(i10);
            if (l1Var.getChoiceMode() != 0) {
                l1Var.setItemChecked(i10, true);
            }
        }
    }

    public void P(int i10) {
        this.f1401e = i10;
    }

    public boolean a() {
        return this.F.isShowing();
    }

    public int b() {
        return this.f1402f;
    }

    public void d(int i10) {
        this.f1402f = i10;
    }

    public void dismiss() {
        this.F.dismiss();
        A();
        this.F.setContentView((View) null);
        this.f1399c = null;
        this.B.removeCallbacks(this.f1419w);
    }

    @Nullable
    public Drawable f() {
        return this.F.getBackground();
    }

    public void h(int i10) {
        this.f1403g = i10;
        this.f1405i = true;
    }

    public int k() {
        if (!this.f1405i) {
            return 0;
        }
        return this.f1403g;
    }

    public void l(@Nullable ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1414r;
        if (dataSetObserver == null) {
            this.f1414r = new f();
        } else {
            ListAdapter listAdapter2 = this.f1398b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1398b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1414r);
        }
        l1 l1Var = this.f1399c;
        if (l1Var != null) {
            l1Var.setAdapter(this.f1398b);
        }
    }

    @Nullable
    public ListView n() {
        return this.f1399c;
    }

    public void p() {
        l1 l1Var = this.f1399c;
        if (l1Var != null) {
            l1Var.setListSelectionHidden(true);
            l1Var.requestLayout();
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public l1 q(Context context, boolean z10) {
        return new l1(context, z10);
    }

    @Nullable
    public View r() {
        return this.f1415s;
    }

    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    public void show() {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int o10 = o();
        boolean y10 = y();
        n.b(this.F, this.f1404h);
        boolean z11 = true;
        if (!this.F.isShowing()) {
            int i14 = this.f1401e;
            if (i14 == -1) {
                i14 = -1;
            } else if (i14 == -2) {
                i14 = r().getWidth();
            }
            int i15 = this.f1400d;
            if (i15 == -1) {
                o10 = -1;
            } else if (i15 != -2) {
                o10 = i15;
            }
            this.F.setWidth(i14);
            this.F.setHeight(o10);
            M(true);
            PopupWindow popupWindow = this.F;
            if (this.f1410n || this.f1409m) {
                z10 = false;
            } else {
                z10 = true;
            }
            popupWindow.setOutsideTouchable(z10);
            this.F.setTouchInterceptor(this.f1420x);
            if (this.f1407k) {
                n.a(this.F, this.f1406j);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = I;
                if (method != null) {
                    try {
                        method.invoke(this.F, new Object[]{this.D});
                    } catch (Exception e10) {
                        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                    }
                }
            } else {
                d.a(this.F, this.D);
            }
            n.c(this.F, r(), this.f1402f, this.f1403g, this.f1408l);
            this.f1399c.setSelection(-1);
            if (!this.E || this.f1399c.isInTouchMode()) {
                p();
            }
            if (!this.E) {
                this.B.post(this.f1422z);
            }
        } else if (n0.Y(r())) {
            int i16 = this.f1401e;
            if (i16 == -1) {
                i16 = -1;
            } else if (i16 == -2) {
                i16 = r().getWidth();
            }
            int i17 = this.f1400d;
            if (i17 == -1) {
                if (!y10) {
                    o10 = -1;
                }
                if (y10) {
                    PopupWindow popupWindow2 = this.F;
                    if (this.f1401e == -1) {
                        i13 = -1;
                    } else {
                        i13 = 0;
                    }
                    popupWindow2.setWidth(i13);
                    this.F.setHeight(0);
                } else {
                    PopupWindow popupWindow3 = this.F;
                    if (this.f1401e == -1) {
                        i12 = -1;
                    } else {
                        i12 = 0;
                    }
                    popupWindow3.setWidth(i12);
                    this.F.setHeight(-1);
                }
            } else if (i17 != -2) {
                o10 = i17;
            }
            PopupWindow popupWindow4 = this.F;
            if (this.f1410n || this.f1409m) {
                z11 = false;
            }
            popupWindow4.setOutsideTouchable(z11);
            PopupWindow popupWindow5 = this.F;
            View r10 = r();
            int i18 = this.f1402f;
            int i19 = this.f1403g;
            if (i16 < 0) {
                i10 = -1;
            } else {
                i10 = i16;
            }
            if (o10 < 0) {
                i11 = -1;
            } else {
                i11 = o10;
            }
            popupWindow5.update(r10, i18, i19, i10, i11);
        }
    }

    @Nullable
    public Object t() {
        if (!a()) {
            return null;
        }
        return this.f1399c.getSelectedItem();
    }

    public long u() {
        if (!a()) {
            return Long.MIN_VALUE;
        }
        return this.f1399c.getSelectedItemId();
    }

    public int v() {
        if (!a()) {
            return -1;
        }
        return this.f1399c.getSelectedItemPosition();
    }

    @Nullable
    public View w() {
        if (!a()) {
            return null;
        }
        return this.f1399c.getSelectedView();
    }

    public int x() {
        return this.f1401e;
    }

    public boolean y() {
        return this.F.getInputMethodMode() == 2;
    }

    public boolean z() {
        return this.E;
    }

    public o1(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public o1(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        this.f1400d = -2;
        this.f1401e = -2;
        this.f1404h = 1002;
        this.f1408l = 0;
        this.f1409m = false;
        this.f1410n = false;
        this.f1411o = Integer.MAX_VALUE;
        this.f1413q = 0;
        this.f1419w = new i();
        this.f1420x = new h();
        this.f1421y = new g();
        this.f1422z = new e();
        this.C = new Rect();
        this.f1397a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f8450t1, i10, i11);
        this.f1402f = obtainStyledAttributes.getDimensionPixelOffset(j.f8455u1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(j.f8460v1, 0);
        this.f1403g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1405i = true;
        }
        obtainStyledAttributes.recycle();
        r rVar = new r(context, attributeSet, i10, i11);
        this.F = rVar;
        rVar.setInputMethodMode(1);
    }
}
