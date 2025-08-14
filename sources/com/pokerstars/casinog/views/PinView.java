package com.pokerstars.casinog.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.j1;
import ld.k1;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.i2;
import ze.d0;
import ze.e0;
import ze.f0;
import ze.g0;

public class PinView extends ConstraintLayout {
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final a f30616v = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final ArrayList<View> f30617l;

    /* renamed from: m  reason: collision with root package name */
    private EditText f30618m;

    /* renamed from: n  reason: collision with root package name */
    private a.C0475a f30619n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f30620o;

    /* renamed from: p  reason: collision with root package name */
    private AppCompatImageView f30621p;

    /* renamed from: q  reason: collision with root package name */
    private ColorStateList f30622q;

    /* renamed from: r  reason: collision with root package name */
    private ViewGroup f30623r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public MfLottieAnimationView f30624s;

    /* renamed from: t  reason: collision with root package name */
    private Integer f30625t;

    /* renamed from: u  reason: collision with root package name */
    private final long f30626u;

    public static final class a {

        /* renamed from: com.pokerstars.casinog.views.PinView$a$a  reason: collision with other inner class name */
        public interface C0475a {
            void a(@NotNull CharSequence charSequence);

            void b();
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final class b implements TextWatcher {
        public b() {
        }

        public void afterTextChanged(@NotNull Editable editable) {
        }

        public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
            a.C0475a listener;
            PinView.x(PinView.this, charSequence.length(), false, 2, (Object) null);
            PinView.this.setTextForDigits(charSequence);
            if (i12 == 1 && (listener = PinView.this.getListener()) != null) {
                listener.a(charSequence);
            }
        }
    }

    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PinView f30628a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f30629b;

        c(PinView pinView, Function0<Unit> function0) {
            this.f30628a = pinView;
            this.f30629b = function0;
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            MfLottieAnimationView h10 = this.f30628a.f30624s;
            if (h10 != null) {
                h10.setVisibility(0);
            }
            MfLottieAnimationView h11 = this.f30628a.f30624s;
            if (h11 != null) {
                h11.B(0, 50);
            }
            MfLottieAnimationView h12 = this.f30628a.f30624s;
            if (h12 != null) {
                h12.setRepeatCount(-1);
            }
            MfLottieAnimationView h13 = this.f30628a.f30624s;
            if (h13 != null) {
                h13.w();
            }
            this.f30629b.invoke();
        }
    }

    public static final class d extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f30630a;

        d(Function0<Unit> function0) {
            this.f30630a = function0;
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            this.f30630a.invoke();
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f30631l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ int f30632m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(int i10, int i11) {
            super(0);
            this.f30631l = i10;
            this.f30632m = i11;
        }

        @NotNull
        public final String invoke() {
            int i10 = this.f30631l;
            int i11 = this.f30632m;
            return "Reduced digit size (" + i10 + ", " + i11 + ")";
        }
    }

    public PinView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PinView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void A(View view, boolean z10, boolean z11, boolean z12) {
        int i10;
        ColorStateList colorStateList;
        Drawable drawable = androidx.core.content.a.getDrawable(view.getContext(), q(z10, z11, z12));
        if ((drawable instanceof GradientDrawable) && (colorStateList = this.f30622q) != null) {
            ((GradientDrawable) drawable).setColor(colorStateList);
        }
        EditText p10 = p(view);
        if (p10 != null) {
            Context context = p10.getContext();
            if (z12) {
                i10 = j1.default_dialog_text_color;
            } else {
                i10 = j1.pinCompleteUnfocused;
            }
            p10.setTextColor(androidx.core.content.a.getColor(context, i10));
        }
        view.setBackground(drawable);
    }

    static /* synthetic */ void B(PinView pinView, View view, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            if ((i10 & 8) != 0) {
                z12 = true;
            }
            pinView.A(view, z10, z11, z12);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPinBackgroundVisible");
    }

    /* access modifiers changed from: private */
    public static final void E(PinView pinView, View view) {
        x(pinView, pinView.getPin().length(), false, 2, (Object) null);
        pinView.t(0);
    }

    /* access modifiers changed from: private */
    public static final boolean F(PinView pinView, TextView textView, int i10, KeyEvent keyEvent) {
        a.C0475a aVar;
        boolean z10 = i10 == 6;
        if (z10 && (aVar = pinView.f30619n) != null) {
            aVar.b();
        }
        return z10;
    }

