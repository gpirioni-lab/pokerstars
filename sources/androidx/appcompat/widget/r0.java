package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.p;
import androidx.core.view.n0;

public class r0 extends Spinner {
    @SuppressLint({"ResourceType"})

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f1450i = {16843505};

    /* renamed from: a  reason: collision with root package name */
    private final e f1451a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f1452b;

    /* renamed from: c  reason: collision with root package name */
    private n1 f1453c;

    /* renamed from: d  reason: collision with root package name */
    private SpinnerAdapter f1454d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f1455e;

    /* renamed from: f  reason: collision with root package name */
    private j f1456f;

    /* renamed from: g  reason: collision with root package name */
    int f1457g;

    /* renamed from: h  reason: collision with root package name */
    final Rect f1458h;

    class a extends n1 {

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ h f1459j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(View view, h hVar) {
            super(view);
            this.f1459j = hVar;
        }

        public p b() {
            return this.f1459j;
        }

        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (r0.this.getInternalPopup().a()) {
                return true;
            }
            r0.this.b();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        public void onGlobalLayout() {
            if (!r0.this.getInternalPopup().a()) {
                r0.this.b();
            }
            ViewTreeObserver viewTreeObserver = r0.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                c.a(viewTreeObserver, this);
            }
        }
    }

    @RequiresApi
    private static final class c {
        static void a(@NonNull ViewTreeObserver viewTreeObserver, @Nullable ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    @RequiresApi
    private static final class d {
        static int a(@NonNull View view) {
            return view.getTextAlignment();
        }

        static int b(@NonNull View view) {
            return view.getTextDirection();
        }

        static void c(@NonNull View view, int i10) {
            view.setTextAlignment(i10);
        }

        static void d(@NonNull View view, int i10) {
            view.setTextDirection(i10);
        }
    }

    @RequiresApi
    private static final class e {
        static void a(@NonNull ThemedSpinnerAdapter themedSpinnerAdapter, @Nullable Resources.Theme theme) {
            if (!androidx.core.util.c.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                themedSpinnerAdapter.setDropDownViewTheme(theme);
            }
        }
    }

    @VisibleForTesting
    class f implements j, DialogInterface.OnClickListener {
        @VisibleForTesting

        /* renamed from: a  reason: collision with root package name */
        androidx.appcompat.app.c f1462a;

        /* renamed from: b  reason: collision with root package name */
        private ListAdapter f1463b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f1464c;

        f() {
        }

        public boolean a() {
            androidx.appcompat.app.c cVar = this.f1462a;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        public int b() {
            return 0;
        }

        public void d(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        public void dismiss() {
            androidx.appcompat.app.c cVar = this.f1462a;
            if (cVar != null) {
                cVar.dismiss();
                this.f1462a = null;
            }
        }

        public CharSequence e() {
            return this.f1464c;
        }

        public Drawable f() {
            return null;
        }

        public void g(CharSequence charSequence) {
            this.f1464c = charSequence;
        }

        public void h(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        public void i(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        public void j(int i10, int i11) {
            if (this.f1463b != null) {
                c.a aVar = new c.a(r0.this.getPopupContext());
                CharSequence charSequence = this.f1464c;
                if (charSequence != null) {
                    aVar.setTitle(charSequence);
                }
                androidx.appcompat.app.c create = aVar.setSingleChoiceItems(this.f1463b, r0.this.getSelectedItemPosition(), (DialogInterface.OnClickListener) this).create();
                this.f1462a = create;
                ListView c10 = create.c();
                d.d(c10, i10);
                d.c(c10, i11);
                this.f1462a.show();
            }
        }

        public int k() {
            return 0;
        }

        public void l(ListAdapter listAdapter) {
            this.f1463b = listAdapter;
        }

        public void onClick(DialogInterface dialogInterface, int i10) {
            r0.this.setSelection(i10);
            if (r0.this.getOnItemClickListener() != null) {
                r0.this.performItemClick((View) null, i10, this.f1463b.getItemId(i10));
            }
            dismiss();
        }

        public void setBackgroundDrawable(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }
    }

    private static class g implements ListAdapter, SpinnerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private SpinnerAdapter f1466a;

        /* renamed from: b  reason: collision with root package name */
        private ListAdapter f1467b;

        public g(@Nullable SpinnerAdapter spinnerAdapter, @Nullable Resources.Theme theme) {
            this.f1466a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1467b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                e.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            } else if (spinnerAdapter instanceof e2) {
                e2 e2Var = (e2) spinnerAdapter;
                if (e2Var.getDropDownViewTheme() == null) {
                    e2Var.setDropDownViewTheme(theme);
                }
            }
        }

        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1467b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1466a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1466a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1466a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1466a;
            if (spinnerAdapter == null) {
                return -1;
            }
            return spinnerAdapter.getItemId(i10);
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        public int getViewTypeCount() {
            return 1;
        }

        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1466a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        public boolean isEmpty() {
            return getCount() == 0;
        }

        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f1467b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1466a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1466a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    @VisibleForTesting
    class h extends o1 implements j {
        private CharSequence K;
        ListAdapter L;
        private final Rect O = new Rect();
        private int P;

        class a implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ r0 f1468a;

            a(r0 r0Var) {
                this.f1468a = r0Var;
            }

            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                r0.this.setSelection(i10);
                if (r0.this.getOnItemClickListener() != null) {
                    h hVar = h.this;
                    r0.this.performItemClick(view, i10, hVar.L.getItemId(i10));
                }
                h.this.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            public void onGlobalLayout() {
                h hVar = h.this;
                if (!hVar.T(r0.this)) {
                    h.this.dismiss();
                    return;
                }
                h.this.R();
                h.super.show();
            }
        }

        class c implements PopupWindow.OnDismissListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1471a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1471a = onGlobalLayoutListener;
            }

            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = r0.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1471a);
                }
            }
        }

        public h(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            B(r0.this);
            H(true);
            N(0);
            J(new a(r0.this));
        }

        /* access modifiers changed from: package-private */
        public void R() {
            int i10;
            int i11;
            Drawable f10 = f();
            int i12 = 0;
            if (f10 != null) {
                f10.getPadding(r0.this.f1458h);
                if (u2.b(r0.this)) {
                    i11 = r0.this.f1458h.right;
                } else {
                    i11 = -r0.this.f1458h.left;
                }
                i12 = i11;
            } else {
                Rect rect = r0.this.f1458h;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = r0.this.getPaddingLeft();
            int paddingRight = r0.this.getPaddingRight();
            int width = r0.this.getWidth();
            r0 r0Var = r0.this;
            int i13 = r0Var.f1457g;
            if (i13 == -2) {
                int a10 = r0Var.a((SpinnerAdapter) this.L, f());
                int i14 = r0.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = r0.this.f1458h;
                int i15 = (i14 - rect2.left) - rect2.right;
                if (a10 > i15) {
                    a10 = i15;
                }
                D(Math.max(a10, (width - paddingLeft) - paddingRight));
            } else if (i13 == -1) {
                D((width - paddingLeft) - paddingRight);
            } else {
                D(i13);
            }
            if (u2.b(r0.this)) {
                i10 = i12 + (((width - paddingRight) - x()) - S());
            } else {
                i10 = i12 + paddingLeft + S();
            }
            d(i10);
        }

        public int S() {
            return this.P;
        }

        /* access modifiers changed from: package-private */
        public boolean T(View view) {
            return n0.Y(view) && view.getGlobalVisibleRect(this.O);
        }

        public CharSequence e() {
            return this.K;
        }

        public void g(CharSequence charSequence) {
            this.K = charSequence;
        }

        public void i(int i10) {
            this.P = i10;
        }

        public void j(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean a10 = a();
            R();
            G(2);
            super.show();
            ListView n10 = n();
            n10.setChoiceMode(1);
            d.d(n10, i10);
            d.c(n10, i11);
            O(r0.this.getSelectedItemPosition());
            if (!a10 && (viewTreeObserver = r0.this.getViewTreeObserver()) != null) {
                b bVar = new b();
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                I(new c(bVar));
            }
        }

        public void l(ListAdapter listAdapter) {
            super.l(listAdapter);
            this.L = listAdapter;
        }
    }

    static class i extends View.BaseSavedState {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        boolean f1473a;

        class a implements Parcelable.Creator<i> {
            a() {
            }

            /* renamed from: a */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel);
            }

            /* renamed from: b */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f1473a ? (byte) 1 : 0);
        }

        i(Parcel parcel) {
            super(parcel);
            this.f1473a = parcel.readByte() != 0;
        }
    }

    @VisibleForTesting
    interface j {
        boolean a();

        int b();

        void d(int i10);

        void dismiss();

        CharSequence e();

        Drawable f();

        void g(CharSequence charSequence);

        void h(int i10);

        void i(int i10);

        void j(int i10, int i11);

        int k();

        void l(ListAdapter listAdapter);

        void setBackgroundDrawable(Drawable drawable);
    }

    public r0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, c0.a.N);
    }

    /* access modifiers changed from: package-private */
    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i11 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i11;
        }
        drawable.getPadding(this.f1458h);
        Rect rect = this.f1458h;
        return i11 + rect.left + rect.right;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f1456f.j(d.b(this), d.a(this));
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f1451a;
        if (eVar != null) {
            eVar.b();
        }
    }

    public int getDropDownHorizontalOffset() {
        j jVar = this.f1456f;
        if (jVar != null) {
            return jVar.b();
        }
        return super.getDropDownHorizontalOffset();
    }

    public int getDropDownVerticalOffset() {
        j jVar = this.f1456f;
        if (jVar != null) {
            return jVar.k();
        }
        return super.getDropDownVerticalOffset();
    }

    public int getDropDownWidth() {
        if (this.f1456f != null) {
            return this.f1457g;
        }
        return super.getDropDownWidth();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final j getInternalPopup() {
        return this.f1456f;
    }

    public Drawable getPopupBackground() {
        j jVar = this.f1456f;
        if (jVar != null) {
            return jVar.f();
        }
        return super.getPopupBackground();
    }

    public Context getPopupContext() {
        return this.f1452b;
    }

    public CharSequence getPrompt() {
        j jVar = this.f1456f;
        return jVar != null ? jVar.e() : super.getPrompt();
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f1451a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f1451a;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.f1456f;
        if (jVar != null && jVar.a()) {
            this.f1456f.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f1456f != null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        if (iVar.f1473a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new b());
        }
    }

    public Parcelable onSaveInstanceState() {
        boolean z10;
        i iVar = new i(super.onSaveInstanceState());
        j jVar = this.f1456f;
        if (jVar == null || !jVar.a()) {
            z10 = false;
        } else {
            z10 = true;
        }
        iVar.f1473a = z10;
        return iVar;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        n1 n1Var = this.f1453c;
        if (n1Var == null || !n1Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public boolean performClick() {
        j jVar = this.f1456f;
        if (jVar == null) {
            return super.performClick();
        }
        if (jVar.a()) {
            return true;
        }
        b();
        return true;
    }

    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f1451a;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.f1451a;
        if (eVar != null) {
            eVar.g(i10);
        }
    }

    public void setDropDownHorizontalOffset(int i10) {
        j jVar = this.f1456f;
        if (jVar != null) {
            jVar.i(i10);
            this.f1456f.d(i10);
            return;
        }
        super.setDropDownHorizontalOffset(i10);
    }

    public void setDropDownVerticalOffset(int i10) {
        j jVar = this.f1456f;
        if (jVar != null) {
            jVar.h(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    public void setDropDownWidth(int i10) {
        if (this.f1456f != null) {
            this.f1457g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    public void setPopupBackgroundDrawable(Drawable drawable) {
        j jVar = this.f1456f;
        if (jVar != null) {
            jVar.setBackgroundDrawable(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(d0.a.b(getPopupContext(), i10));
    }

    public void setPrompt(CharSequence charSequence) {
        j jVar = this.f1456f;
        if (jVar != null) {
            jVar.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        e eVar = this.f1451a;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        e eVar = this.f1451a;
        if (eVar != null) {
            eVar.j(mode);
        }
    }

    public r0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1455e) {
            this.f1454d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1456f != null) {
            Context context = this.f1452b;
            if (context == null) {
                context = getContext();
            }
            this.f1456f.l(new g(spinnerAdapter, context.getTheme()));
        }
    }

    public r0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, (Resources.Theme) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0060, code lost:
        if (r11 != null) goto L_0x004f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r0(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.Nullable android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) {
        /*
            r6 = this;
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.f1458h = r0
            android.content.Context r0 = r6.getContext()
            androidx.appcompat.widget.d2.a(r6, r0)
            int[] r0 = c0.j.F2
            r1 = 0
            androidx.appcompat.widget.i2 r0 = androidx.appcompat.widget.i2.v(r7, r8, r0, r9, r1)
            androidx.appcompat.widget.e r2 = new androidx.appcompat.widget.e
            r2.<init>(r6)
            r6.f1451a = r2
            if (r11 == 0) goto L_0x0029
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>((android.content.Context) r7, (android.content.res.Resources.Theme) r11)
            r6.f1452b = r2
            goto L_0x003b
        L_0x0029:
            int r11 = c0.j.K2
            int r11 = r0.n(r11, r1)
            if (r11 == 0) goto L_0x0039
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>((android.content.Context) r7, (int) r11)
            r6.f1452b = r2
            goto L_0x003b
        L_0x0039:
            r6.f1452b = r7
        L_0x003b:
            r11 = -1
            r2 = 0
            if (r10 != r11) goto L_0x006b
            int[] r11 = f1450i     // Catch:{ Exception -> 0x0057, all -> 0x0055 }
            android.content.res.TypedArray r11 = r7.obtainStyledAttributes(r8, r11, r9, r1)     // Catch:{ Exception -> 0x0057, all -> 0x0055 }
            boolean r3 = r11.hasValue(r1)     // Catch:{ Exception -> 0x0053 }
            if (r3 == 0) goto L_0x004f
            int r10 = r11.getInt(r1, r1)     // Catch:{ Exception -> 0x0053 }
        L_0x004f:
            r11.recycle()
            goto L_0x006b
        L_0x0053:
            r3 = move-exception
            goto L_0x0059
        L_0x0055:
            r7 = move-exception
            goto L_0x0065
        L_0x0057:
            r3 = move-exception
            r11 = r2
        L_0x0059:
            java.lang.String r4 = "AppCompatSpinner"
            java.lang.String r5 = "Could not read android:spinnerMode"
            android.util.Log.i(r4, r5, r3)     // Catch:{ all -> 0x0063 }
            if (r11 == 0) goto L_0x006b
            goto L_0x004f
        L_0x0063:
            r7 = move-exception
            r2 = r11
        L_0x0065:
            if (r2 == 0) goto L_0x006a
            r2.recycle()
        L_0x006a:
            throw r7
        L_0x006b:
            r11 = 1
            if (r10 == 0) goto L_0x00a8
            if (r10 == r11) goto L_0x0071
            goto L_0x00b8
        L_0x0071:
            androidx.appcompat.widget.r0$h r10 = new androidx.appcompat.widget.r0$h
            android.content.Context r3 = r6.f1452b
            r10.<init>(r3, r8, r9)
            android.content.Context r3 = r6.f1452b
            int[] r4 = c0.j.F2
            androidx.appcompat.widget.i2 r1 = androidx.appcompat.widget.i2.v(r3, r8, r4, r9, r1)
            int r3 = c0.j.J2
            r4 = -2
            int r3 = r1.m(r3, r4)
            r6.f1457g = r3
            int r3 = c0.j.H2
            android.graphics.drawable.Drawable r3 = r1.g(r3)
            r10.setBackgroundDrawable(r3)
            int r3 = c0.j.I2
            java.lang.String r3 = r0.o(r3)
            r10.g(r3)
            r1.w()
            r6.f1456f = r10
            androidx.appcompat.widget.r0$a r1 = new androidx.appcompat.widget.r0$a
            r1.<init>(r6, r10)
            r6.f1453c = r1
            goto L_0x00b8
        L_0x00a8:
            androidx.appcompat.widget.r0$f r10 = new androidx.appcompat.widget.r0$f
            r10.<init>()
            r6.f1456f = r10
            int r1 = c0.j.I2
            java.lang.String r1 = r0.o(r1)
            r10.g(r1)
        L_0x00b8:
            int r10 = c0.j.G2
            java.lang.CharSequence[] r10 = r0.q(r10)
            if (r10 == 0) goto L_0x00d0
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r7, r3, r10)
            int r7 = c0.g.f8330t
            r1.setDropDownViewResource(r7)
            r6.setAdapter((android.widget.SpinnerAdapter) r1)
        L_0x00d0:
            r0.w()
            r6.f1455e = r11
            android.widget.SpinnerAdapter r7 = r6.f1454d
            if (r7 == 0) goto L_0x00de
            r6.setAdapter((android.widget.SpinnerAdapter) r7)
            r6.f1454d = r2
        L_0x00de:
            androidx.appcompat.widget.e r7 = r6.f1451a
            r7.e(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.r0.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
