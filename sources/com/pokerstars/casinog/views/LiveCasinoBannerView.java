package com.pokerstars.casinog.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import ld.o1;
import ld.t1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.r;
import ze.r0;

public final class LiveCasinoBannerView extends ConstraintLayout {
    /* access modifiers changed from: private */
    public static final int A;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    public static final a f30552z = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private int f30553l;

    /* renamed from: m  reason: collision with root package name */
    private int f30554m;

    /* renamed from: n  reason: collision with root package name */
    private float f30555n;

    /* renamed from: o  reason: collision with root package name */
    private float f30556o;

    /* renamed from: p  reason: collision with root package name */
    private float f30557p;

    /* renamed from: q  reason: collision with root package name */
    private int f30558q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private View f30559r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private LinearLayout f30560s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private View f30561t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<Pair<TextView, TextView>> f30562u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<AppCompatImageView> f30563v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final ArrayList<Object> f30564w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final ArrayList<Pair<String, String>> f30565x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final ArrayList<Pair<String, String>> f30566y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return LiveCasinoBannerView.A;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002e, code lost:
        if (r0.C() == false) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001f, code lost:
        if (r0.C() != false) goto L_0x0030;
     */
    static {
        /*
            com.pokerstars.casinog.views.LiveCasinoBannerView$a r0 = new com.pokerstars.casinog.views.LiveCasinoBannerView$a
            r1 = 0
            r0.<init>(r1)
            f30552z = r0
            boolean r0 = we.g0.F()
            r1 = 5
            r2 = 7
            if (r0 == 0) goto L_0x0022
            we.g0 r0 = we.g0.f28667a
            boolean r3 = r0.A()
            if (r3 == 0) goto L_0x001b
            r1 = 8
            goto L_0x0031
        L_0x001b:
            boolean r0 = r0.C()
            if (r0 == 0) goto L_0x0031
            goto L_0x0030
        L_0x0022:
            we.g0 r0 = we.g0.f28667a
            boolean r3 = r0.A()
            if (r3 != 0) goto L_0x0030
            boolean r0 = r0.C()
            if (r0 == 0) goto L_0x0031
        L_0x0030:
            r1 = 7
        L_0x0031:
            A = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.LiveCasinoBannerView.<clinit>():void");
    }

    /* JADX INFO: finally extract failed */
    public LiveCasinoBannerView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t1.J0);
        try {
            int i10 = t1.N0;
            int i11 = A;
            this.f30553l = obtainStyledAttributes.getInt(i10, i11);
            this.f30554m = obtainStyledAttributes.getInt(t1.M0, i11);
            this.f30555n = obtainStyledAttributes.getFloat(t1.O0, 11.0f);
            this.f30556o = obtainStyledAttributes.getFloat(t1.P0, 7.5f);
            this.f30557p = obtainStyledAttributes.getFloat(t1.K0, 30.0f);
            this.f30558q = obtainStyledAttributes.getInt(t1.L0, 20);
            obtainStyledAttributes.recycle();
            View inflate = LayoutInflater.from(context).inflate(o1.live_casino_bottom_info_layout, this, true);
            this.f30559r = inflate;
            this.f30560s = (LinearLayout) inflate.findViewById(m1.mainContainer);
            this.f30561t = this.f30559r.findViewById(m1.containerShadow);
            int e10 = g0.e(context, (float) this.f30558q);
            this.f30560s.setPadding(e10, 0, e10, 0);
            this.f30562u = new ArrayList<>();
            this.f30563v = new ArrayList<>();
            this.f30564w = new ArrayList<>();
            this.f30565x = new ArrayList<>();
            this.f30566y = new ArrayList<>();
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private final int h(Pair<String, String> pair, int i10) {
        TextView j10 = j(getContext(), pair.c());
        r0 r0Var = new r0(getContext().getResources(), pair.d(), this.f30556o, androidx.core.content.a.getColor(getContext(), r.c(r.f28771a, Integer.parseInt(pair.d()), (ArrayList) null, 2, (Object) null)), 0, 0.0f, 32, (DefaultConstructorMarker) null);
        j10.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, r0Var, (Drawable) null, (Drawable) null);
        this.f30560s.addView(j10, i10);
        setupMainLayoutParams(j10);
        return r0Var.getIntrinsicHeight();
    }

