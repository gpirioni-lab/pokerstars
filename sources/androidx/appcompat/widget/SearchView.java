package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.n0;
import com.google.android.gms.actions.SearchIntents;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.PendingIntentCompat;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* renamed from: l0  reason: collision with root package name */
    static final o f1101l0 = (Build.VERSION.SDK_INT < 29 ? new o() : null);
    private boolean A;
    private boolean B;
    x1.a C;
    private boolean D;
    private CharSequence E;
    private boolean F;
    private boolean G;
    private int H;
    private boolean I;
    private CharSequence K;
    private CharSequence L;
    private boolean O;
    private int P;
    SearchableInfo Q;
    private Bundle R;
    private final Runnable S;
    private Runnable T;

    /* renamed from: a  reason: collision with root package name */
    final SearchAutoComplete f1102a;

    /* renamed from: a0  reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f1103a0;

    /* renamed from: b  reason: collision with root package name */
    private final View f1104b;

    /* renamed from: c  reason: collision with root package name */
    private final View f1105c;

    /* renamed from: d  reason: collision with root package name */
    private final View f1106d;

    /* renamed from: e  reason: collision with root package name */
    final ImageView f1107e;

    /* renamed from: f  reason: collision with root package name */
    final ImageView f1108f;

    /* renamed from: f0  reason: collision with root package name */
    private final View.OnClickListener f1109f0;

    /* renamed from: g  reason: collision with root package name */
    final ImageView f1110g;

    /* renamed from: g0  reason: collision with root package name */
    View.OnKeyListener f1111g0;

    /* renamed from: h  reason: collision with root package name */
    final ImageView f1112h;

    /* renamed from: h0  reason: collision with root package name */
    private final TextView.OnEditorActionListener f1113h0;

    /* renamed from: i  reason: collision with root package name */
    private final View f1114i;

    /* renamed from: i0  reason: collision with root package name */
    private final AdapterView.OnItemClickListener f1115i0;

    /* renamed from: j  reason: collision with root package name */
    private q f1116j;

    /* renamed from: j0  reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f1117j0;

    /* renamed from: k  reason: collision with root package name */
    private Rect f1118k;

    /* renamed from: k0  reason: collision with root package name */
    private TextWatcher f1119k0;

    /* renamed from: l  reason: collision with root package name */
    private Rect f1120l;

    /* renamed from: m  reason: collision with root package name */
    private int[] f1121m;

    /* renamed from: n  reason: collision with root package name */
    private int[] f1122n;

    /* renamed from: o  reason: collision with root package name */
    private final ImageView f1123o;

    /* renamed from: p  reason: collision with root package name */
    private final Drawable f1124p;

    /* renamed from: q  reason: collision with root package name */
    private final int f1125q;

    /* renamed from: r  reason: collision with root package name */
    private final int f1126r;

    /* renamed from: s  reason: collision with root package name */
    private final Intent f1127s;

    /* renamed from: t  reason: collision with root package name */
    private final Intent f1128t;

    /* renamed from: u  reason: collision with root package name */
    private final CharSequence f1129u;

    /* renamed from: v  reason: collision with root package name */
    private m f1130v;

    /* renamed from: w  reason: collision with root package name */
    private l f1131w;

    /* renamed from: x  reason: collision with root package name */
    View.OnFocusChangeListener f1132x;

    /* renamed from: y  reason: collision with root package name */
    private n f1133y;

    /* renamed from: z  reason: collision with root package name */
    private View.OnClickListener f1134z;

    public static class SearchAutoComplete extends d {

        /* renamed from: a  reason: collision with root package name */
        private int f1135a;

        /* renamed from: b  reason: collision with root package name */
        private SearchView f1136b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f1137c;

        /* renamed from: d  reason: collision with root package name */
        final Runnable f1138d;

        class a implements Runnable {
            a() {
            }

            public void run() {
                SearchAutoComplete.this.c();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, c0.a.f8224p);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 >= 600) {
                return 192;
            }
            if (i10 < 640 || i11 < 480) {
                return 160;
            }
            return 192;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                k.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            SearchView.f1101l0.c(this);
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (this.f1137c) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1137c = false;
            }
        }

        public boolean enoughToFilter() {
            return this.f1135a <= 0 || super.enoughToFilter();
        }

        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1137c) {
                removeCallbacks(this.f1138d);
                post(this.f1138d);
            }
            return onCreateInputConnection;
        }

        /* access modifiers changed from: protected */
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, (float) getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        /* access modifiers changed from: protected */
        public void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f1136b.z();
        }

        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1136b.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f1136b.hasFocus() && getVisibility() == 0) {
                this.f1137c = true;
                if (SearchView.m(getContext())) {
                    a();
                }
            }
        }

        public void performCompletion() {
        }

        /* access modifiers changed from: protected */
        public void replaceText(CharSequence charSequence) {
        }

        /* access modifiers changed from: package-private */
        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f1137c = false;
                removeCallbacks(this.f1138d);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f1137c = false;
                removeCallbacks(this.f1138d);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f1137c = true;
            }
        }

        /* access modifiers changed from: package-private */
        public void setSearchView(SearchView searchView) {
            this.f1136b = searchView;
        }

        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f1135a = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f1138d = new a();
            this.f1135a = getThreshold();
        }
    }

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.y(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            SearchView.this.F();
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            x1.a aVar = SearchView.this.C;
            if (aVar instanceof c2) {
                aVar.a((Cursor) null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1132x;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.b();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1107e) {
                searchView.v();
            } else if (view == searchView.f1110g) {
                searchView.r();
            } else if (view == searchView.f1108f) {
                searchView.w();
            } else if (view == searchView.f1112h) {
                searchView.A();
            } else if (view == searchView.f1102a) {
                searchView.h();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.Q == null) {
                return false;
            }
            if (searchView.f1102a.isPopupShowing() && SearchView.this.f1102a.getListSelection() != -1) {
                return SearchView.this.x(view, i10, keyEvent);
            }
            if (SearchView.this.f1102a.b() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.p(0, (String) null, searchView2.f1102a.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.w();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.s(i10, 0, (String) null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.t(i10);
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @RequiresApi
    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
        boolean onClose();
    }

    public interface m {
        boolean a(String str);

        boolean b(String str);
    }

    public interface n {
        boolean a(int i10);

        boolean b(int i10);
    }

    private static class o {

        /* renamed from: a  reason: collision with root package name */
        private Method f1150a = null;

        /* renamed from: b  reason: collision with root package name */
        private Method f1151b = null;

        /* renamed from: c  reason: collision with root package name */
        private Method f1152c = null;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        o() {
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1150a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1151b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            Class<AutoCompleteTextView> cls = AutoCompleteTextView.class;
            try {
                Method method = cls.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});
                this.f1152c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* access modifiers changed from: package-private */
        public void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1151b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1150a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1152c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                }
            }
        }
    }

    static class p extends androidx.customview.view.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        boolean f1153a;

        class a implements Parcelable.ClassLoaderCreator<p> {
            a() {
            }

            /* renamed from: a */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            /* renamed from: c */
            public p[] newArray(int i10) {
                return new p[i10];
            }
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1153a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f1153a));
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1153a = ((Boolean) parcel.readValue((ClassLoader) null)).booleanValue();
        }
    }

    private static class q extends TouchDelegate {

        /* renamed from: a  reason: collision with root package name */
        private final View f1154a;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f1155b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        private final Rect f1156c = new Rect();

        /* renamed from: d  reason: collision with root package name */
        private final Rect f1157d = new Rect();

        /* renamed from: e  reason: collision with root package name */
        private final int f1158e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f1159f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1158e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            a(rect, rect2);
            this.f1154a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1155b.set(rect);
            this.f1157d.set(rect);
            Rect rect3 = this.f1157d;
            int i10 = this.f1158e;
            rect3.inset(-i10, -i10);
            this.f1156c.set(rect2);
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0041  */
        /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTouchEvent(android.view.MotionEvent r8) {
            /*
                r7 = this;
                float r0 = r8.getX()
                int r0 = (int) r0
                float r1 = r8.getY()
                int r1 = (int) r1
                int r2 = r8.getAction()
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L_0x0032
                if (r2 == r4) goto L_0x0020
                if (r2 == r3) goto L_0x0020
                r6 = 3
                if (r2 == r6) goto L_0x001b
                goto L_0x003d
            L_0x001b:
                boolean r2 = r7.f1159f
                r7.f1159f = r5
                goto L_0x002f
            L_0x0020:
                boolean r2 = r7.f1159f
                if (r2 == 0) goto L_0x002f
                android.graphics.Rect r6 = r7.f1157d
                boolean r6 = r6.contains(r0, r1)
                if (r6 != 0) goto L_0x002f
                r4 = r2
                r2 = 0
                goto L_0x003f
            L_0x002f:
                r4 = r2
            L_0x0030:
                r2 = 1
                goto L_0x003f
            L_0x0032:
                android.graphics.Rect r2 = r7.f1155b
                boolean r2 = r2.contains(r0, r1)
                if (r2 == 0) goto L_0x003d
                r7.f1159f = r4
                goto L_0x0030
            L_0x003d:
                r2 = 1
                r4 = 0
            L_0x003f:
                if (r4 == 0) goto L_0x0072
                if (r2 == 0) goto L_0x005f
                android.graphics.Rect r2 = r7.f1156c
                boolean r2 = r2.contains(r0, r1)
                if (r2 != 0) goto L_0x005f
                android.view.View r0 = r7.f1154a
                int r0 = r0.getWidth()
                int r0 = r0 / r3
                float r0 = (float) r0
                android.view.View r1 = r7.f1154a
                int r1 = r1.getHeight()
                int r1 = r1 / r3
                float r1 = (float) r1
                r8.setLocation(r0, r1)
                goto L_0x006c
            L_0x005f:
                android.graphics.Rect r2 = r7.f1156c
                int r3 = r2.left
                int r0 = r0 - r3
                float r0 = (float) r0
                int r2 = r2.top
                int r1 = r1 - r2
                float r1 = (float) r1
                r8.setLocation(r0, r1)
            L_0x006c:
                android.view.View r0 = r7.f1154a
                boolean r5 = r0.dispatchTouchEvent(r8)
            L_0x0072:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.q.onTouchEvent(android.view.MotionEvent):boolean");
        }
    }

    public SearchView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    private void B() {
        post(this.S);
    }

    private void C(int i10) {
        Editable text = this.f1102a.getText();
        Cursor c10 = this.C.c();
        if (c10 != null) {
            if (c10.moveToPosition(i10)) {
                CharSequence convertToString = this.C.convertToString(c10);
                if (convertToString != null) {
                    setQuery(convertToString);
                } else {
                    setQuery(text);
                }
            } else {
                setQuery(text);
            }
        }
    }

    private void E() {
        int[] iArr;
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f1102a.getText());
        int i10 = 0;
        if (!z11 && (!this.A || this.O)) {
            z10 = false;
        }
        ImageView imageView = this.f1110g;
        if (!z10) {
            i10 = 8;
        }
        imageView.setVisibility(i10);
        Drawable drawable = this.f1110g.getDrawable();
        if (drawable != null) {
            if (z11) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    private void G() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1102a;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(j(queryHint));
    }

    private void H() {
        this.f1102a.setThreshold(this.Q.getSuggestThreshold());
        this.f1102a.setImeOptions(this.Q.getImeOptions());
        int inputType = this.Q.getInputType();
        int i10 = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.Q.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.f1102a.setInputType(inputType);
        x1.a aVar = this.C;
        if (aVar != null) {
            aVar.a((Cursor) null);
        }
        if (this.Q.getSuggestAuthority() != null) {
            c2 c2Var = new c2(getContext(), this, this.Q, this.f1103a0);
            this.C = c2Var;
            this.f1102a.setAdapter(c2Var);
            c2 c2Var2 = (c2) this.C;
            if (this.F) {
                i10 = 2;
            }
            c2Var2.w(i10);
        }
    }

    private void I() {
        int i10;
        if (!n() || !(this.f1108f.getVisibility() == 0 || this.f1112h.getVisibility() == 0)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        this.f1106d.setVisibility(i10);
    }

    private void J(boolean z10) {
        int i10;
        if (!this.D || !n() || !hasFocus() || (!z10 && this.I)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        this.f1108f.setVisibility(i10);
    }

    private void K(boolean z10) {
        int i10;
        int i11;
        this.B = z10;
        int i12 = 0;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        boolean z11 = !TextUtils.isEmpty(this.f1102a.getText());
        this.f1107e.setVisibility(i10);
        J(z11);
        View view = this.f1104b;
        if (z10) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        view.setVisibility(i11);
        if (this.f1123o.getDrawable() == null || this.A) {
            i12 = 8;
        }
        this.f1123o.setVisibility(i12);
        E();
        L(!z11);
        I();
    }

    private void L(boolean z10) {
        int i10 = 8;
        if (this.I && !l() && z10) {
            this.f1108f.setVisibility(8);
            i10 = 0;
        }
        this.f1112h.setVisibility(i10);
    }

    private Intent c(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.L);
        if (str3 != null) {
            intent.putExtra(SearchIntents.EXTRA_QUERY, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.R;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.Q.getSearchActivity());
        return intent;
    }

    private Intent d(Cursor cursor, int i10, String str) {
        int i11;
        Uri uri;
        String n10;
        try {
            String n11 = c2.n(cursor, "suggest_intent_action");
            if (n11 == null) {
                n11 = this.Q.getSuggestIntentAction();
            }
            if (n11 == null) {
                n11 = "android.intent.action.SEARCH";
            }
            String str2 = n11;
            String n12 = c2.n(cursor, "suggest_intent_data");
            if (n12 == null) {
                n12 = this.Q.getSuggestIntentData();
            }
            if (!(n12 == null || (n10 = c2.n(cursor, "suggest_intent_data_id")) == null)) {
                n12 = n12 + "/" + Uri.encode(n10);
            }
            if (n12 == null) {
                uri = null;
            } else {
                uri = Uri.parse(n12);
            }
            return c(str2, uri, c2.n(cursor, "suggest_intent_extra_data"), c2.n(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                i11 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i11 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i11 + " returned exception.", e10);
            return null;
        }
    }

    private Intent e(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.R;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        int i10 = 1;
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i10 = searchableInfo.getVoiceMaxResults();
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i10);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent f(Intent intent, SearchableInfo searchableInfo) {
        String str;
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        if (searchActivity == null) {
            str = null;
        } else {
            str = searchActivity.flattenToShortString();
        }
        intent2.putExtra("calling_package", str);
        return intent2;
    }

    private void g() {
        this.f1102a.dismissDropDown();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(c0.d.f8250g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(c0.d.f8251h);
    }

    private void i(View view, Rect rect) {
        view.getLocationInWindow(this.f1121m);
        getLocationInWindow(this.f1122n);
        int[] iArr = this.f1121m;
        int i10 = iArr[1];
        int[] iArr2 = this.f1122n;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence j(CharSequence charSequence) {
        if (!this.A || this.f1124p == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f1102a.getTextSize()) * 1.25d);
        this.f1124p.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1124p), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean k() {
        SearchableInfo searchableInfo = this.Q;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = null;
        if (this.Q.getVoiceSearchLaunchWebSearch()) {
            intent = this.f1127s;
        } else if (this.Q.getVoiceSearchLaunchRecognizer()) {
            intent = this.f1128t;
        }
        if (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) {
            return false;
        }
        return true;
    }

    static boolean m(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean n() {
        return (this.D || this.I) && !l();
    }

    private void o(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e10) {
                Log.e("SearchView", "Failed launch activity: " + intent, e10);
            }
        }
    }

    private boolean q(int i10, int i11, String str) {
        Cursor c10 = this.C.c();
        if (c10 == null || !c10.moveToPosition(i10)) {
            return false;
        }
        o(d(c10, i11, str));
        return true;
    }

    private void setQuery(CharSequence charSequence) {
        int i10;
        this.f1102a.setText(charSequence);
        SearchAutoComplete searchAutoComplete = this.f1102a;
        if (TextUtils.isEmpty(charSequence)) {
            i10 = 0;
        } else {
            i10 = charSequence.length();
        }
        searchAutoComplete.setSelection(i10);
    }

    /* access modifiers changed from: package-private */
    public void A() {
        SearchableInfo searchableInfo = this.Q;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(f(this.f1127s, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(e(this.f1128t, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    public void D(CharSequence charSequence, boolean z10) {
        this.f1102a.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1102a;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.L = charSequence;
        }
        if (z10 && !TextUtils.isEmpty(charSequence)) {
            w();
        }
    }

    /* access modifiers changed from: package-private */
    public void F() {
        int[] iArr;
        if (this.f1102a.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.f1105c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1106d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* access modifiers changed from: package-private */
    public void b() {
        int i10;
        int i11;
        if (this.f1114i.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1105c.getPaddingLeft();
            Rect rect = new Rect();
            boolean b10 = u2.b(this);
            if (this.A) {
                i10 = resources.getDimensionPixelSize(c0.d.f8248e) + resources.getDimensionPixelSize(c0.d.f8249f);
            } else {
                i10 = 0;
            }
            this.f1102a.getDropDownBackground().getPadding(rect);
            if (b10) {
                i11 = -rect.left;
            } else {
                i11 = paddingLeft - (rect.left + i10);
            }
            this.f1102a.setDropDownHorizontalOffset(i11);
            this.f1102a.setDropDownWidth((((this.f1114i.getWidth() + rect.left) + rect.right) + i10) - paddingLeft);
        }
    }

    public void clearFocus() {
        this.G = true;
        super.clearFocus();
        this.f1102a.clearFocus();
        this.f1102a.setImeVisibility(false);
        this.G = false;
    }

    public int getImeOptions() {
        return this.f1102a.getImeOptions();
    }

    public int getInputType() {
        return this.f1102a.getInputType();
    }

    public int getMaxWidth() {
        return this.H;
    }

    public CharSequence getQuery() {
        return this.f1102a.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.E;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.Q;
        if (searchableInfo == null || searchableInfo.getHintId() == 0) {
            return this.f1129u;
        }
        return getContext().getText(this.Q.getHintId());
    }

    /* access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.f1126r;
    }

    /* access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.f1125q;
    }

    public x1.a getSuggestionsAdapter() {
        return this.C;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f1102a);
            return;
        }
        o oVar = f1101l0;
        oVar.b(this.f1102a);
        oVar.a(this.f1102a);
    }

    public boolean l() {
        return this.B;
    }

    public void onActionViewCollapsed() {
        D("", false);
        clearFocus();
        K(true);
        this.f1102a.setImeOptions(this.P);
        this.O = false;
    }

    public void onActionViewExpanded() {
        if (!this.O) {
            this.O = true;
            int imeOptions = this.f1102a.getImeOptions();
            this.P = imeOptions;
            this.f1102a.setImeOptions(imeOptions | PendingIntentCompat.FLAG_MUTABLE);
            this.f1102a.setText("");
            setIconified(false);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        removeCallbacks(this.S);
        post(this.T);
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            i(this.f1102a, this.f1118k);
            Rect rect = this.f1120l;
            Rect rect2 = this.f1118k;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            q qVar = this.f1116j;
            if (qVar == null) {
                q qVar2 = new q(this.f1120l, this.f1118k, this.f1102a);
                this.f1116j = qVar2;
                setTouchDelegate(qVar2);
                return;
            }
            qVar.a(this.f1120l, this.f1118k);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        if (l()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.H;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.H;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.H) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.getSuperState());
        K(pVar.f1153a);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f1153a = l();
        return pVar;
    }

    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        B();
    }

    /* access modifiers changed from: package-private */
    public void p(int i10, String str, String str2) {
        getContext().startActivity(c("android.intent.action.SEARCH", (Uri) null, (String) null, str2, i10, str));
    }

    /* access modifiers changed from: package-private */
    public void r() {
        if (!TextUtils.isEmpty(this.f1102a.getText())) {
            this.f1102a.setText("");
            this.f1102a.requestFocus();
            this.f1102a.setImeVisibility(true);
        } else if (this.A) {
            l lVar = this.f1131w;
            if (lVar == null || !lVar.onClose()) {
                clearFocus();
                K(true);
            }
        }
    }

    public boolean requestFocus(int i10, Rect rect) {
        if (this.G || !isFocusable()) {
            return false;
        }
        if (l()) {
            return super.requestFocus(i10, rect);
        }
        boolean requestFocus = this.f1102a.requestFocus(i10, rect);
        if (requestFocus) {
            K(false);
        }
        return requestFocus;
    }

    /* access modifiers changed from: package-private */
    public boolean s(int i10, int i11, String str) {
        n nVar = this.f1133y;
        if (nVar != null && nVar.b(i10)) {
            return false;
        }
        q(i10, 0, (String) null);
        this.f1102a.setImeVisibility(false);
        g();
        return true;
    }

    public void setAppSearchData(Bundle bundle) {
        this.R = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            r();
        } else {
            v();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.A != z10) {
            this.A = z10;
            K(z10);
            G();
        }
    }

    public void setImeOptions(int i10) {
        this.f1102a.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f1102a.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.H = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.f1131w = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1132x = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f1130v = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1134z = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
        this.f1133y = nVar;
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.E = charSequence;
        G();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        int i10;
        this.F = z10;
        x1.a aVar = this.C;
        if (aVar instanceof c2) {
            c2 c2Var = (c2) aVar;
            if (z10) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            c2Var.w(i10);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.Q = searchableInfo;
        if (searchableInfo != null) {
            H();
            G();
        }
        boolean k10 = k();
        this.I = k10;
        if (k10) {
            this.f1102a.setPrivateImeOptions("nm");
        }
        K(l());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.D = z10;
        K(l());
    }

    public void setSuggestionsAdapter(x1.a aVar) {
        this.C = aVar;
        this.f1102a.setAdapter(aVar);
    }

    /* access modifiers changed from: package-private */
    public boolean t(int i10) {
        n nVar = this.f1133y;
        if (nVar != null && nVar.a(i10)) {
            return false;
        }
        C(i10);
        return true;
    }

    /* access modifiers changed from: protected */
    public void u(@Nullable CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* access modifiers changed from: package-private */
    public void v() {
        K(false);
        this.f1102a.requestFocus();
        this.f1102a.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1134z;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* access modifiers changed from: package-private */
    public void w() {
        Editable text = this.f1102a.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            m mVar = this.f1130v;
            if (mVar == null || !mVar.b(text.toString())) {
                if (this.Q != null) {
                    p(0, (String) null, text.toString());
                }
                this.f1102a.setImeVisibility(false);
                g();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean x(View view, int i10, KeyEvent keyEvent) {
        int i11;
        if (this.Q != null && this.C != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return s(this.f1102a.getListSelection(), 0, (String) null);
            }
            if (i10 == 21 || i10 == 22) {
                if (i10 == 21) {
                    i11 = 0;
                } else {
                    i11 = this.f1102a.length();
                }
                this.f1102a.setSelection(i11);
                this.f1102a.setListSelection(0);
                this.f1102a.clearListSelection();
                this.f1102a.a();
                return true;
            } else if (i10 == 19) {
                this.f1102a.getListSelection();
                return false;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void y(CharSequence charSequence) {
        Editable text = this.f1102a.getText();
        this.L = text;
        boolean z10 = !TextUtils.isEmpty(text);
        J(z10);
        L(!z10);
        E();
        I();
        if (this.f1130v != null && !TextUtils.equals(charSequence, this.K)) {
            this.f1130v.a(charSequence.toString());
        }
        this.K = charSequence.toString();
    }

    /* access modifiers changed from: package-private */
    public void z() {
        K(l());
        B();
        if (this.f1102a.hasFocus()) {
            h();
        }
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, c0.a.L);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1118k = new Rect();
        this.f1120l = new Rect();
        this.f1121m = new int[2];
        this.f1122n = new int[2];
        this.S = new b();
        this.T = new c();
        this.f1103a0 = new WeakHashMap<>();
        f fVar = new f();
        this.f1109f0 = fVar;
        this.f1111g0 = new g();
        h hVar = new h();
        this.f1113h0 = hVar;
        i iVar = new i();
        this.f1115i0 = iVar;
        j jVar = new j();
        this.f1117j0 = jVar;
        this.f1119k0 = new a();
        int[] iArr = c0.j.f8421n2;
        AttributeSet attributeSet2 = attributeSet;
        int i11 = i10;
        i2 v10 = i2.v(context, attributeSet2, iArr, i11, 0);
        n0.t0(this, context, iArr, attributeSet2, v10.r(), i11, 0);
        LayoutInflater.from(context).inflate(v10.n(c0.j.f8471x2, c0.g.f8328r), this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(c0.f.D);
        this.f1102a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1104b = findViewById(c0.f.f8310z);
        View findViewById = findViewById(c0.f.C);
        this.f1105c = findViewById;
        View findViewById2 = findViewById(c0.f.J);
        this.f1106d = findViewById2;
        ImageView imageView = (ImageView) findViewById(c0.f.f8308x);
        this.f1107e = imageView;
        ImageView imageView2 = (ImageView) findViewById(c0.f.A);
        this.f1108f = imageView2;
        ImageView imageView3 = (ImageView) findViewById(c0.f.f8309y);
        this.f1110g = imageView3;
        ImageView imageView4 = (ImageView) findViewById(c0.f.E);
        this.f1112h = imageView4;
        ImageView imageView5 = (ImageView) findViewById(c0.f.B);
        this.f1123o = imageView5;
        n0.z0(findViewById, v10.g(c0.j.f8476y2));
        n0.z0(findViewById2, v10.g(c0.j.C2));
        int i12 = c0.j.B2;
        imageView.setImageDrawable(v10.g(i12));
        imageView2.setImageDrawable(v10.g(c0.j.f8461v2));
        imageView3.setImageDrawable(v10.g(c0.j.f8446s2));
        imageView4.setImageDrawable(v10.g(c0.j.E2));
        imageView5.setImageDrawable(v10.g(i12));
        this.f1124p = v10.g(c0.j.A2);
        o2.a(imageView, getResources().getString(c0.h.f8344n));
        this.f1125q = v10.n(c0.j.D2, c0.g.f8327q);
        this.f1126r = v10.n(c0.j.f8451t2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f1119k0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f1111g0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(v10.a(c0.j.f8466w2, true));
        int f10 = v10.f(c0.j.f8431p2, -1);
        if (f10 != -1) {
            setMaxWidth(f10);
        }
        this.f1129u = v10.p(c0.j.f8456u2);
        this.E = v10.p(c0.j.f8481z2);
        int k10 = v10.k(c0.j.f8441r2, -1);
        if (k10 != -1) {
            setImeOptions(k10);
        }
        int k11 = v10.k(c0.j.f8436q2, -1);
        if (k11 != -1) {
            setInputType(k11);
        }
        setFocusable(v10.a(c0.j.f8426o2, true));
        v10.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1127s = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1128t = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f1114i = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        K(this.A);
        G();
    }
}