    private final void G() {
        AppCompatImageView appCompatImageView = this.f30621p;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new e0(this));
            d.h(appCompatImageView, y7.f("pin-popup-pinVisibility"));
        }
    }

    /* access modifiers changed from: private */
    public static final void H(PinView pinView, View view) {
        pinView.f30620o = !pinView.f30620o;
        pinView.C();
    }

    private final void k() {
        Iterator<View> it = this.f30617l.iterator();
        while (it.hasNext()) {
            View next = it.next();
            ViewGroup viewGroup = this.f30623r;
            if (viewGroup != null) {
                viewGroup.removeView(next);
            }
        }
        this.f30617l.clear();
    }

    private final View m() {
        View inflate = LayoutInflater.from(getContext()).inflate(o1.pin_digit_layout, this.f30623r, false);
        j(p(inflate), "pin-popup-pinLabel");
        B(this, inflate, false, false, false, 12, (Object) null);
        return inflate;
    }

    private final EditText p(View view) {
        return (EditText) view.findViewById(m1.pin_digit_edit_text);
    }

    private final int q(boolean z10, boolean z11, boolean z12) {
        if (z10) {
            if (z12) {
                return k1.pin_rounded_corner_stroke_active;
            }
            return k1.pin_rounded_corner_stroke_unfocus_complete;
        } else if (!z11) {
            return k1.pin_rounded_corner_stroke_inactive;
        } else {
            if (z12) {
                return k1.pin_rounded_corner_stroke_complete;
            }
            return k1.pin_rounded_corner_stroke_unfocus_complete;
        }
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void s() {
        /*
            r13 = this;
            java.util.ArrayList<android.view.View> r0 = r13.f30617l
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x00ca
            r8 = 0
            r13.measure(r8, r8)
            android.content.Context r0 = r13.getContext()
            android.graphics.Point r0 = we.g0.t(r0)
            int r0 = r0.x
            int r1 = r13.getPaddingLeft()
            int r0 = r0 - r1
            int r1 = r13.getPaddingRight()
            int r0 = r0 - r1
            android.content.Context r1 = r13.getContext()
            r2 = 1112014848(0x42480000, float:50.0)
            int r1 = we.g0.e(r1, r2)
            int r1 = r1 * 2
            java.util.ArrayList<android.view.View> r2 = r13.f30617l
            int r2 = r2.size()
            int r3 = r13.getMeasuredWidth()
            if (r0 >= r3) goto L_0x00ca
            java.util.ArrayList<android.view.View> r3 = r13.f30617l
            java.lang.Object r3 = r3.get(r8)
            android.view.View r3 = (android.view.View) r3
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            boolean r5 = r4 instanceof android.view.ViewGroup.MarginLayoutParams
            r6 = 0
            if (r5 == 0) goto L_0x004e
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            goto L_0x004f
        L_0x004e:
            r4 = r6
        L_0x004f:
            if (r4 == 0) goto L_0x0054
            int r4 = r4.leftMargin
            goto L_0x0055
        L_0x0054:
            r4 = 0
        L_0x0055:
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r5 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L_0x0060
            r6 = r3
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
        L_0x0060:
            if (r6 == 0) goto L_0x0065
            int r3 = r6.rightMargin
            goto L_0x0066
        L_0x0065:
            r3 = 0
        L_0x0066:
            int r4 = r4 + r3
            java.util.ArrayList<android.view.View> r3 = r13.f30617l
            int r3 = r3.size()
            int r4 = r4 * r3
            int r0 = r0 - r1
            int r0 = r0 - r4
            int r9 = r0 / r2
            float r10 = (float) r9
            r0 = 0
            float r0 = r0 + r10
            android.content.Context r1 = r13.getContext()
            r2 = 1109393408(0x42200000, float:40.0)
            int r1 = we.g0.e(r1, r2)
            float r1 = (float) r1
            float r0 = r0 / r1
            r1 = 1063675494(0x3f666666, float:0.9)
            float r11 = r0 * r1
            java.util.ArrayList<android.view.View> r0 = r13.f30617l
            java.util.Iterator r12 = r0.iterator()
        L_0x008d:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x00ca
            java.lang.Object r0 = r12.next()
            android.view.View r0 = (android.view.View) r0
            r1 = 1067030938(0x3f99999a, float:1.2)
            float r1 = r1 * r10
            int r1 = (int) r1
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            r2.width = r9
            r2.height = r1
            r0.setLayoutParams(r2)
            android.widget.EditText r0 = r13.p(r0)
            if (r0 == 0) goto L_0x00b9
            float r2 = r0.getTextSize()
            float r2 = r2 * r11
            r0.setTextSize(r8, r2)
        L_0x00b9:
            com.pokerstars.mf.a3 r0 = com.pokerstars.mf.a3.f30956a
            r2 = 0
            r3 = 0
            r4 = 0
            com.pokerstars.casinog.views.PinView$e r5 = new com.pokerstars.casinog.views.PinView$e
            r5.<init>(r9, r1)
            r6 = 7
            r7 = 0
            r1 = r13
            com.pokerstars.mf.a3.f(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x008d
        L_0x00ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.PinView.s():void");
    }

    /* access modifiers changed from: private */
    public final void setTextForDigits(CharSequence charSequence) {
        String str;
        int size = this.f30617l.size();
        for (int i10 = 0; i10 < size; i10++) {
            EditText p10 = p(this.f30617l.get(i10));
            if (p10 != null) {
                if (charSequence.length() > i10) {
                    str = String.valueOf(charSequence.charAt(i10));
                } else {
                    str = "";
                }
                p10.setText(str);
            }
        }
    }

    private final void setupDigits(int i10) {
        k();
        int i11 = 1;
        if (1 <= i10) {
            while (true) {
                View m10 = m();
                ViewGroup viewGroup = this.f30623r;
                if (viewGroup != null) {
                    viewGroup.addView(m10);
                }
                this.f30617l.add(m10);
                m10.setOnClickListener(new d0(this));
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        s();
    }

    private final void setupHiddenEditText(int i10) {
        EditText editText = this.f30618m;
        if (editText != null) {
            editText.setFilters((InputFilter[]) l.p(editText.getFilters(), new InputFilter.LengthFilter(i10)));
            editText.setOnEditorActionListener(new f0(this));
            editText.addTextChangedListener(new b());
            setFocus(false);
        }
    }

    public static /* synthetic */ void u(PinView pinView, long j10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                j10 = 600;
            }
            pinView.t(j10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestKeyboard");
    }

    /* access modifiers changed from: private */
    public static final void v(PinView pinView) {
        EditText editText = pinView.f30618m;
        if (editText != null) {
            pinView.setFocus(true);
            i2.f28687a.t(editText);
            x(pinView, editText.length(), false, 2, (Object) null);
        }
    }

    private final void w(int i10, boolean z10) {
        boolean z11;
        Integer num = this.f30625t;
        if ((num == null || num.intValue() != i10) && this.f30617l.size() > 0) {
            this.f30625t = Integer.valueOf(i10);
            int size = this.f30617l.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = this.f30617l.get(i11);
                boolean z12 = true;
                if (i11 == i10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i10 <= i11) {
                    z12 = false;
                }
                A(view, z11, z12, z10);
            }
            if (i10 == this.f30617l.size() && this.f30617l.size() > 0) {
                B(this, (View) z.t0(this.f30617l), true, z10, false, 8, (Object) null);
            }
        }
    }

    static /* synthetic */ void x(PinView pinView, int i10, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 2) != 0) {
                z10 = true;
            }
            pinView.w(i10, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDigitsBackground");
    }

    private final void y() {
        JsonObject L = w1.L(y7.e().h("pin-popup-pinLabel"));
        if (L.has("drawableBackground")) {
            this.f30622q = new ColorStateList(new int[][]{new int[0]}, new int[]{d.f30691a.c0(L.get("drawableBackground"))});
        }
    }

    public final void C() {
        int i10;
        int i11;
        AppCompatImageView appCompatImageView = this.f30621p;
        if (appCompatImageView != null) {
            if (this.f30620o) {
                i11 = k1.ic_hide;
            } else {
                i11 = k1.ic_show;
            }
            appCompatImageView.setImageResource(i11);
        }
        Iterator<View> it = this.f30617l.iterator();
        while (it.hasNext()) {
            EditText p10 = p(it.next());
            if (p10 != null) {
                Typeface typeface = p10.getTypeface();
                if (this.f30620o) {
                    i10 = 8192;
                } else {
                    i10 = 16;
                }
                p10.setInputType(i10 | 2);
                p10.setTypeface(typeface);
            }
        }
    }

    public final void D() {
        if (w1.I(w1.L(y7.e().h("pin-popup-pinLabel")).get("eyeAlign"), false)) {
            androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
            dVar.n(this);
            int i10 = m1.pin_visibility_button;
            dVar.l(i10, 7);
            int i11 = m1.stars_pin_digits_container;
            dVar.l(i11, 7);
            dVar.r(i10, 6, i11, 7, 4);
            dVar.q(i10, 7, getId(), 7);
            dVar.i(this);
        }
    }

    public final void I(boolean z10) {
        this.f30620o = z10;
        C();
    }

    @NotNull
    public final ArrayList<View> getDigits() {
        return this.f30617l;
    }

    public final a.C0475a getListener() {
        return this.f30619n;
    }

    @NotNull
    public final String getPin() {
        EditText editText = this.f30618m;
        return editText != null ? editText.getText().toString() : "";
    }

    public final EditText getPinHiddenInputView() {
        return this.f30618m;
    }

    public final AppCompatImageView getPinVisibilityButtonView() {
        return this.f30621p;
    }

    public final boolean getPinVisible() {
        return this.f30620o;
    }

    public final void j(View view, @NotNull String str) {
        d.h(view, w1.L(y7.e().h(str)));
    }

    public final void l(@NotNull Function0<Unit> function0) {
        ViewPropertyAnimator animate;
        AppCompatImageView appCompatImageView = this.f30621p;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        ViewGroup viewGroup = this.f30623r;
        if (viewGroup != null && (animate = viewGroup.animate()) != null) {
            animate.setListener(new c(this, function0));
            animate.setDuration(this.f30626u);
            animate.scaleX(0.0f);
        }
    }

    public final void n(@NotNull Function0<Unit> function0) {
        MfLottieAnimationView mfLottieAnimationView = this.f30624s;
        if (mfLottieAnimationView != null) {
            mfLottieAnimationView.B(60, 99);
        }
        MfLottieAnimationView mfLottieAnimationView2 = this.f30624s;
        if (mfLottieAnimationView2 != null) {
            mfLottieAnimationView2.setRepeatCount(1);
        }
        MfLottieAnimationView mfLottieAnimationView3 = this.f30624s;
        if (mfLottieAnimationView3 != null) {
            mfLottieAnimationView3.i(new d(function0));
        }
        MfLottieAnimationView mfLottieAnimationView4 = this.f30624s;
        if (mfLottieAnimationView4 != null) {
            mfLottieAnimationView4.setSpeed(0.7f);
        }
        MfLottieAnimationView mfLottieAnimationView5 = this.f30624s;
        if (mfLottieAnimationView5 != null) {
            mfLottieAnimationView5.w();
        }
    }

    public final void o() {
        ViewPropertyAnimator animate;
        MfLottieAnimationView mfLottieAnimationView = this.f30624s;
        if (mfLottieAnimationView != null) {
            mfLottieAnimationView.v();
        }
        MfLottieAnimationView mfLottieAnimationView2 = this.f30624s;
        if (mfLottieAnimationView2 != null) {
            mfLottieAnimationView2.setVisibility(8);
        }
        ViewGroup viewGroup = this.f30623r;
        if (!(viewGroup == null || (animate = viewGroup.animate()) == null)) {
            animate.setListener((Animator.AnimatorListener) null);
            animate.setDuration(this.f30626u);
            animate.scaleX(1.0f);
        }
        AppCompatImageView appCompatImageView = this.f30621p;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
    }

    public final void r() {
        w(getPin().length() - 1, false);
    }

    public final void setFocus(boolean z10) {
        EditText editText = this.f30618m;
        if (editText != null) {
            editText.setFocusable(true);
            editText.setFocusableInTouchMode(true);
            if (z10) {
                editText.requestFocus();
            }
        }
    }

    public final void setListener(a.C0475a aVar) {
        this.f30619n = aVar;
    }

    public final void setPinHiddenInputView(EditText editText) {
        this.f30618m = editText;
    }

    public final void setPinVisibilityButtonHorizontalBias(float f10) {
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.n(this);
        dVar.M(m1.pin_visibility_button, f10);
        dVar.i(this);
    }

    public final void setPinVisibilityButtonView(AppCompatImageView appCompatImageView) {
        this.f30621p = appCompatImageView;
    }

    public final void setPinVisible(boolean z10) {
        this.f30620o = z10;
    }

    public final void setupViews(int i10) {
        this.f30623r = (ViewGroup) findViewById(m1.stars_pin_digits_container);
        this.f30621p = (AppCompatImageView) findViewById(m1.pin_visibility_button);
        this.f30618m = (EditText) findViewById(m1.pin_hidden_input);
        this.f30624s = (MfLottieAnimationView) findViewById(m1.progress_animation);
        setupDigits(i10);
        setupHiddenEditText(i10);
        G();
        C();
        y();
        D();
    }

    public final void t(long j10) {
        ld.f0.M.postDelayed(new g0(this), j10);
    }

    public final Unit z(@NotNull String str) {
        EditText editText = this.f30618m;
        if (editText == null) {
            return null;
        }
        editText.setText(str);
        return Unit.f39065a;
    }

    public PinView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30617l = new ArrayList<>();
        this.f30626u = (long) (MfLobbyService.n1().Y2() * ((float) 1000));
    }
}