    private final int i(Pair<String, String> pair, int i10) {
        TextView j10 = j(getContext(), pair.c());
        Resources resources = getContext().getResources();
        String d10 = pair.d();
        r0 r0Var = new r0(resources, "x" + d10, this.f30555n, 0, 0, 0.0f, 56, (DefaultConstructorMarker) null);
        if (pair.d() == null) {
            r0Var.setAlpha(0);
        }
        j10.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, r0Var, (Drawable) null, (Drawable) null);
        this.f30560s.addView(j10, i10);
        setupMainLayoutParams(j10);
        return r0Var.getIntrinsicHeight();
    }

    private final TextView j(Context context, String str) {
        TextView textView = new TextView(context);
        textView.setMaxLines(1);
        textView.setTextSize(this.f30556o);
        textView.setTextColor(androidx.core.content.a.getColor(context, r.c(r.f28771a, Integer.parseInt(str), (ArrayList) null, 2, (Object) null)));
        textView.setGravity(17);
        textView.setText(str);
        return textView;
    }

    private final void k(float f10) {
        this.f30560s.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.f30560s.getLayoutParams();
        layoutParams.height = g0.e(getContext(), this.f30557p + f10);
        this.f30560s.setLayoutParams(layoutParams);
        this.f30559r.setVisibility(0);
        this.f30559r.invalidate();
        invalidate();
    }

    static /* synthetic */ void l(LiveCasinoBannerView liveCasinoBannerView, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        liveCasinoBannerView.k(f10);
    }

    private final void m() {
        this.f30560s.removeAllViews();
        this.f30560s.invalidate();
        this.f30561t.invalidate();
        this.f30559r.invalidate();
        invalidate();
    }

    private final void n() {
        if (this.f30560s.getChildCount() > 1) {
            LinearLayout linearLayout = this.f30560s;
            linearLayout.removeViews(linearLayout.getChildCount() - 1, 1);
        }
        this.f30559r.invalidate();
        invalidate();
    }

    private final void setupMainLayoutParams(View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.weight = 1.0f;
        view.setLayoutParams(layoutParams);
        view.invalidate();
    }

    public final void clear() {
        this.f30564w.clear();
        this.f30565x.clear();
        this.f30566y.clear();
        ConstraintLayout.b bVar = (ConstraintLayout.b) this.f30561t.getLayoutParams();
        bVar.setMargins(0, 0, 0, 0);
        this.f30561t.setLayoutParams(bVar);
        m();
    }

    public final void f(@NotNull List<Pair<String, String>> list) {
        if (!this.f30565x.containsAll(list)) {
            this.f30565x.clear();
            if (this.f30560s.getChildCount() > this.f30553l) {
                clear();
            }
            this.f30566y.clear();
            this.f30564w.clear();
            this.f30565x.addAll(list);
            if (this.f30560s.getChildCount() >= 1) {
                n();
                h((Pair) z.h0(list), 0);
            } else {
                int i10 = 0;
                for (T next : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        r.t();
                    }
                    Pair pair = (Pair) next;
                    if (i10 < this.f30553l) {
                        h(pair, i10);
                    }
                    i10 = i11;
                }
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) this.f30561t.getLayoutParams();
            bVar.setMargins(0, 0, 0, 0);
            this.f30561t.setLayoutParams(bVar);
            l(this, 0.0f, 1, (Object) null);
        }
    }

    public final void g(@NotNull List<Pair<String, String>> list) {
        int i10;
        if (!this.f30565x.containsAll(list)) {
            this.f30565x.clear();
            if (this.f30560s.getChildCount() > this.f30553l) {
                clear();
            }
            this.f30566y.clear();
            this.f30564w.clear();
            this.f30565x.addAll(list);
            if (this.f30560s.getChildCount() > 1) {
                n();
                i10 = i((Pair) z.h0(list), 0);
            } else {
                int i11 = 0;
                int i12 = 0;
                for (T next : list) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        r.t();
                    }
                    Pair pair = (Pair) next;
                    if (i12 < this.f30553l) {
                        i11 = i(pair, i12);
                    }
                    i12 = i13;
                }
                i10 = i11;
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) this.f30561t.getLayoutParams();
            int i14 = i10 - 15;
            bVar.setMargins(0, i14, 0, 0);
            this.f30561t.setLayoutParams(bVar);
            k((float) (((double) g0.G(i14)) + 0.7d));
        }
    }

    public final float getContainerHeight() {
        return this.f30557p;
    }

    public final int getContainerStartEndPadding() {
        return this.f30558q;
    }

    @NotNull
    public final ArrayList<AppCompatImageView> getImageViewChildren() {
        return this.f30563v;
    }

    public final int getMaxBlackJackNumbers() {
        return this.f30554m;
    }

    public final int getMaxRouletteNumbers() {
        return this.f30553l;
    }

    public final float getRouletteMultiplierTextSize() {
        return this.f30555n;
    }

    public final float getRouletteNumbersTextSize() {
        return this.f30556o;
    }

    @NotNull
    public final ArrayList<Pair<TextView, TextView>> getTextViewChildren() {
        return this.f30562u;
    }

    public final void setContainerHeight(float f10) {
        this.f30557p = f10;
    }

    public final void setContainerStartEndPadding(int i10) {
        this.f30558q = i10;
    }

    public final void setImageViewChildren(@NotNull ArrayList<AppCompatImageView> arrayList) {
        this.f30563v = arrayList;
    }

    public final void setMaxBlackJackNumbers(int i10) {
        this.f30554m = i10;
    }

    public final void setMaxRouletteNumbers(int i10) {
        this.f30553l = i10;
    }

    public final void setRouletteMultiplierTextSize(float f10) {
        this.f30555n = f10;
    }

    public final void setRouletteNumbersTextSize(float f10) {
        this.f30556o = f10;
    }

    public final void setTextViewChildren(@NotNull ArrayList<Pair<TextView, TextView>> arrayList) {
        this.f30562u = arrayList;
    }
}
