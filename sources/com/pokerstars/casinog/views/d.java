package com.pokerstars.casinog.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.SizeType;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.squareup.picasso.d0;
import com.squareup.picasso.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.j;
import we.o0;
import we.p1;
import we.w;
import ze.p0;
import ze.q0;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f30691a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap<String, Integer> f30692b = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final ArrayList<d0> f30693c = new ArrayList<>();

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final float f30694a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final SizeType f30695b;

        public a(float f10, @NotNull SizeType sizeType) {
            this.f30694a = f10;
            this.f30695b = sizeType;
        }

        public final int a(@NotNull Context context) {
            SizeType sizeType = this.f30695b;
            if (sizeType != SizeType.PERCENT) {
                return (int) TypedValue.applyDimension(sizeType.typedValue, this.f30694a, context.getResources().getDisplayMetrics());
            }
            j.a("PERCENT is not a supported SizeType", (Throwable) null);
            return 0;
        }

        public final float b() {
            return this.f30694a;
        }

        @NotNull
        public final SizeType c() {
            return this.f30695b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f30694a, aVar.f30694a) == 0 && this.f30695b == aVar.f30695b;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f30694a) * 31) + this.f30695b.hashCode();
        }

        @NotNull
        public String toString() {
            float f10 = this.f30694a;
            SizeType sizeType = this.f30695b;
            return "SizeDescription(size=" + f10 + ", sizeType=" + sizeType + ")";
        }
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f30696l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(0);
            this.f30696l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f30696l;
            return "Mf - could not load scaleType: " + str;
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f30697l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(boolean z10) {
            super(0);
            this.f30697l = z10;
        }

        @NotNull
        public final String invoke() {
            boolean z10 = this.f30697l;
            return "Mf - could not load adjustViewBounds: " + z10;
        }
    }

    /* renamed from: com.pokerstars.casinog.views.d$d  reason: collision with other inner class name */
    static final class C0476d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Exception f30698l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0476d(Exception exc) {
            super(0);
            this.f30698l = exc;
        }

        @NotNull
        public final String invoke() {
            String message = this.f30698l.getMessage();
            Exception exc = this.f30698l;
            return message + "  " + exc;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f30699l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.f30699l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f30699l;
            return "Mf - could not load color: " + str;
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f30700l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str) {
            super(0);
            this.f30700l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f30700l;
            return "Mf - could not load font " + str;
        }
    }

    public static final class g implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f30701a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f30702b;

        g(View view, int i10) {
            this.f30701a = view;
            this.f30702b = i10;
        }

        public void a(@NotNull Bitmap bitmap, @NotNull u.e eVar) {
            Drawable drawable;
            d.f30693c.remove(this);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f30701a.getResources(), bitmap);
            View view = this.f30701a;
            if (view instanceof ImageButton) {
                drawable = ((ImageButton) view).getDrawable();
            } else {
                drawable = view.getBackground();
            }
            if (drawable instanceof StateListDrawable) {
                ((StateListDrawable) drawable).addState(new int[]{this.f30702b}, bitmapDrawable);
            } else {
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{this.f30702b}, bitmapDrawable);
                d.f30691a.n0(this.f30701a, stateListDrawable);
            }
            this.f30701a.invalidate();
        }

        public void b(@NotNull Exception exc, Drawable drawable) {
            d.f30693c.remove(this);
        }

        public void c(Drawable drawable) {
        }
    }

    public static final class h implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f30703a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f30704b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f30705c;

        h(TextView textView, int i10, int i11) {
            this.f30703a = textView;
            this.f30704b = i10;
            this.f30705c = i11;
        }

        public void a(@NotNull Bitmap bitmap, @NotNull u.e eVar) {
            StateListDrawable stateListDrawable;
            d.f30693c.remove(this);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f30703a.getResources(), bitmap);
            Drawable[] compoundDrawables = this.f30703a.getCompoundDrawables();
            if (this.f30704b != 0) {
                Drawable drawable = compoundDrawables[this.f30705c];
                if (drawable instanceof StateListDrawable) {
                    stateListDrawable = (StateListDrawable) drawable;
                } else {
                    stateListDrawable = new StateListDrawable();
                }
                stateListDrawable.addState(new int[]{this.f30704b}, bitmapDrawable);
                compoundDrawables[this.f30705c] = stateListDrawable;
            } else {
                compoundDrawables[this.f30705c] = bitmapDrawable;
            }
            this.f30703a.setCompoundDrawablesRelativeWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
            this.f30703a.invalidate();
        }

        public void b(@NotNull Exception exc, Drawable drawable) {
            d.f30693c.remove(this);
        }

        public void c(Drawable drawable) {
        }
    }

    public static final class i implements d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f30706a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f30707b;

        i(View view, String str) {
            this.f30706a = view;
            this.f30707b = str;
        }

        public void a(@NotNull Bitmap bitmap, @NotNull u.e eVar) {
            d.f30693c.remove(this);
            d.f30691a.n0(this.f30706a, new BitmapDrawable(this.f30706a.getResources(), bitmap));
            this.f30706a.invalidate();
        }

        public void b(@NotNull Exception exc, Drawable drawable) {
            o0.k(exc, this.f30707b);
            d.f30693c.remove(this);
        }

        public void c(Drawable drawable) {
        }
    }

    private d() {
    }

    private final void A(TextInputEditText textInputEditText, JsonObject jsonObject) {
        l(textInputEditText, jsonObject);
        if (jsonObject.has("input-default-tint")) {
            textInputEditText.setBackgroundTintList(P(jsonObject, "input-default-tint", "input-default-tint"));
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0099, code lost:
        if (r0.equals("password_toggle") == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009c, code lost:
        r7.setEndIconMode(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void B(com.google.android.material.textfield.TextInputLayout r7, com.google.gson.JsonObject r8) {
        /*
            r6 = this;
            java.lang.String r0 = "text-input-layout-color-hint"
            boolean r1 = r8.has(r0)
            if (r1 == 0) goto L_0x000f
            android.content.res.ColorStateList r0 = r6.P(r8, r0, r0)
            r7.setHintTextColor(r0)
        L_0x000f:
            java.lang.String r0 = "color-error"
            boolean r1 = r8.has(r0)
            if (r1 == 0) goto L_0x001e
            android.content.res.ColorStateList r0 = r6.P(r8, r0, r0)
            r7.setErrorTextColor(r0)
        L_0x001e:
            java.lang.String r0 = "counterEnabled"
            boolean r1 = r8.has(r0)
            r2 = 1
            if (r1 == 0) goto L_0x0032
            com.google.gson.JsonElement r0 = r8.get(r0)
            boolean r0 = com.pokerstars.mf.w1.I(r0, r2)
            r7.setCounterEnabled(r0)
        L_0x0032:
            java.lang.String r0 = "font"
            com.google.gson.JsonElement r0 = r8.get(r0)
            java.lang.String r0 = com.pokerstars.mf.w1.N(r0)
            if (r0 == 0) goto L_0x0055
            com.pokerstars.casinog.views.d r1 = f30691a
            android.content.Context r3 = r7.getContext()
            android.graphics.Typeface r0 = r1.i0(r0, r3)
            r7.setTypeface(r0)
            android.widget.EditText r1 = r7.getEditText()
            if (r1 != 0) goto L_0x0052
            goto L_0x0055
        L_0x0052:
            r1.setTypeface(r0)
        L_0x0055:
            java.lang.String r0 = "endIconMode"
            com.google.gson.JsonElement r0 = r8.get(r0)
            java.lang.String r0 = com.pokerstars.mf.w1.N(r0)
            r1 = 2
            r3 = 0
            if (r0 == 0) goto L_0x009f
            int r4 = r0.hashCode()
            switch(r4) {
                case -1460278920: goto L_0x0093;
                case -1349088399: goto L_0x0088;
                case -732811297: goto L_0x007d;
                case 3387192: goto L_0x0076;
                case 1427860685: goto L_0x006b;
                default: goto L_0x006a;
            }
        L_0x006a:
            goto L_0x009b
        L_0x006b:
            java.lang.String r2 = "dropdown_menu"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0074
            goto L_0x009b
        L_0x0074:
            r2 = 3
            goto L_0x009c
        L_0x0076:
            java.lang.String r2 = "none"
            boolean r0 = r0.equals(r2)
            goto L_0x009b
        L_0x007d:
            java.lang.String r2 = "clear_text"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0086
            goto L_0x009b
        L_0x0086:
            r2 = 2
            goto L_0x009c
        L_0x0088:
            java.lang.String r2 = "custom"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0091
            goto L_0x009b
        L_0x0091:
            r2 = -1
            goto L_0x009c
        L_0x0093:
            java.lang.String r4 = "password_toggle"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x009c
        L_0x009b:
            r2 = 0
        L_0x009c:
            r7.setEndIconMode(r2)
        L_0x009f:
            java.lang.String r0 = "endIconDrawable"
            boolean r2 = r8.has(r0)
            r4 = 0
            java.lang.String r5 = "&"
            if (r2 == 0) goto L_0x00cb
            com.google.gson.JsonElement r0 = r8.get(r0)
            java.lang.String r0 = com.pokerstars.mf.w1.N(r0)
            if (r0 == 0) goto L_0x00cb
            boolean r2 = kotlin.text.r.R(r0, r5, r3, r1, r4)
            if (r2 == 0) goto L_0x00cb
            int r0 = we.o0.m(r0)
            if (r0 <= 0) goto L_0x00cb
            android.content.Context r2 = r7.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.content.a.getDrawable(r2, r0)
            r7.setEndIconDrawable((android.graphics.drawable.Drawable) r0)
        L_0x00cb:
            java.lang.String r0 = "endIconTint"
            boolean r2 = r8.has(r0)
            if (r2 == 0) goto L_0x00dc
            java.lang.String r2 = "endIconTintSelected"
            android.content.res.ColorStateList r0 = r6.P(r8, r0, r2)
            r7.setEndIconTintList(r0)
        L_0x00dc:
            java.lang.String r0 = "startIconDrawable"
            boolean r2 = r8.has(r0)
            if (r2 == 0) goto L_0x0105
            com.google.gson.JsonElement r0 = r8.get(r0)
            java.lang.String r0 = com.pokerstars.mf.w1.N(r0)
            if (r0 == 0) goto L_0x0105
            boolean r1 = kotlin.text.r.R(r0, r5, r3, r1, r4)
            if (r1 == 0) goto L_0x0105
            int r0 = we.o0.m(r0)
            if (r0 <= 0) goto L_0x0105
            android.content.Context r1 = r7.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.content.a.getDrawable(r1, r0)
            r7.setStartIconDrawable((android.graphics.drawable.Drawable) r0)
        L_0x0105:
            java.lang.String r0 = "startIconTint"
            boolean r1 = r8.has(r0)
            if (r1 == 0) goto L_0x0116
            java.lang.String r1 = "startIconTintSelected"
            android.content.res.ColorStateList r0 = r6.P(r8, r0, r1)
            r7.setStartIconTintList(r0)
        L_0x0116:
            java.lang.String r0 = "hint-text"
            boolean r1 = r8.has(r0)
            if (r1 == 0) goto L_0x0125
            java.lang.CharSequence r8 = r6.h0(r8, r0)
            r7.setHint((java.lang.CharSequence) r8)
        L_0x0125:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.d.B(com.google.android.material.textfield.TextInputLayout, com.google.gson.JsonObject):void");
    }

    private final void C(AspectRatioImageView aspectRatioImageView, JsonObject jsonObject) {
        m(aspectRatioImageView, jsonObject);
        if (jsonObject.has("aspectRatio")) {
            aspectRatioImageView.setAspectRatio(w1.J(jsonObject.get("aspectRatio"), 1.0f));
        }
    }

    private final void D(CircularTimeBar circularTimeBar, JsonObject jsonObject) {
        if (jsonObject.has("progressTint")) {
            circularTimeBar.setProgressTint(c0(jsonObject.get("progressTint")));
        }
        if (jsonObject.has("titleSize")) {
            float J = w1.J(jsonObject.get("titleSize"), 0.0f);
            if (J > 0.0f) {
                circularTimeBar.setTitleTextSize(J);
            }
        }
        if (jsonObject.has("titleColor")) {
            circularTimeBar.setTitleTextColor(c0(jsonObject.get("titleColor")));
        }
        String N = w1.N(jsonObject.get("titleFont"));
        if (N != null) {
            circularTimeBar.setTitleTextTypeface(f30691a.i0(N, circularTimeBar.getContext()));
        }
        if (jsonObject.has("valueSize")) {
            float J2 = w1.J(jsonObject.get("valueSize"), 0.0f);
            if (J2 > 0.0f) {
                circularTimeBar.setTimeTextSize(J2);
            }
        }
        if (jsonObject.has("valueColor")) {
            circularTimeBar.setTimeTextColor(c0(jsonObject.get("valueColor")));
        }
        String N2 = w1.N(jsonObject.get("valueFont"));
        if (N2 != null) {
            circularTimeBar.setTimeTextTypeface(f30691a.i0(N2, circularTimeBar.getContext()));
        }
        if (jsonObject.has("progress-w")) {
            float J3 = w1.J(jsonObject.get("progress-w"), 0.0f);
            if (J3 > 0.0f) {
                circularTimeBar.setProgressWidth(J3);
            }
        }
    }

    private final void E(EditTextAnimatedHint editTextAnimatedHint, JsonObject jsonObject) {
        boolean z10;
        l(editTextAnimatedHint, jsonObject);
        if (jsonObject.has("anim-hint")) {
            h(editTextAnimatedHint.getHintView(), jsonObject.get("anim-hint"));
        }
        if (jsonObject.has("hint-font-size")) {
            float J = w1.J(jsonObject.get("hint-font-size"), -1.0f);
            if (J == -1.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                editTextAnimatedHint.setHintFontSize(J);
            }
        }
    }

    private final void F(ImageViewWithNudge imageViewWithNudge, JsonObject jsonObject) {
        int m10;
        m(imageViewWithNudge, jsonObject);
        if (jsonObject.has("nudge-uri")) {
            String O = w1.O(jsonObject.get("nudge-uri"), "");
            if (r.R(O, "&", false, 2, (Object) null) && (m10 = o0.m(O)) > 0) {
                imageViewWithNudge.setNudgeDrawable(androidx.core.content.a.getDrawable(imageViewWithNudge.getContext(), m10));
            }
        }
    }

    private final void G(LiveCasinoBannerView liveCasinoBannerView, JsonObject jsonObject) {
        if (jsonObject.has("maxRouletteNumbers")) {
            liveCasinoBannerView.setMaxRouletteNumbers(w1.K(jsonObject.get("maxRouletteNumbers"), LiveCasinoBannerView.f30552z.a()));
        }
        if (jsonObject.has("maxBlackJackNumbers")) {
            liveCasinoBannerView.setMaxBlackJackNumbers(w1.K(jsonObject.get("maxBlackJackNumbers"), LiveCasinoBannerView.f30552z.a()));
        }
        if (jsonObject.has("rouletteMultiplierTextSize")) {
            liveCasinoBannerView.setRouletteMultiplierTextSize(w1.J(jsonObject.get("rouletteMultiplierTextSize"), 7.5f));
        }
        if (jsonObject.has("rouletteNumbersTextSize")) {
            liveCasinoBannerView.setRouletteNumbersTextSize(w1.J(jsonObject.get("rouletteNumbersTextSize"), 11.0f));
        }
        if (jsonObject.has("containerStartEndPadding")) {
            liveCasinoBannerView.setContainerStartEndPadding(w1.K(jsonObject.get("containerStartEndPadding"), 20));
        }
        if (jsonObject.has("containerHeight")) {
            liveCasinoBannerView.setContainerHeight(w1.J(jsonObject.get("containerHeight"), 30.0f));
        }
    }

    private final void H(ze.f fVar, JsonObject jsonObject) {
        boolean z10;
        if (jsonObject.has("color")) {
            fVar.setColor(c0(jsonObject.get("color")));
        }
        if (jsonObject.has("color-focused")) {
            fVar.setSelectedColor(c0(jsonObject.get("color-focused")));
        }
        if (jsonObject.has("fontSize")) {
            float J = w1.J(jsonObject.get("fontSize"), -1.0f);
            if (J == -1.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                fVar.setTextSize(J);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void I(View view, int i10) {
        if (view.getHeight() > i10) {
            view.getLayoutParams().height = i10;
            view.requestLayout();
        }
    }

    /* access modifiers changed from: private */
    public static final void J(View view, int i10) {
        if (view.getWidth() > i10) {
            view.getLayoutParams().width = i10;
            view.requestLayout();
        }
    }

    public static final void K(@NotNull View view, @NotNull JsonObject jsonObject) {
        L(view, jsonObject, false);
    }

    public static final void L(View view, @NotNull JsonObject jsonObject, boolean z10) {
        View findViewById;
        if (view != null) {
            String packageName = view.getContext().getPackageName();
            Resources resources = view.getResources();
            if (j.e(jsonObject, resources, view)) {
                for (Map.Entry next : jsonObject.entrySet()) {
                    JsonElement jsonElement = (JsonElement) next.getValue();
                    int j02 = f30691a.j0((String) next.getKey(), resources, packageName);
                    if (j02 > 0 && (findViewById = view.findViewById(j02)) != null) {
                        if (!z10 || findViewById.getVisibility() == 0) {
                            h(findViewById, jsonElement);
                        }
                    }
                }
            }
        }
    }

    public static final void M(@NotNull View view, @NotNull String str) {
        L(view, y7.f(str), false);
    }

    private final void N(TextView textView, JsonObject jsonObject, String str) {
        String N;
        if (jsonObject.has(str) && (N = w1.N(jsonObject.get(str))) != null) {
            textView.setTypeface(textView.getTypeface(), V(N));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void O(android.view.View r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L_0x0011
            int r2 = r8.length()
            if (r2 <= 0) goto L_0x000c
            r2 = 1
            goto L_0x000d
        L_0x000c:
            r2 = 0
        L_0x000d:
            if (r2 != r0) goto L_0x0011
            r2 = 1
            goto L_0x0012
        L_0x0011:
            r2 = 0
        L_0x0012:
            if (r2 == 0) goto L_0x00e7
            if (r9 == 0) goto L_0x0023
            int r2 = r9.length()
            if (r2 <= 0) goto L_0x001e
            r2 = 1
            goto L_0x001f
        L_0x001e:
            r2 = 0
        L_0x001f:
            if (r2 != r0) goto L_0x0023
            r2 = 1
            goto L_0x0024
        L_0x0023:
            r2 = 0
        L_0x0024:
            if (r2 != 0) goto L_0x002b
            if (r10 == 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r2 = 0
            goto L_0x002c
        L_0x002b:
            r2 = 1
        L_0x002c:
            java.lang.String r3 = "&"
            r4 = 2
            r5 = 0
            boolean r3 = kotlin.text.r.R(r8, r3, r1, r4, r5)
            if (r3 == 0) goto L_0x0056
            java.lang.String r9 = "&null"
            boolean r9 = kotlin.jvm.internal.Intrinsics.a(r8, r9)
            if (r9 == 0) goto L_0x0043
            r7.setBackground(r5)
            goto L_0x00e7
        L_0x0043:
            int r8 = we.o0.m(r8)
            if (r8 <= 0) goto L_0x00e7
            android.content.Context r9 = r7.getContext()
            android.graphics.drawable.Drawable r8 = d0.a.b(r9, r8)
            r7.setBackground(r8)
            goto L_0x00e7
        L_0x0056:
            java.lang.String r3 = "#"
            boolean r3 = kotlin.text.r.R(r8, r3, r1, r4, r5)
            if (r3 == 0) goto L_0x00d0
            int r8 = r6.d0(r8)
            android.graphics.drawable.Drawable r3 = r7.getBackground()
            boolean r3 = r3 instanceof android.graphics.drawable.GradientDrawable
            if (r3 == 0) goto L_0x0075
            android.graphics.drawable.Drawable r7 = r7.getBackground()
            android.graphics.drawable.GradientDrawable r7 = (android.graphics.drawable.GradientDrawable) r7
            r7.setColor(r8)
            goto L_0x00e7
        L_0x0075:
            boolean r3 = r7 instanceof androidx.cardview.widget.CardView
            if (r3 == 0) goto L_0x007f
            androidx.cardview.widget.CardView r7 = (androidx.cardview.widget.CardView) r7
            r7.setCardBackgroundColor((int) r8)
            goto L_0x00e7
        L_0x007f:
            if (r2 == 0) goto L_0x0095
            if (r10 == 0) goto L_0x0088
            int r10 = we.o0.m(r10)
            goto L_0x008a
        L_0x0088:
            int r10 = ld.k1.ripple_within_bounds
        L_0x008a:
            android.content.Context r2 = r7.getContext()
            android.graphics.drawable.Drawable r10 = d0.a.b(r2, r10)
            android.graphics.drawable.RippleDrawable r10 = (android.graphics.drawable.RippleDrawable) r10
            goto L_0x0096
        L_0x0095:
            r10 = r5
        L_0x0096:
            if (r10 != 0) goto L_0x00af
            if (r9 == 0) goto L_0x00a9
            com.pokerstars.casinog.views.d r10 = f30691a
            int r9 = r10.d0(r9)
            android.graphics.drawable.StateListDrawable r9 = r10.k0(r8, r9)
            r7.setBackground(r9)
            kotlin.Unit r5 = kotlin.Unit.f39065a
        L_0x00a9:
            if (r5 != 0) goto L_0x00e7
            r7.setBackgroundColor(r8)
            goto L_0x00e7
        L_0x00af:
            r10.setTint(r8)
            if (r9 == 0) goto L_0x00cc
            com.pokerstars.casinog.views.d r8 = f30691a
            int r8 = r8.d0(r9)
            android.content.res.ColorStateList r9 = new android.content.res.ColorStateList
            int[][] r2 = new int[r0][]
            int[] r3 = new int[r1]
            r2[r1] = r3
            int[] r0 = new int[r0]
            r0[r1] = r8
            r9.<init>(r2, r0)
            r10.setColor(r9)
        L_0x00cc:
            r7.setBackground(r10)
            goto L_0x00e7
        L_0x00d0:
            if (r9 == 0) goto L_0x00e2
            com.pokerstars.casinog.views.d r10 = f30691a
            r0 = -16842919(0xfffffffffefeff59, float:-1.6947488E38)
            r10.p0(r7, r8, r0)
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            r10.p0(r7, r9, r0)
            kotlin.Unit r5 = kotlin.Unit.f39065a
        L_0x00e2:
            if (r5 != 0) goto L_0x00e7
            r6.r0(r7, r8)
        L_0x00e7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.d.O(android.view.View, java.lang.String, java.lang.String, java.lang.String):void");
    }

    private final ColorStateList P(JsonObject jsonObject, String str, String str2) {
        int i10;
        if (jsonObject.has(str)) {
            String g10 = g(jsonObject.get(str));
            if (r.R(g10, StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX, false, 2, (Object) null)) {
                int d02 = d0(g10);
                if (jsonObject.has(str2)) {
                    String g11 = g(jsonObject.get(str2));
                    if (r.R(g11, StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX, false, 2, (Object) null)) {
                        i10 = d0(g11);
                        return new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842912}, new int[]{16842913}, new int[0]}, new int[]{i10, i10, i10, d02});
                    }
                }
                i10 = d02;
                return new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842912}, new int[]{16842913}, new int[0]}, new int[]{i10, i10, i10, d02});
            }
        }
        return null;
    }

    public static /* synthetic */ int R(d dVar, JsonObject jsonObject, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return dVar.Q(jsonObject, i10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int S(com.google.gson.JsonObject r8) {
        /*
            r7 = this;
            java.lang.String r0 = "layout-gravity"
            com.google.gson.JsonElement r8 = r8.get(r0)
            java.lang.String r8 = r7.g(r8)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r1 = r8.toLowerCase(r0)
            java.lang.String r8 = "|"
            java.lang.String[] r2 = new java.lang.String[]{r8}
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            java.util.List r8 = kotlin.text.s.O0(r1, r2, r3, r4, r5, r6)
            java.util.Iterator r8 = r8.iterator()
            r0 = 0
            r1 = 0
        L_0x0024:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L_0x00aa
            java.lang.Object r2 = r8.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            switch(r3) {
                case -1383228885: goto L_0x009a;
                case -1364013995: goto L_0x008e;
                case -348726240: goto L_0x0082;
                case 100571: goto L_0x0075;
                case 115029: goto L_0x0069;
                case 3317767: goto L_0x005e;
                case 108511772: goto L_0x0053;
                case 109757538: goto L_0x0046;
                case 1063616078: goto L_0x0039;
                default: goto L_0x0037;
            }
        L_0x0037:
            goto L_0x00a6
        L_0x0039:
            java.lang.String r3 = "center_horizontal"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0043
            goto L_0x00a6
        L_0x0043:
            r2 = 1
            goto L_0x00a7
        L_0x0046:
            java.lang.String r3 = "start"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x004f
            goto L_0x00a6
        L_0x004f:
            r2 = 8388611(0x800003, float:1.1754948E-38)
            goto L_0x00a7
        L_0x0053:
            java.lang.String r3 = "right"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x005c
            goto L_0x00a6
        L_0x005c:
            r2 = 5
            goto L_0x00a7
        L_0x005e:
            java.lang.String r3 = "left"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0067
            goto L_0x00a6
        L_0x0067:
            r2 = 3
            goto L_0x00a7
        L_0x0069:
            java.lang.String r3 = "top"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0072
            goto L_0x00a6
        L_0x0072:
            r2 = 48
            goto L_0x00a7
        L_0x0075:
            java.lang.String r3 = "end"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x007e
            goto L_0x00a6
        L_0x007e:
            r2 = 8388613(0x800005, float:1.175495E-38)
            goto L_0x00a7
        L_0x0082:
            java.lang.String r3 = "center_vertical"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x008b
            goto L_0x00a6
        L_0x008b:
            r2 = 16
            goto L_0x00a7
        L_0x008e:
            java.lang.String r3 = "center"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0097
            goto L_0x00a6
        L_0x0097:
            r2 = 17
            goto L_0x00a7
        L_0x009a:
            java.lang.String r3 = "bottom"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x00a3
            goto L_0x00a6
        L_0x00a3:
            r2 = 80
            goto L_0x00a7
        L_0x00a6:
            r2 = 0
        L_0x00a7:
            r1 = r1 | r2
            goto L_0x0024
        L_0x00aa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.d.S(com.google.gson.JsonObject):int");
    }

    private final a U(String str) {
        for (SizeType sizeType : SizeType.values()) {
            String str2 = sizeType.suffix;
            if (str2 != null && r.A(str, str2, false, 2, (Object) null)) {
                return new a(e0(s.W0(str, new IntRange(0, (str.length() - sizeType.suffix.length()) - 1))), sizeType);
            }
        }
        return new a(-1.0f, SizeType.SP);
    }

    private final int V(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1178781136:
                return !lowerCase.equals(TtmlNode.ITALIC) ? 0 : 2;
            case -1039745817:
                boolean equals = lowerCase.equals("normal");
                return 0;
            case 3029637:
                return !lowerCase.equals(TtmlNode.BOLD) ? 0 : 1;
            case 1734741290:
                return !lowerCase.equals("bold_italic") ? 0 : 3;
            default:
                return 0;
        }
    }

    private final Drawable W(TextView textView, String str, Context context) {
        int m10;
        Drawable drawable = null;
        if (str != null && r.R(str, "&", false, 2, (Object) null) && (m10 = o0.m(str)) > 0 && (drawable = androidx.core.content.a.getDrawable(context, m10)) != null) {
            textView.post(new q0(textView, drawable));
        }
        return drawable;
    }

    /* access modifiers changed from: private */
    public static final void X(TextView textView, Drawable drawable) {
        int height = (textView.getHeight() - textView.getPaddingBottom()) - textView.getPaddingTop();
        Rect bounds = drawable.getBounds();
        int i10 = bounds.bottom;
        int i11 = bounds.top;
        if (i10 - i11 > height) {
            bounds.left = textView.getPaddingStart();
            int height2 = (((i10 - i11) - textView.getHeight()) / 2) + textView.getPaddingTop();
            bounds.top = height2;
            bounds.right = bounds.left + height;
            bounds.bottom = height2 + height;
            drawable.setBounds(bounds);
            drawable.invalidateSelf();
            textView.invalidate();
            textView.requestLayout();
        }
    }

    public static final Integer Y(JsonObject jsonObject, @NotNull String str) {
        int i10;
        if (jsonObject == null || !jsonObject.has(str)) {
            return null;
        }
        String O = w1.O(jsonObject.get(str), "wrap_content");
        int hashCode = O.hashCode();
        if (hashCode != 343327108) {
            if (hashCode == 1261922022 ? O.equals("fill_parent") : hashCode == 1386124388 && O.equals("match_parent")) {
                i10 = -1;
                return Integer.valueOf(i10);
            }
        } else if (O.equals("wrap_content")) {
            i10 = -2;
            return Integer.valueOf(i10);
        }
        i10 = f30691a.f0(O);
        return Integer.valueOf(i10);
    }

    private final void Z(d0 d0Var, String str, Context context) {
        u.b bVar = new u.b(context);
        if (a3.f30957b) {
            bVar.c(new p0());
        }
        o0.h(str).m(d0Var);
    }

    /* access modifiers changed from: private */
    public static final void a0(u uVar, Uri uri, Exception exc) {
        a3.k(a3.f30956a, f30691a, com.pokerstars.mf.f.STYLE, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0476d(exc), 6, (Object) null);
    }

    private final float e0(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    @NotNull
    public static final int[] g0(String str) {
        int[] iArr = new int[4];
        if (str != null && !TextUtils.isEmpty(str)) {
            String[] F = p1.F(str, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            int length = F.length;
            if (length == 1) {
                d dVar = f30691a;
                iArr[0] = dVar.f0(F[0]);
                iArr[1] = dVar.f0(F[0]);
                iArr[2] = dVar.f0(F[0]);
                iArr[3] = dVar.f0(F[0]);
            } else if (length == 2) {
                d dVar2 = f30691a;
                iArr[0] = dVar2.f0(F[1]);
                iArr[1] = dVar2.f0(F[0]);
                iArr[2] = dVar2.f0(F[1]);
                iArr[3] = dVar2.f0(F[0]);
            } else if (length == 3) {
                d dVar3 = f30691a;
                iArr[0] = dVar3.f0(F[1]);
                iArr[1] = dVar3.f0(F[0]);
                iArr[2] = dVar3.f0(F[1]);
                iArr[3] = dVar3.f0(F[2]);
            } else if (length == 4) {
                d dVar4 = f30691a;
                iArr[0] = dVar4.f0(F[3]);
                iArr[1] = dVar4.f0(F[0]);
                iArr[2] = dVar4.f0(F[1]);
                iArr[3] = dVar4.f0(F[2]);
            }
        }
        return iArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:135:0x035d, code lost:
        if (r2.equals("visible") == false) goto L_0x0374;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void h(android.view.View r9, com.google.gson.JsonElement r10) {
        /*
            if (r9 == 0) goto L_0x04e2
            boolean r0 = com.pokerstars.mf.w1.C(r10)
            if (r0 != 0) goto L_0x000a
            goto L_0x04e2
        L_0x000a:
            com.google.gson.JsonObject r10 = com.pokerstars.mf.w1.L(r10)
            java.lang.String r0 = "bgnd"
            boolean r1 = r10.has(r0)
            if (r1 == 0) goto L_0x0037
            com.google.gson.JsonElement r0 = r10.get(r0)
            java.lang.String r0 = com.pokerstars.mf.w1.N(r0)
            java.lang.String r1 = "bgnd-pressed"
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = com.pokerstars.mf.w1.N(r1)
            java.lang.String r2 = "bgnd-ripple-uri"
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r2 = com.pokerstars.mf.w1.N(r2)
            com.pokerstars.casinog.views.d r3 = f30691a
            r3.O(r9, r0, r1, r2)
        L_0x0037:
            java.lang.String r0 = "padding"
            boolean r1 = r10.has(r0)
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x006f
            com.pokerstars.casinog.views.d r1 = f30691a
            com.google.gson.JsonElement r0 = r10.get(r0)
            java.lang.String r0 = r1.g(r0)
            int[] r0 = g0(r0)
            boolean r1 = r9 instanceof androidx.cardview.widget.CardView
            if (r1 == 0) goto L_0x0064
            r1 = r9
            androidx.cardview.widget.CardView r1 = (androidx.cardview.widget.CardView) r1
            r6 = r0[r4]
            r7 = r0[r5]
            r8 = r0[r3]
            r0 = r0[r2]
            r1.setContentPadding(r6, r7, r8, r0)
            goto L_0x006f
        L_0x0064:
            r1 = r0[r4]
            r6 = r0[r5]
            r7 = r0[r3]
            r0 = r0[r2]
            r9.setPadding(r1, r6, r7, r0)
        L_0x006f:
            java.lang.String r0 = "layoutWeight"
            boolean r1 = r10.has(r0)
            if (r1 == 0) goto L_0x0093
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            boolean r1 = r1 instanceof android.widget.LinearLayout.LayoutParams
            if (r1 == 0) goto L_0x0093
            com.google.gson.JsonElement r0 = r10.get(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = com.pokerstars.mf.w1.J(r0, r1)
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            r1.weight = r0
            r0 = 1
            goto L_0x0094
        L_0x0093:
            r0 = 0
        L_0x0094:
            java.lang.String r1 = "layout-gravity"
            boolean r6 = r10.has(r1)
            if (r6 == 0) goto L_0x00b3
            android.view.ViewGroup$LayoutParams r6 = r9.getLayoutParams()
            boolean r6 = r6 instanceof android.widget.FrameLayout.LayoutParams
            if (r6 == 0) goto L_0x00b3
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            com.pokerstars.casinog.views.d r6 = f30691a
            int r6 = r6.S(r10)
            r0.gravity = r6
            r0 = 1
        L_0x00b3:
            boolean r1 = r10.has(r1)
            if (r1 == 0) goto L_0x00d0
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            boolean r1 = r1 instanceof android.widget.LinearLayout.LayoutParams
            if (r1 == 0) goto L_0x00d0
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            com.pokerstars.casinog.views.d r1 = f30691a
            int r1 = r1.S(r10)
            r0.gravity = r1
            r0 = 1
        L_0x00d0:
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            boolean r1 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r1 == 0) goto L_0x0132
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            java.lang.String r1 = "margin"
            boolean r6 = r10.has(r1)
            if (r6 == 0) goto L_0x00ff
            com.pokerstars.casinog.views.d r6 = f30691a
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = r6.g(r1)
            int[] r1 = g0(r1)
            r6 = r1[r4]
            r7 = r1[r5]
            r3 = r1[r3]
            r1 = r1[r2]
            r0.setMargins(r6, r7, r3, r1)
        L_0x00ff:
            java.lang.String r1 = "marginStart"
            boolean r2 = r10.has(r1)
            if (r2 == 0) goto L_0x0118
            com.pokerstars.casinog.views.d r2 = f30691a
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = r2.g(r1)
            int r1 = r2.f0(r1)
            r0.setMarginStart(r1)
        L_0x0118:
            java.lang.String r1 = "marginEnd"
            boolean r2 = r10.has(r1)
            if (r2 == 0) goto L_0x0131
            com.pokerstars.casinog.views.d r2 = f30691a
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = r2.g(r1)
            int r1 = r2.f0(r1)
            r0.setMarginEnd(r1)
        L_0x0131:
            r0 = 1
        L_0x0132:
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L_0x0219
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            java.lang.String r2 = "layout_constraintWidth_min"
            boolean r3 = r10.has(r2)
            if (r3 == 0) goto L_0x0159
            com.pokerstars.casinog.views.d r0 = f30691a
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r2 = r0.g(r2)
            int r0 = r0.f0(r2)
            r1.R = r0
            r0 = 1
        L_0x0159:
            java.lang.String r2 = "layout_constraintWidth_max"
            boolean r3 = r10.has(r2)
            if (r3 == 0) goto L_0x0172
            com.pokerstars.casinog.views.d r0 = f30691a
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r2 = r0.g(r2)
            int r0 = r0.f0(r2)
            r1.T = r0
            r0 = 1
        L_0x0172:
            java.lang.String r2 = "layout_constraintWidth_percent"
            boolean r3 = r10.has(r2)
            if (r3 == 0) goto L_0x018b
            com.pokerstars.casinog.views.d r0 = f30691a
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r2 = r0.g(r2)
            float r0 = r0.e0(r2)
            r1.V = r0
            r0 = 1
        L_0x018b:
            java.lang.String r2 = "layout_constraintHeight_percent"
            boolean r3 = r10.has(r2)
            if (r3 == 0) goto L_0x01a4
            com.pokerstars.casinog.views.d r0 = f30691a
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r2 = r0.g(r2)
            float r0 = r0.e0(r2)
            r1.W = r0
            r0 = 1
        L_0x01a4:
            java.lang.String r2 = "maxWidth"
            boolean r2 = r10.has(r2)
            if (r2 == 0) goto L_0x01bf
            com.pokerstars.casinog.views.d r0 = f30691a
            java.lang.String r2 = "maxWidth"
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r2 = r0.g(r2)
            int r0 = r0.f0(r2)
            r1.T = r0
            r0 = 1
        L_0x01bf:
            java.lang.String r2 = "layout_constraintVertical_bias"
            com.google.gson.JsonElement r2 = r10.get(r2)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = com.pokerstars.mf.w1.J(r2, r3)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 != 0) goto L_0x01d1
            r6 = 1
            goto L_0x01d2
        L_0x01d1:
            r6 = 0
        L_0x01d2:
            if (r6 != 0) goto L_0x01d7
            r1.H = r2
            r0 = 1
        L_0x01d7:
            java.lang.String r2 = "layout_constraintHorizontal_bias"
            com.google.gson.JsonElement r2 = r10.get(r2)
            float r2 = com.pokerstars.mf.w1.J(r2, r3)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 != 0) goto L_0x01e7
            r6 = 1
            goto L_0x01e8
        L_0x01e7:
            r6 = 0
        L_0x01e8:
            if (r6 != 0) goto L_0x01ed
            r1.G = r2
            r0 = 1
        L_0x01ed:
            java.lang.String r2 = "layout_constraintVertical_weight"
            com.google.gson.JsonElement r2 = r10.get(r2)
            float r2 = com.pokerstars.mf.w1.J(r2, r3)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 != 0) goto L_0x01fd
            r6 = 1
            goto L_0x01fe
        L_0x01fd:
            r6 = 0
        L_0x01fe:
            if (r6 != 0) goto L_0x0203
            r1.M = r2
            r0 = 1
        L_0x0203:
            java.lang.String r2 = "layout_constraintHorizontal_weight"
            com.google.gson.JsonElement r2 = r10.get(r2)
            float r2 = com.pokerstars.mf.w1.J(r2, r3)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0213
            r3 = 1
            goto L_0x0214
        L_0x0213:
            r3 = 0
        L_0x0214:
            if (r3 != 0) goto L_0x0219
            r1.L = r2
            r0 = 1
        L_0x0219:
            java.lang.String r1 = "min-h"
            boolean r2 = r10.has(r1)
            java.lang.String r3 = "height"
            if (r2 == 0) goto L_0x0244
            boolean r2 = r10.has(r3)
            if (r2 != 0) goto L_0x0244
            com.pokerstars.casinog.views.d r2 = f30691a
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = r2.g(r1)
            int r1 = r2.f0(r1)
            r9.setMinimumHeight(r1)
            boolean r2 = r9 instanceof android.widget.TextView
            if (r2 == 0) goto L_0x0244
            r2 = r9
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setMinHeight(r1)
        L_0x0244:
            java.lang.String r1 = "min-w"
            boolean r2 = r10.has(r1)
            java.lang.String r6 = "width"
            if (r2 == 0) goto L_0x0265
            boolean r2 = r10.has(r6)
            if (r2 != 0) goto L_0x0265
            com.pokerstars.casinog.views.d r2 = f30691a
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = r2.g(r1)
            int r1 = r2.f0(r1)
            r9.setMinimumWidth(r1)
        L_0x0265:
            java.lang.String r1 = "max-w"
            boolean r2 = r10.has(r1)
            if (r2 == 0) goto L_0x0299
            com.pokerstars.casinog.views.d r2 = f30691a
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = r2.g(r1)
            int r1 = r2.f0(r1)
            boolean r2 = r9 instanceof android.widget.ImageView
            if (r2 == 0) goto L_0x0286
            r2 = r9
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r2.setMaxWidth(r1)
            goto L_0x0299
        L_0x0286:
            boolean r2 = r9 instanceof android.widget.TextView
            if (r2 == 0) goto L_0x0291
            r2 = r9
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setMaxWidth(r1)
            goto L_0x0299
        L_0x0291:
            ze.n0 r2 = new ze.n0
            r2.<init>(r9, r1)
            r9.post(r2)
        L_0x0299:
            java.lang.String r1 = "max-h"
            boolean r2 = r10.has(r1)
            if (r2 == 0) goto L_0x02e9
            com.pokerstars.casinog.views.d r2 = f30691a
            com.google.gson.JsonElement r1 = r10.get(r1)
            java.lang.String r1 = r2.g(r1)
            int r1 = r2.f0(r1)
            boolean r2 = r9 instanceof android.widget.ImageView
            if (r2 == 0) goto L_0x02ba
            r2 = r9
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r2.setMaxHeight(r1)
            goto L_0x02d8
        L_0x02ba:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.CircularTimeBar
            if (r2 == 0) goto L_0x02c5
            r2 = r9
            com.pokerstars.casinog.views.CircularTimeBar r2 = (com.pokerstars.casinog.views.CircularTimeBar) r2
            r2.setMaxHeight(r1)
            goto L_0x02d8
        L_0x02c5:
            boolean r2 = r9 instanceof android.widget.TextView
            if (r2 == 0) goto L_0x02d0
            r2 = r9
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setMaxHeight(r1)
            goto L_0x02d8
        L_0x02d0:
            ze.o0 r2 = new ze.o0
            r2.<init>(r9, r1)
            r9.post(r2)
        L_0x02d8:
            android.view.ViewGroup$LayoutParams r2 = r9.getLayoutParams()
            boolean r7 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r7 == 0) goto L_0x02e3
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = (androidx.constraintlayout.widget.ConstraintLayout.b) r2
            goto L_0x02e4
        L_0x02e3:
            r2 = 0
        L_0x02e4:
            if (r2 != 0) goto L_0x02e7
            goto L_0x02e9
        L_0x02e7:
            r2.U = r1
        L_0x02e9:
            com.pokerstars.casinog.views.d r1 = f30691a
            r1.o0(r9, r10, r3, r4)
            r1.o0(r9, r10, r6, r5)
            java.lang.String r2 = "size"
            boolean r2 = r10.has(r2)
            if (r2 == 0) goto L_0x030d
            java.lang.String r2 = "size"
            com.google.gson.JsonElement r2 = r10.get(r2)
            com.google.gson.JsonObject r2 = com.pokerstars.mf.w1.L(r2)
            java.lang.String r3 = "w"
            r1.o0(r9, r2, r3, r5)
            java.lang.String r3 = "h"
            r1.o0(r9, r2, r3, r4)
        L_0x030d:
            java.lang.String r2 = "elevation"
            boolean r2 = r10.has(r2)
            if (r2 == 0) goto L_0x0329
            java.lang.String r2 = "elevation"
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r3 = ""
            java.lang.String r2 = com.pokerstars.mf.w1.O(r2, r3)
            int r2 = r1.f0(r2)
            float r2 = (float) r2
            r9.setElevation(r2)
        L_0x0329:
            java.lang.String r2 = "visibility"
            boolean r2 = r10.has(r2)
            if (r2 == 0) goto L_0x037d
            java.lang.String r2 = "visibility"
            com.google.gson.JsonElement r2 = r10.get(r2)
            java.lang.String r3 = ""
            java.lang.String r2 = com.pokerstars.mf.w1.O(r2, r3)
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r3)
            int r3 = r2.hashCode()
            r5 = -1901805651(0xffffffff8ea4bfad, float:-4.06137E-30)
            if (r3 == r5) goto L_0x036c
            r5 = 3178655(0x30809f, float:4.454244E-39)
            if (r3 == r5) goto L_0x0360
            r5 = 466743410(0x1bd1f072, float:3.4731534E-22)
            if (r3 == r5) goto L_0x0357
            goto L_0x0374
        L_0x0357:
            java.lang.String r3 = "visible"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x037a
            goto L_0x0374
        L_0x0360:
            java.lang.String r3 = "gone"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0369
            goto L_0x0374
        L_0x0369:
            r4 = 8
            goto L_0x037a
        L_0x036c:
            java.lang.String r3 = "invisible"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0379
        L_0x0374:
            int r4 = r9.getVisibility()
            goto L_0x037a
        L_0x0379:
            r4 = 4
        L_0x037a:
            r9.setVisibility(r4)
        L_0x037d:
            java.lang.String r2 = "enabled"
            boolean r2 = r10.has(r2)
            if (r2 == 0) goto L_0x0396
            java.lang.String r2 = "enabled"
            com.google.gson.JsonElement r2 = r10.get(r2)
            boolean r3 = r9.isEnabled()
            boolean r2 = com.pokerstars.mf.w1.I(r2, r3)
            r9.setEnabled(r2)
        L_0x0396:
            boolean r2 = r9 instanceof androidx.appcompat.widget.SwitchCompat
            if (r2 == 0) goto L_0x03a2
            r2 = r9
            androidx.appcompat.widget.SwitchCompat r2 = (androidx.appcompat.widget.SwitchCompat) r2
            r1.s(r2, r10)
            goto L_0x04ab
        L_0x03a2:
            boolean r2 = r9 instanceof android.widget.Button
            if (r2 == 0) goto L_0x03ae
            r2 = r9
            android.widget.Button r2 = (android.widget.Button) r2
            r1.j(r2, r10)
            goto L_0x04ab
        L_0x03ae:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.AspectRatioImageView
            if (r2 == 0) goto L_0x03ba
            r2 = r9
            com.pokerstars.casinog.views.AspectRatioImageView r2 = (com.pokerstars.casinog.views.AspectRatioImageView) r2
            r1.C(r2, r10)
            goto L_0x04ab
        L_0x03ba:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.ImageViewWithNudge
            if (r2 == 0) goto L_0x03c6
            r2 = r9
            com.pokerstars.casinog.views.ImageViewWithNudge r2 = (com.pokerstars.casinog.views.ImageViewWithNudge) r2
            r1.F(r2, r10)
            goto L_0x04ab
        L_0x03c6:
            boolean r2 = r9 instanceof android.widget.ImageView
            if (r2 == 0) goto L_0x03d2
            r2 = r9
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r1.m(r2, r10)
            goto L_0x04ab
        L_0x03d2:
            boolean r2 = r9 instanceof com.google.android.material.textfield.TextInputEditText
            if (r2 == 0) goto L_0x03de
            r2 = r9
            com.google.android.material.textfield.TextInputEditText r2 = (com.google.android.material.textfield.TextInputEditText) r2
            r1.A(r2, r10)
            goto L_0x04ab
        L_0x03de:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.EditTextAnimatedHint
            if (r2 == 0) goto L_0x03ea
            r2 = r9
            com.pokerstars.casinog.views.EditTextAnimatedHint r2 = (com.pokerstars.casinog.views.EditTextAnimatedHint) r2
            r1.E(r2, r10)
            goto L_0x04ab
        L_0x03ea:
            boolean r2 = r9 instanceof android.widget.EditText
            if (r2 == 0) goto L_0x03f6
            r2 = r9
            android.widget.EditText r2 = (android.widget.EditText) r2
            r1.l(r2, r10)
            goto L_0x04ab
        L_0x03f6:
            boolean r2 = r9 instanceof android.widget.CheckBox
            if (r2 == 0) goto L_0x0402
            r2 = r9
            android.widget.CheckBox r2 = (android.widget.CheckBox) r2
            r1.k(r2, r10)
            goto L_0x04ab
        L_0x0402:
            boolean r2 = r9 instanceof android.widget.TextView
            if (r2 == 0) goto L_0x040e
            r2 = r9
            android.widget.TextView r2 = (android.widget.TextView) r2
            r1.q(r2, r10)
            goto L_0x04ab
        L_0x040e:
            boolean r2 = r9 instanceof androidx.constraintlayout.widget.ConstraintLayout
            if (r2 == 0) goto L_0x041a
            r2 = r9
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r1.v(r2, r10)
            goto L_0x04ab
        L_0x041a:
            boolean r2 = r9 instanceof com.google.android.material.textfield.TextInputLayout
            if (r2 == 0) goto L_0x0426
            r2 = r9
            com.google.android.material.textfield.TextInputLayout r2 = (com.google.android.material.textfield.TextInputLayout) r2
            r1.B(r2, r10)
            goto L_0x04ab
        L_0x0426:
            boolean r2 = r9 instanceof ze.f
            if (r2 == 0) goto L_0x0432
            r2 = r9
            ze.f r2 = (ze.f) r2
            r1.H(r2, r10)
            goto L_0x04ab
        L_0x0432:
            boolean r2 = r9 instanceof androidx.recyclerview.widget.RecyclerView
            if (r2 == 0) goto L_0x043e
            r2 = r9
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r1.x(r2, r10)
            goto L_0x04ab
        L_0x043e:
            boolean r2 = r9 instanceof androidx.appcompat.widget.LinearLayoutCompat
            if (r2 == 0) goto L_0x0449
            r2 = r9
            androidx.appcompat.widget.LinearLayoutCompat r2 = (androidx.appcompat.widget.LinearLayoutCompat) r2
            r1.r(r2, r10)
            goto L_0x04ab
        L_0x0449:
            boolean r2 = r9 instanceof android.widget.LinearLayout
            if (r2 == 0) goto L_0x0454
            r2 = r9
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r1.n(r2, r10)
            goto L_0x04ab
        L_0x0454:
            boolean r2 = r9 instanceof androidx.cardview.widget.CardView
            if (r2 == 0) goto L_0x045f
            r2 = r9
            androidx.cardview.widget.CardView r2 = (androidx.cardview.widget.CardView) r2
            r1.u(r2, r10)
            goto L_0x04ab
        L_0x045f:
            boolean r2 = r9 instanceof com.google.android.material.bottomnavigation.BottomNavigationView
            if (r2 == 0) goto L_0x046a
            r2 = r9
            com.google.android.material.bottomnavigation.BottomNavigationView r2 = (com.google.android.material.bottomnavigation.BottomNavigationView) r2
            r1.y(r2, r10)
            goto L_0x04ab
        L_0x046a:
            boolean r2 = r9 instanceof android.widget.SeekBar
            if (r2 == 0) goto L_0x0475
            r2 = r9
            android.widget.SeekBar r2 = (android.widget.SeekBar) r2
            r1.p(r2, r10)
            goto L_0x04ab
        L_0x0475:
            boolean r2 = r9 instanceof android.widget.ProgressBar
            if (r2 == 0) goto L_0x0480
            r2 = r9
            android.widget.ProgressBar r2 = (android.widget.ProgressBar) r2
            r1.o(r2, r10)
            goto L_0x04ab
        L_0x0480:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.CircularTimeBar
            if (r2 == 0) goto L_0x048b
            r2 = r9
            com.pokerstars.casinog.views.CircularTimeBar r2 = (com.pokerstars.casinog.views.CircularTimeBar) r2
            r1.D(r2, r10)
            goto L_0x04ab
        L_0x048b:
            boolean r2 = r9 instanceof androidx.constraintlayout.widget.Guideline
            if (r2 == 0) goto L_0x0496
            r2 = r9
            androidx.constraintlayout.widget.Guideline r2 = (androidx.constraintlayout.widget.Guideline) r2
            r1.w(r2, r10)
            goto L_0x04ab
        L_0x0496:
            boolean r2 = r9 instanceof com.google.android.material.tabs.TabLayout
            if (r2 == 0) goto L_0x04a1
            r2 = r9
            com.google.android.material.tabs.TabLayout r2 = (com.google.android.material.tabs.TabLayout) r2
            r1.z(r2, r10)
            goto L_0x04ab
        L_0x04a1:
            boolean r2 = r9 instanceof androidx.appcompat.widget.Toolbar
            if (r2 == 0) goto L_0x04ab
            r2 = r9
            androidx.appcompat.widget.Toolbar r2 = (androidx.appcompat.widget.Toolbar) r2
            r1.t(r2, r10)
        L_0x04ab:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.MfSelectionView
            if (r2 == 0) goto L_0x04b3
            K(r9, r10)
            goto L_0x04dd
        L_0x04b3:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.MfCountryPickerView
            if (r2 == 0) goto L_0x04bb
            K(r9, r10)
            goto L_0x04dd
        L_0x04bb:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.MfErrorView
            if (r2 == 0) goto L_0x04c3
            K(r9, r10)
            goto L_0x04dd
        L_0x04c3:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.MfInfoLabelView
            if (r2 == 0) goto L_0x04cb
            K(r9, r10)
            goto L_0x04dd
        L_0x04cb:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.MfSwitchView
            if (r2 == 0) goto L_0x04d3
            K(r9, r10)
            goto L_0x04dd
        L_0x04d3:
            boolean r2 = r9 instanceof com.pokerstars.casinog.views.LiveCasinoBannerView
            if (r2 == 0) goto L_0x04dd
            r2 = r9
            com.pokerstars.casinog.views.LiveCasinoBannerView r2 = (com.pokerstars.casinog.views.LiveCasinoBannerView) r2
            r1.G(r2, r10)
        L_0x04dd:
            if (r0 == 0) goto L_0x04e2
            r9.invalidate()
        L_0x04e2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.d.h(android.view.View, com.google.gson.JsonElement):void");
    }

    private final CharSequence h0(JsonObject jsonObject, String str) {
        String str2;
        String g10 = g(jsonObject.get(str));
        if (jsonObject.has("textSubstitution1")) {
            str2 = g(jsonObject.get("textSubstitution1"));
        } else {
            str2 = "";
        }
        return z2.f31909a.u(g10, str2);
    }

    public static final void i(View view, JsonObject jsonObject, @NotNull String str) {
        if (view != null && jsonObject != null && jsonObject.has(str)) {
            h(view, jsonObject.getAsJsonObject(str));
        }
    }

    private final void j(Button button, JsonObject jsonObject) {
        q(button, jsonObject);
    }

    private final int j0(String str, Resources resources, String str2) {
        HashMap<String, Integer> hashMap = f30692b;
        if (hashMap.containsKey(str)) {
            Integer num = hashMap.get(str);
            if (num == null) {
                num = 0;
            }
            return num.intValue();
        }
        int identifier = resources.getIdentifier(str, TtmlNode.ATTR_ID, str2);
        if (identifier > 0) {
            hashMap.put(str, Integer.valueOf(identifier));
        }
        return identifier;
    }

    private final void k(CheckBox checkBox, JsonObject jsonObject) {
        q(checkBox, jsonObject);
    }

    private final StateListDrawable k0(int i10, int i11) {
        return l0(new ColorDrawable(i10), new ColorDrawable(i11));
    }

    private final void l(EditText editText, JsonObject jsonObject) {
        q(editText, jsonObject);
        if (jsonObject.has("color-hint")) {
            editText.setHintTextColor(c0(jsonObject.get("color-hint")));
        }
    }

    private final StateListDrawable l0(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    private final void m(ImageView imageView, JsonObject jsonObject) {
        if ((imageView.getLayoutParams() instanceof RelativeLayout.LayoutParams) && jsonObject.has("gap")) {
            int f02 = f0(w1.O(jsonObject.get("gap"), "0dp"));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.setMargins(0, 0, f02, 0);
            if (layoutParams.getRules()[20] == -1) {
                imageView.setLayoutParams(layoutParams);
            }
            imageView.invalidate();
        }
        if (jsonObject.has("tint")) {
            imageView.setColorFilter(c0(jsonObject.get("tint")));
        }
        if (jsonObject.has("uri-normal")) {
            m0(imageView, w1.O(jsonObject.get("uri-normal"), ""), w1.O(jsonObject.get("uri-pressed"), ""));
        }
        if (jsonObject.has("uri-background")) {
            String O = w1.O(jsonObject.get("uri-background"), "");
            if (r.R(O, "&", false, 2, (Object) null)) {
                u.i().m(o0.m(O)).g().a().k(imageView);
            }
        }
        if (jsonObject.has("radius")) {
            String g10 = g(jsonObject.get("radius"));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius((float) f0(g10));
            imageView.setBackground(gradientDrawable);
            imageView.setClipToOutline(true);
        }
        if (jsonObject.has("scaleType")) {
            String upperCase = w1.O(jsonObject.get("scaleType"), "").toUpperCase(Locale.ROOT);
            try {
                imageView.setScaleType(ImageView.ScaleType.valueOf(upperCase));
            } catch (IllegalArgumentException e10) {
                d1.f(e10);
                a3.R(a3.f30956a, this, com.pokerstars.mf.f.STYLE, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(upperCase), 6, (Object) null);
            }
        }
        if (jsonObject.has("adjustBounds")) {
            boolean I = w1.I(jsonObject.get("adjustBounds"), false);
            try {
                imageView.setAdjustViewBounds(I);
            } catch (IllegalArgumentException e11) {
                d1.f(e11);
                a3.R(a3.f30956a, this, com.pokerstars.mf.f.STYLE, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(I), 6, (Object) null);
            }
        }
    }

    private final void n(LinearLayout linearLayout, JsonObject jsonObject) {
        int i10 = 0;
        String str = null;
        int R = R(this, jsonObject, 0, 2, (Object) null);
        if (R != 0) {
            linearLayout.setGravity(R);
        }
        if (jsonObject.has("dividerPadding")) {
            linearLayout.setDividerPadding(f0(w1.O(jsonObject.get("dividerPadding"), SessionDescription.SUPPORTED_SDP_VERSION)));
        }
        if (jsonObject.has("orientation")) {
            String z10 = w1.z(jsonObject, "orientation");
            if (z10 != null) {
                str = z10.toLowerCase(Locale.ROOT);
            }
            if (Intrinsics.a(str, "vertical")) {
                i10 = 1;
            } else {
                Intrinsics.a(str, "horizontal");
            }
            linearLayout.setOrientation(i10);
        }
    }

    /* access modifiers changed from: private */
    public final void n0(View view, Drawable drawable) {
        if (view instanceof ImageView) {
            ((ImageView) view).setImageDrawable(drawable);
        } else {
            view.setBackground(drawable);
        }
    }

    private final void o(ProgressBar progressBar, JsonObject jsonObject) {
        String N;
        int m10;
        if (jsonObject.has("progressDrawable") && (N = w1.N(jsonObject.get("progressDrawable"))) != null && r.R(N, "&", false, 2, (Object) null) && (m10 = o0.m(N)) > 0) {
            progressBar.setProgressDrawable(androidx.core.content.a.getDrawable(progressBar.getContext(), m10));
        }
        if (jsonObject.has("progressTint")) {
            int c02 = c0(jsonObject.get("progressTint"));
            Drawable progressDrawable = progressBar.getProgressDrawable();
            if (Build.VERSION.SDK_INT >= 29) {
                progressDrawable.setColorFilter(new BlendModeColorFilter(c02, BlendMode.SRC_IN));
            } else {
                progressDrawable.setColorFilter(c02, PorterDuff.Mode.SRC_IN);
            }
            progressBar.setProgressDrawable(progressDrawable);
        }
    }

    private final void o0(View view, JsonObject jsonObject, String str, boolean z10) {
        int i10;
        Integer Y = Y(jsonObject, str);
        if (Y != null) {
            Y.intValue();
            if (view.getLayoutParams() == null) {
                int i11 = -2;
                if (z10) {
                    i10 = Y.intValue();
                } else {
                    i10 = -2;
                }
                if (!z10) {
                    i11 = Y.intValue();
                }
                view.setLayoutParams(new ViewGroup.LayoutParams(i10, i11));
            } else if (z10) {
                view.getLayoutParams().width = Y.intValue();
            } else {
                view.getLayoutParams().height = Y.intValue();
            }
            view.invalidate();
        }
    }

    private final void p(SeekBar seekBar, JsonObject jsonObject) {
        String N;
        int m10;
        o(seekBar, jsonObject);
        if (jsonObject.has("thumb") && (N = w1.N(jsonObject.get("thumb"))) != null && r.R(N, "&", false, 2, (Object) null) && (m10 = o0.m(N)) > 0) {
            seekBar.setThumb(androidx.core.content.a.getDrawable(seekBar.getContext(), m10));
        }
    }

    private final void p0(View view, String str, int i10) {
        g gVar = new g(view, i10);
        f30693c.add(gVar);
        Z(gVar, str, view.getContext());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void q(android.widget.TextView r20, com.google.gson.JsonObject r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            java.lang.String r3 = "text"
            boolean r4 = r2.has(r3)
            if (r4 == 0) goto L_0x0015
            java.lang.CharSequence r3 = r0.h0(r2, r3)
            r1.setText(r3)
        L_0x0015:
            java.lang.String r3 = "color"
            boolean r4 = r2.has(r3)
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L_0x00de
            com.google.gson.JsonElement r3 = r2.get(r3)
            int r3 = r0.c0(r3)
            java.lang.String r4 = "color-pressed"
            boolean r8 = r2.has(r4)
            java.lang.String r9 = "color-disabled"
            boolean r10 = r2.has(r9)
            java.lang.String r11 = "color-selected"
            boolean r12 = r2.has(r11)
            java.lang.String r13 = "color-checked"
            boolean r14 = r2.has(r13)
            java.lang.String r15 = "color-activated"
            boolean r16 = r2.has(r15)
            if (r8 != 0) goto L_0x0052
            if (r10 != 0) goto L_0x0052
            if (r12 == 0) goto L_0x004d
            goto L_0x0052
        L_0x004d:
            r1.setTextColor(r3)
            goto L_0x00de
        L_0x0052:
            if (r8 == 0) goto L_0x005d
            com.google.gson.JsonElement r4 = r2.get(r4)
            int r4 = r0.c0(r4)
            goto L_0x005e
        L_0x005d:
            r4 = r3
        L_0x005e:
            if (r10 == 0) goto L_0x0069
            com.google.gson.JsonElement r8 = r2.get(r9)
            int r8 = r0.c0(r8)
            goto L_0x006a
        L_0x0069:
            r8 = r3
        L_0x006a:
            if (r12 == 0) goto L_0x0075
            com.google.gson.JsonElement r9 = r2.get(r11)
            int r9 = r0.c0(r9)
            goto L_0x0076
        L_0x0075:
            r9 = r4
        L_0x0076:
            if (r14 == 0) goto L_0x0081
            com.google.gson.JsonElement r10 = r2.get(r13)
            int r10 = r0.c0(r10)
            goto L_0x0082
        L_0x0081:
            r10 = r4
        L_0x0082:
            if (r16 == 0) goto L_0x008d
            com.google.gson.JsonElement r11 = r2.get(r15)
            int r11 = r0.c0(r11)
            goto L_0x008e
        L_0x008d:
            r11 = r3
        L_0x008e:
            android.content.res.ColorStateList r12 = new android.content.res.ColorStateList
            r13 = 6
            int[][] r14 = new int[r13][]
            int[] r15 = new int[r6]
            r16 = 16842919(0x10100a7, float:2.3694026E-38)
            r15[r7] = r16
            r14[r7] = r15
            int[] r15 = new int[r6]
            r16 = 16842913(0x10100a1, float:2.369401E-38)
            r15[r7] = r16
            r14[r6] = r15
            int[] r15 = new int[r6]
            r16 = 16842912(0x10100a0, float:2.3694006E-38)
            r15[r7] = r16
            r14[r5] = r15
            int[] r15 = new int[r6]
            r16 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            r15[r7] = r16
            r16 = 3
            r14[r16] = r15
            int[] r15 = new int[r6]
            r17 = 16843518(0x10102fe, float:2.3695705E-38)
            r15[r7] = r17
            r17 = 4
            r14[r17] = r15
            int[] r15 = new int[r7]
            r18 = 5
            r14[r18] = r15
            int[] r13 = new int[r13]
            r13[r7] = r4
            r13[r6] = r9
            r13[r5] = r10
            r13[r16] = r8
            r13[r17] = r11
            r13[r18] = r3
            r12.<init>(r14, r13)
            r1.setTextColor(r12)
        L_0x00de:
            java.lang.String r3 = "textColorLink"
            boolean r4 = r2.has(r3)
            if (r4 == 0) goto L_0x00f1
            com.google.gson.JsonElement r3 = r2.get(r3)
            int r3 = r0.c0(r3)
            r1.setLinkTextColor(r3)
        L_0x00f1:
            java.lang.String r3 = "fontSize"
            com.google.gson.JsonElement r3 = r2.get(r3)
            com.pokerstars.casinog.views.d$a r3 = r0.T(r3)
            float r4 = r3.b()
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x0107
            r4 = 1
            goto L_0x0108
        L_0x0107:
            r4 = 0
        L_0x0108:
            r4 = r4 ^ r6
            if (r4 == 0) goto L_0x0118
            com.pokerstars.mpbba.api.utils.SizeType r9 = r3.c()
            int r9 = r9.typedValue
            float r10 = r3.b()
            r1.setTextSize(r9, r10)
        L_0x0118:
            java.lang.String r9 = "fontSize-min"
            boolean r10 = r2.has(r9)
            java.lang.String r11 = "fontSize-max"
            if (r10 != 0) goto L_0x0128
            boolean r10 = r2.has(r11)
            if (r10 == 0) goto L_0x01ad
        L_0x0128:
            if (r4 == 0) goto L_0x012f
            float r10 = r3.b()
            goto L_0x0131
        L_0x012f:
            r10 = 1082130432(0x40800000, float:4.0)
        L_0x0131:
            if (r4 == 0) goto L_0x0138
            float r4 = r3.b()
            goto L_0x013a
        L_0x0138:
            r4 = 1109393408(0x42200000, float:40.0)
        L_0x013a:
            boolean r12 = r2.has(r9)
            if (r12 == 0) goto L_0x0149
            com.google.gson.JsonElement r9 = r2.get(r9)
            com.pokerstars.casinog.views.d$a r9 = r0.T(r9)
            goto L_0x0152
        L_0x0149:
            com.pokerstars.casinog.views.d$a r9 = new com.pokerstars.casinog.views.d$a
            com.pokerstars.mpbba.api.utils.SizeType r12 = r3.c()
            r9.<init>(r10, r12)
        L_0x0152:
            boolean r10 = r2.has(r11)
            if (r10 == 0) goto L_0x0161
            com.google.gson.JsonElement r3 = r2.get(r11)
            com.pokerstars.casinog.views.d$a r3 = r0.T(r3)
            goto L_0x016b
        L_0x0161:
            com.pokerstars.casinog.views.d$a r10 = new com.pokerstars.casinog.views.d$a
            com.pokerstars.mpbba.api.utils.SizeType r3 = r3.c()
            r10.<init>(r4, r3)
            r3 = r10
        L_0x016b:
            float r4 = r9.b()
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x0175
            r4 = 1
            goto L_0x0176
        L_0x0175:
            r4 = 0
        L_0x0176:
            if (r4 != 0) goto L_0x01ad
            float r4 = r3.b()
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x0182
            r4 = 1
            goto L_0x0183
        L_0x0182:
            r4 = 0
        L_0x0183:
            if (r4 != 0) goto L_0x01ad
            java.lang.String r4 = "fontSize-step"
            com.google.gson.JsonElement r4 = r2.get(r4)
            java.lang.String r8 = "1px"
            java.lang.String r4 = com.pokerstars.mf.w1.O(r4, r8)
            int r4 = r0.f0(r4)
            android.content.Context r8 = r20.getContext()
            int r8 = r9.a(r8)
            android.content.Context r9 = r20.getContext()
            int r3 = r3.a(r9)
            if (r3 > r8) goto L_0x01aa
            int r3 = r4 * 2
            int r3 = r3 + r8
        L_0x01aa:
            androidx.core.widget.t.h(r1, r8, r3, r4, r7)
        L_0x01ad:
            java.lang.String r3 = "font"
            com.google.gson.JsonElement r3 = r2.get(r3)
            java.lang.String r3 = com.pokerstars.mf.w1.N(r3)
            if (r3 == 0) goto L_0x01c6
            com.pokerstars.casinog.views.d r4 = f30691a
            android.content.Context r8 = r20.getContext()
            android.graphics.Typeface r3 = r4.i0(r3, r8)
            r1.setTypeface(r3)
        L_0x01c6:
            java.lang.String r3 = "link-color"
            boolean r4 = r2.has(r3)
            if (r4 == 0) goto L_0x01d9
            com.google.gson.JsonElement r3 = r2.get(r3)
            int r3 = r0.c0(r3)
            r1.setLinkTextColor(r3)
        L_0x01d9:
            java.lang.String r3 = "ellipsize"
            boolean r4 = r2.has(r3)
            r8 = 0
            if (r4 == 0) goto L_0x022e
            com.google.gson.JsonElement r3 = r2.get(r3)
            java.lang.String r3 = com.pokerstars.mf.w1.N(r3)
            if (r3 == 0) goto L_0x022e
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            int r4 = r3.hashCode()
            switch(r4) {
                case -1074341483: goto L_0x021e;
                case 100571: goto L_0x0212;
                case 109757538: goto L_0x0206;
                case 839444514: goto L_0x01fa;
                default: goto L_0x01f9;
            }
        L_0x01f9:
            goto L_0x022a
        L_0x01fa:
            java.lang.String r4 = "marquee"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0203
            goto L_0x022a
        L_0x0203:
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.MARQUEE
            goto L_0x022b
        L_0x0206:
            java.lang.String r4 = "start"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x020f
            goto L_0x022a
        L_0x020f:
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.START
            goto L_0x022b
        L_0x0212:
            java.lang.String r4 = "end"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x021b
            goto L_0x022a
        L_0x021b:
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.END
            goto L_0x022b
        L_0x021e:
            java.lang.String r4 = "middle"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0227
            goto L_0x022a
        L_0x0227:
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.MIDDLE
            goto L_0x022b
        L_0x022a:
            r3 = r8
        L_0x022b:
            r1.setEllipsize(r3)
        L_0x022e:
            java.lang.String r3 = "lines"
            com.google.gson.JsonElement r3 = r2.get(r3)
            r4 = -1
            int r3 = com.pokerstars.mf.w1.K(r3, r4)
            if (r3 == r4) goto L_0x023e
            r1.setLines(r3)
        L_0x023e:
            java.lang.String r3 = "maxLines"
            com.google.gson.JsonElement r3 = r2.get(r3)
            int r3 = com.pokerstars.mf.w1.K(r3, r4)
            if (r3 == r4) goto L_0x024d
            r1.setMaxLines(r3)
        L_0x024d:
            java.lang.String r3 = "lineSpacing"
            com.google.gson.JsonElement r3 = r2.get(r3)
            int r3 = com.pokerstars.mf.w1.K(r3, r4)
            if (r3 == r4) goto L_0x026f
            float r3 = (float) r3
            android.content.Context r4 = r20.getContext()
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r3 = android.util.TypedValue.applyDimension(r6, r3, r4)
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.setLineSpacing(r3, r4)
        L_0x026f:
            java.lang.String r3 = "textAllCaps"
            boolean r3 = r2.has(r3)
            if (r3 == 0) goto L_0x0284
            java.lang.String r3 = "textAllCaps"
            com.google.gson.JsonElement r3 = r2.get(r3)
            boolean r3 = com.pokerstars.mf.w1.I(r3, r7)
            r1.setAllCaps(r3)
        L_0x0284:
            java.lang.String r3 = "fontFamily"
            boolean r3 = r2.has(r3)
            if (r3 == 0) goto L_0x029d
            java.lang.String r3 = "fontFamily"
            com.google.gson.JsonElement r3 = r2.get(r3)
            java.lang.String r3 = com.pokerstars.mf.w1.N(r3)
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r7)
            r1.setTypeface(r3)
        L_0x029d:
            java.lang.String r3 = "textStyle"
            r0.N(r1, r2, r3)
            java.lang.String r3 = "underline"
            com.google.gson.JsonElement r3 = r2.get(r3)
            boolean r3 = com.pokerstars.mf.w1.I(r3, r7)
            if (r3 == 0) goto L_0x02b8
            int r3 = r20.getPaintFlags()
            r3 = r3 | 8
            r1.setPaintFlags(r3)
            goto L_0x02c1
        L_0x02b8:
            int r3 = r20.getPaintFlags()
            r3 = r3 & -9
            r1.setPaintFlags(r3)
        L_0x02c1:
            java.lang.String r3 = "padding-icon"
            boolean r3 = r2.has(r3)
            if (r3 == 0) goto L_0x02dc
            java.lang.String r3 = "padding-icon"
            com.google.gson.JsonElement r3 = r2.get(r3)
            java.lang.String r4 = "0"
            java.lang.String r3 = com.pokerstars.mf.w1.O(r3, r4)
            int r3 = r0.f0(r3)
            r1.setCompoundDrawablePadding(r3)
        L_0x02dc:
            int r3 = R(r0, r2, r7, r5, r8)
            if (r3 == 0) goto L_0x02e5
            r1.setGravity(r3)
        L_0x02e5:
            java.lang.String r3 = "removeDrawables"
            com.google.gson.JsonElement r3 = r2.get(r3)
            boolean r3 = com.pokerstars.mf.w1.I(r3, r7)
            if (r3 == 0) goto L_0x0308
            android.graphics.drawable.Drawable[] r3 = r20.getCompoundDrawables()
            int r4 = r3.length
            r9 = 0
            r10 = 0
        L_0x02f8:
            if (r9 >= r4) goto L_0x0303
            r11 = r3[r9]
            if (r11 == 0) goto L_0x0300
            int r10 = r10 + 1
        L_0x0300:
            int r9 = r9 + 1
            goto L_0x02f8
        L_0x0303:
            if (r10 <= 0) goto L_0x0308
            r1.setCompoundDrawables(r8, r8, r8, r8)
        L_0x0308:
            java.lang.String r3 = "icon-left-normal"
            boolean r3 = r2.has(r3)
            if (r3 == 0) goto L_0x034e
            java.lang.String r3 = "icon-left-normal"
            com.google.gson.JsonElement r3 = r2.get(r3)
            java.lang.String r3 = r0.g(r3)
            java.lang.String r4 = "&"
            boolean r4 = kotlin.text.r.R(r3, r4, r7, r5, r8)
            if (r4 == 0) goto L_0x032c
            int r3 = we.o0.m(r3)
            if (r3 <= 0) goto L_0x034e
            r1.setCompoundDrawablesWithIntrinsicBounds(r3, r7, r7, r7)
            goto L_0x034e
        L_0x032c:
            java.lang.String r4 = "icon-left-pressed"
            boolean r4 = r2.has(r4)
            if (r4 == 0) goto L_0x034b
            java.lang.String r4 = "icon-left-pressed"
            com.google.gson.JsonElement r4 = r2.get(r4)
            java.lang.String r4 = r0.g(r4)
            r8 = -16842908(0xfffffffffefeff64, float:-1.6947499E38)
            r0.q0(r1, r3, r7, r8)
            r3 = 16842908(0x101009c, float:2.3693995E-38)
            r0.q0(r1, r4, r7, r3)
            goto L_0x034e
        L_0x034b:
            r0.q0(r1, r3, r7, r7)
        L_0x034e:
            java.lang.String r3 = "hyphenationFrequency"
            boolean r3 = r2.has(r3)
            if (r3 == 0) goto L_0x0385
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 22
            if (r3 <= r4) goto L_0x0385
            java.lang.String r3 = "hyphenationFrequency"
            com.google.gson.JsonElement r3 = r2.get(r3)
            java.lang.String r3 = com.pokerstars.mf.w1.N(r3)
            if (r3 == 0) goto L_0x0385
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.String r4 = "full"
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r3, r4)
            if (r4 == 0) goto L_0x0377
            goto L_0x0382
        L_0x0377:
            java.lang.String r4 = "normal"
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r4)
            if (r3 == 0) goto L_0x0381
            r5 = 1
            goto L_0x0382
        L_0x0381:
            r5 = 0
        L_0x0382:
            r1.setHyphenationFrequency(r5)
        L_0x0385:
            java.lang.String r3 = "drawableStart"
            boolean r3 = r2.has(r3)
            if (r3 != 0) goto L_0x03a5
            java.lang.String r3 = "drawableEnd"
            boolean r3 = r2.has(r3)
            if (r3 != 0) goto L_0x03a5
            java.lang.String r3 = "drawableTop"
            boolean r3 = r2.has(r3)
            if (r3 != 0) goto L_0x03a5
            java.lang.String r3 = "drawableBottom"
            boolean r3 = r2.has(r3)
            if (r3 == 0) goto L_0x03f0
        L_0x03a5:
            java.lang.String r3 = "drawableStart"
            com.google.gson.JsonElement r3 = r2.get(r3)
            java.lang.String r3 = com.pokerstars.mf.w1.N(r3)
            android.content.Context r4 = r20.getContext()
            android.graphics.drawable.Drawable r3 = r0.W(r1, r3, r4)
            java.lang.String r4 = "drawableEnd"
            com.google.gson.JsonElement r4 = r2.get(r4)
            java.lang.String r4 = com.pokerstars.mf.w1.N(r4)
            android.content.Context r5 = r20.getContext()
            android.graphics.drawable.Drawable r4 = r0.W(r1, r4, r5)
            java.lang.String r5 = "drawableTop"
            com.google.gson.JsonElement r5 = r2.get(r5)
            java.lang.String r5 = com.pokerstars.mf.w1.N(r5)
            android.content.Context r6 = r20.getContext()
            android.graphics.drawable.Drawable r5 = r0.W(r1, r5, r6)
            java.lang.String r6 = "drawableBottom"
            com.google.gson.JsonElement r6 = r2.get(r6)
            java.lang.String r6 = com.pokerstars.mf.w1.N(r6)
            android.content.Context r7 = r20.getContext()
            android.graphics.drawable.Drawable r6 = r0.W(r1, r6, r7)
            r1.setCompoundDrawablesWithIntrinsicBounds(r3, r5, r4, r6)
        L_0x03f0:
            java.lang.String r3 = "letterSpacing"
            boolean r3 = r2.has(r3)
            if (r3 == 0) goto L_0x0402
            r3 = 0
            java.lang.String r4 = "letterSpacing"
            float r2 = com.pokerstars.mf.w1.q(r2, r4, r3)
            r1.setLetterSpacing(r2)
        L_0x0402:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.d.q(android.widget.TextView, com.google.gson.JsonObject):void");
    }

    private final void q0(TextView textView, String str, int i10, int i11) {
        h hVar = new h(textView, i11, i10);
        f30693c.add(hVar);
        Z(hVar, str, textView.getContext());
    }

    private final void r(LinearLayoutCompat linearLayoutCompat, JsonObject jsonObject) {
        int i10 = 0;
        String str = null;
        int R = R(this, jsonObject, 0, 2, (Object) null);
        if (R != 0) {
            linearLayoutCompat.setGravity(R);
        }
        if (jsonObject.has("dividerPadding")) {
            linearLayoutCompat.setDividerPadding(f0(w1.O(jsonObject.get("dividerPadding"), SessionDescription.SUPPORTED_SDP_VERSION)));
        }
        if (jsonObject.has("orientation")) {
            String z10 = w1.z(jsonObject, "orientation");
            if (z10 != null) {
                str = z10.toLowerCase(Locale.ROOT);
            }
            if (Intrinsics.a(str, "vertical")) {
                i10 = 1;
            } else {
                Intrinsics.a(str, "horizontal");
            }
            linearLayoutCompat.setOrientation(i10);
        }
    }

    private final void s(SwitchCompat switchCompat, JsonObject jsonObject) {
        String N;
        int m10;
        q(switchCompat, jsonObject);
        if (jsonObject.has("switchPadding")) {
            switchCompat.setSwitchPadding(f0(w1.O(jsonObject.get("switchPadding"), "0dp")));
        }
        if (jsonObject.has("thumb") && (N = w1.N(jsonObject.get("thumb"))) != null && r.R(N, "&", false, 2, (Object) null) && (m10 = o0.m(N)) > 0) {
            switchCompat.setThumbDrawable(androidx.core.content.a.getDrawable(switchCompat.getContext(), m10));
        }
        if (jsonObject.has("thumbTint")) {
            switchCompat.setThumbTintList(new ColorStateList(new int[][]{new int[0]}, new int[]{c0(jsonObject.get("thumbTint"))}));
        }
        if (jsonObject.has("trackTint")) {
            switchCompat.setTrackTintList(new ColorStateList(new int[][]{new int[0]}, new int[]{c0(jsonObject.get("trackTint"))}));
        }
    }

    private final void t(Toolbar toolbar, JsonObject jsonObject) {
        boolean z10;
        String N = w1.N(jsonObject.get(StyleConstants.PropertyNames.FONT));
        if (N != null) {
            Typeface i02 = f30691a.i0(N, toolbar.getContext());
            CharSequence title = toolbar.getTitle();
            if (title == null || title.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                toolbar.setTitle((CharSequence) "font_hack");
            }
            int childCount = toolbar.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = toolbar.getChildAt(i10);
                if ((childAt instanceof TextView) && !Intrinsics.a(childAt.getTag(), N)) {
                    ((TextView) childAt).setTypeface(i02);
                }
            }
            if (Intrinsics.a(toolbar.getTitle(), "font_hack")) {
                toolbar.setTitle((CharSequence) "");
            }
        }
    }

    private final void u(CardView cardView, JsonObject jsonObject) {
        if (jsonObject.has("radius")) {
            cardView.setRadius((float) f0(g(jsonObject.get("radius"))));
        }
        if (cardView instanceof MaterialCardView) {
            if (jsonObject.has("strokeWidth")) {
                ((MaterialCardView) cardView).setStrokeWidth(f0(g(jsonObject.get("strokeWidth"))));
            }
            if (jsonObject.has("strokeColor")) {
                ((MaterialCardView) cardView).setStrokeColor(c0(jsonObject.get("strokeColor")));
            }
        }
        if (jsonObject.has("elevation")) {
            cardView.setCardElevation((float) f0(w1.O(jsonObject.get("elevation"), "")));
        }
    }

    private final void v(ConstraintLayout constraintLayout, JsonObject jsonObject) {
        int K = w1.K(jsonObject.get("minWidth"), -1);
        if (K != -1) {
            constraintLayout.setMinWidth(g0.e(constraintLayout.getContext(), (float) K));
        }
        int K2 = w1.K(jsonObject.get("maxWidth"), -1);
        if (K2 != -1) {
            constraintLayout.setMaxWidth(g0.e(constraintLayout.getContext(), (float) K2));
        }
    }

    private final void w(Guideline guideline, JsonObject jsonObject) {
        if (jsonObject.has("layout_constraintGuide_percent")) {
            ((ConstraintLayout.b) guideline.getLayoutParams()).f3647c = w1.J(jsonObject.get("layout_constraintGuide_percent"), 1.0f);
            guideline.invalidate();
        }
    }

    private final void y(BottomNavigationView bottomNavigationView, JsonObject jsonObject) {
        ColorStateList P = P(jsonObject, "itemIconTint", "itemIconTint-pressed");
        if (P != null) {
            bottomNavigationView.setItemIconTintList(P);
        }
        ColorStateList P2 = P(jsonObject, "itemTextColor", "itemTextColor-pressed");
        if (P2 != null) {
            bottomNavigationView.setItemTextColor(P2);
        }
    }

    private final void z(TabLayout tabLayout, JsonObject jsonObject) {
        Integer num;
        Integer num2;
        Integer num3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if (jsonObject.has("tabIndicatorColor")) {
            tabLayout.setSelectedTabIndicatorColor(c0(jsonObject.get("tabIndicatorColor")));
        }
        if (jsonObject.has("tabSelectedTextColor") && jsonObject.has("tabTextColor")) {
            tabLayout.setTabTextColors(c0(jsonObject.get("tabTextColor")), c0(jsonObject.get("tabSelectedTextColor")));
        }
        if (jsonObject.has("tabMinWidth")) {
            tabLayout.setMinimumWidth(f0(g(jsonObject.get("tabMinWidth"))));
        }
        if (jsonObject.has("tabGravity")) {
            String lowerCase = g(jsonObject.get("tabGravity")).toLowerCase(Locale.ROOT);
            if (!Intrinsics.a(lowerCase, "fill") && Intrinsics.a(lowerCase, TtmlNode.CENTER)) {
                i14 = 1;
            } else {
                i14 = 0;
            }
            tabLayout.setTabGravity(i14);
        }
        Integer num4 = null;
        if (jsonObject.has("tabPaddingStart")) {
            num = Integer.valueOf(f0(g(jsonObject.get("tabPaddingStart"))));
        } else {
            num = null;
        }
        if (jsonObject.has("tabPaddingTop")) {
            num2 = Integer.valueOf(f0(g(jsonObject.get("tabPaddingTop"))));
        } else {
            num2 = null;
        }
        if (jsonObject.has("tabPaddingEnd")) {
            num3 = Integer.valueOf(f0(g(jsonObject.get("tabPaddingEnd"))));
        } else {
            num3 = null;
        }
        if (jsonObject.has("tabPaddingBottom")) {
            num4 = Integer.valueOf(f0(g(jsonObject.get("tabPaddingBottom"))));
        }
        if (num != null || num2 != null || (num3 != null && num4 != null)) {
            ViewGroup viewGroup = (ViewGroup) tabLayout.getChildAt(0);
            int childCount = viewGroup.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = viewGroup.getChildAt(i15);
                if (childAt != null) {
                    if (num != null) {
                        i10 = num.intValue();
                    } else {
                        i10 = childAt.getPaddingStart();
                    }
                    if (num3 != null) {
                        i11 = num3.intValue();
                    } else {
                        i11 = childAt.getPaddingEnd();
                    }
                    if (num2 != null) {
                        i12 = num2.intValue();
                    } else {
                        i12 = viewGroup.getPaddingTop();
                    }
                    if (num4 != null) {
                        i13 = num4.intValue();
                    } else {
                        i13 = childAt.getPaddingBottom();
                    }
                    childAt.setPadding(i10, i12, i11, i13);
                }
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003c, code lost:
        if (r0.equals(com.google.android.exoplayer2.text.ttml.TtmlNode.END) == false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003f, code lost:
        r6 = r6 | 8388613;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004e, code lost:
        r6 = r6 | 8388611;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0025, code lost:
        r0 = r0.equals(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0030, code lost:
        if (r0.equals(com.google.android.exoplayer2.text.ttml.TtmlNode.RIGHT) != false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Q(@org.jetbrains.annotations.NotNull com.google.gson.JsonObject r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "horizontal-gravity"
            boolean r1 = r5.has(r0)
            java.lang.String r2 = "center"
            if (r1 == 0) goto L_0x004f
            com.google.gson.JsonElement r0 = r5.get(r0)
            java.lang.String r0 = r4.g(r0)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            int r1 = r0.hashCode()
            r3 = 8388611(0x800003, float:1.1754948E-38)
            switch(r1) {
                case -1364013995: goto L_0x0044;
                case 100571: goto L_0x0036;
                case 3317767: goto L_0x0033;
                case 108511772: goto L_0x002a;
                case 109757538: goto L_0x0023;
                default: goto L_0x0022;
            }
        L_0x0022:
            goto L_0x004e
        L_0x0023:
            java.lang.String r1 = "start"
        L_0x0025:
            boolean r0 = r0.equals(r1)
            goto L_0x004e
        L_0x002a:
            java.lang.String r1 = "right"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x004e
            goto L_0x003f
        L_0x0033:
            java.lang.String r1 = "left"
            goto L_0x0025
        L_0x0036:
            java.lang.String r1 = "end"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003f
            goto L_0x004e
        L_0x003f:
            r0 = 8388613(0x800005, float:1.175495E-38)
            r6 = r6 | r0
            goto L_0x004f
        L_0x0044:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x004b
            goto L_0x004e
        L_0x004b:
            r6 = r6 | 1
            goto L_0x004f
        L_0x004e:
            r6 = r6 | r3
        L_0x004f:
            java.lang.String r0 = "vertical-gravity"
            boolean r1 = r5.has(r0)
            if (r1 == 0) goto L_0x0098
            com.google.gson.JsonElement r5 = r5.get(r0)
            java.lang.String r5 = r4.g(r5)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r5 = r5.toLowerCase(r0)
            int r0 = r5.hashCode()
            r1 = -1383228885(0xffffffffad8d9a2b, float:-1.6098308E-11)
            if (r0 == r1) goto L_0x008f
            r1 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r0 == r1) goto L_0x0085
            r1 = 115029(0x1c155, float:1.6119E-40)
            if (r0 == r1) goto L_0x0079
            goto L_0x0095
        L_0x0079:
            java.lang.String r0 = "top"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0082
            goto L_0x0095
        L_0x0082:
            r5 = r6 | 48
            goto L_0x0097
        L_0x0085:
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x008c
            goto L_0x0095
        L_0x008c:
            r5 = r6 | 16
            goto L_0x0097
        L_0x008f:
            java.lang.String r0 = "bottom"
            boolean r5 = r5.equals(r0)
        L_0x0095:
            r5 = r6 | 80
        L_0x0097:
            r6 = r5
        L_0x0098:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.d.Q(com.google.gson.JsonObject, int):int");
    }

    @NotNull
    public final a T(JsonElement jsonElement) {
        String N;
        if (jsonElement == null) {
            return new a(-1.0f, SizeType.SP);
        }
        float J = w1.J(jsonElement, -1.0f);
        if (J >= 0.0f || (N = w1.N(jsonElement)) == null) {
            return new a(J, SizeType.SP);
        }
        return f30691a.U(N);
    }

    @NotNull
    public final Set<CharacterStyle> b0(@NotNull JsonObject jsonObject) {
        boolean z10;
        int V;
        HashSet hashSet = new HashSet();
        String O = w1.O(jsonObject.get("textStyle"), "");
        boolean z11 = false;
        if (O.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && (V = V(O)) != 0) {
            hashSet.add(new StyleSpan(V));
        }
        String O2 = w1.O(jsonObject.get(TtmlNode.ATTR_TTS_FONT_FAMILY), "");
        if (O2.length() > 0) {
            z11 = true;
        }
        if (z11) {
            hashSet.add(new TypefaceSpan(O2));
        }
        String N = w1.N(jsonObject.get(StyleConstants.PropertyNames.FONT));
        if (N != null) {
            hashSet.add(new w("", f30691a.i0(N, f0.y0())));
        }
        if (jsonObject.has("color")) {
            hashSet.add(new ForegroundColorSpan(c0(jsonObject.get("color"))));
        }
        int K = w1.K(jsonObject.get("fontSize"), -1);
        if (K != -1) {
            hashSet.add(new AbsoluteSizeSpan(K, true));
        }
        return hashSet;
    }

    public final int c0(@NotNull JsonElement jsonElement) {
        String N = w1.N(jsonElement);
        if (N != null) {
            return f30691a.d0(N);
        }
        return 0;
    }

    public final int d0(@NotNull String str) {
        try {
            return Color.parseColor(str);
        } catch (IllegalArgumentException e10) {
            d1.f(e10);
            a3.R(a3.f30956a, this, com.pokerstars.mf.f.STYLE, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(str), 6, (Object) null);
            return 0;
        }
    }

    public final int f0(@NotNull String str) {
        if (r.A(str, "px", false, 2, (Object) null)) {
            return (int) e0(str.substring(0, s.q0(str, "px", 0, false, 6, (Object) null)));
        }
        if (r.A(str, "sp", false, 2, (Object) null)) {
            return g0.O(f0.y0(), e0(str.substring(0, s.q0(str, "sp", 0, false, 6, (Object) null))));
        }
        if (r.A(str, "dp", false, 2, (Object) null)) {
            str = str.substring(0, s.q0(str, "dp", 0, false, 6, (Object) null));
        }
        return g0.e(f0.y0(), e0(str));
    }

    @NotNull
    public final String g(@NotNull JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsString();
        }
        we.h.w("Cannot cast to String!", "StyleBinder.JsonElement.asSafeString()", jsonElement.toString());
        return "";
    }

    @NotNull
    @SuppressLint({"DiscouragedApi"})
    public final Typeface i0(@NotNull String str, @NotNull Context context) {
        Typeface typeface = PlatformApplication.getInstance().getFontsCache().get(str);
        if (typeface == null) {
            int identifier = context.getResources().getIdentifier(str, StyleConstants.PropertyNames.FONT, context.getPackageName());
            if (identifier > 0) {
                typeface = f0.A0().getFontsCache().get(f0.y0(), identifier, str);
            } else {
                a3.R(a3.f30956a, this, com.pokerstars.mf.f.STYLE, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(str), 6, (Object) null);
            }
        }
        if (typeface == null) {
            return Typeface.DEFAULT;
        }
        return typeface;
    }

    public final void m0(@NotNull ImageView imageView, @NotNull String str, String str2) {
        boolean z10 = false;
        if (r.R(str, "&", false, 2, (Object) null)) {
            int m10 = o0.m(str);
            if (str2 == null || str2.length() == 0) {
                z10 = true;
            }
            if (!z10) {
                int m11 = o0.m(str2);
                if (m11 > 0) {
                    imageView.setImageDrawable(l0(androidx.core.content.a.getDrawable(imageView.getContext(), m10), androidx.core.content.a.getDrawable(imageView.getContext(), m11)));
                }
            } else if (m10 > 0) {
                imageView.setImageResource(m10);
            }
        } else if (r.R(str, StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX, false, 2, (Object) null)) {
            int d02 = d0(str);
            if (str2 == null || str2.length() == 0) {
                z10 = true;
            }
            if (z10) {
                imageView.setImageDrawable(new ColorDrawable(d02));
            } else {
                imageView.setImageDrawable(k0(d02, d0(str2)));
            }
        } else {
            if (str2 == null || str2.length() == 0) {
                z10 = true;
            }
            if (z10) {
                r0(imageView, str);
                return;
            }
            p0(imageView, str, -16842919);
            p0(imageView, str2, 16842919);
        }
    }

    public final void r0(@NotNull View view, @NotNull String str) {
        i iVar = new i(view, str);
        f30693c.add(iVar);
        Z(iVar, str, view.getContext());
    }

    public final void x(@NotNull RecyclerView recyclerView, @NotNull JsonObject jsonObject) {
        if (jsonObject.has("gap")) {
            int[] g02 = g0(w1.O(jsonObject.get("gap"), SessionDescription.SUPPORTED_SDP_VERSION));
            recyclerView.addItemDecoration(new qd.d(Arrays.copyOf(g02, g02.length)));
        }
    }
}
