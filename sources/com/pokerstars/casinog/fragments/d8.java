package com.pokerstars.casinog.fragments;

import ae.t1;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.s;
import androidx.lifecycle.m;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.t6;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.GameViewManager;
import com.pokerstars.mppoker.PKRTournVariants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import ld.f0;
import org.cocos2dx.lib.ResizeLayout;
import org.jetbrains.annotations.NotNull;
import tf.q;
import vf.e0;
import vf.k0;
import we.p1;

public final class d8 extends q implements e7 {
    @NotNull
    public static final a Y = new a((DefaultConstructorMarker) null);
    private String O;
    private long P;
    private com.pokerstars.mf.d8 Q;
    private boolean R;
    private boolean S;
    /* access modifiers changed from: private */
    public ViewTreeObserver.OnPreDrawListener T;
    private t1 X;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d8 a(long j10, @NotNull String str) {
            d8 d8Var = new d8();
            Bundle arguments = d8Var.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putLong("GAME_ID", j10);
            arguments.putString("TABLE_TAG", str);
            d8Var.setArguments(arguments);
            return d8Var;
        }
    }

    public static final class b extends com.pokerstars.mf.d8 {
        b(String str) {
            super(str);
        }

        public void d() {
            k0.R();
        }
    }

    public static final class c implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ResizeLayout f23948a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d8 f23949b;

        c(ResizeLayout resizeLayout, d8 d8Var) {
            this.f23948a = resizeLayout;
            this.f23949b = d8Var;
        }

        public boolean onPreDraw() {
            this.f23948a.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f23949b.T = null;
            this.f23949b.H0();
            return true;
        }
    }

    /* access modifiers changed from: private */
    public final void H0() {
        ResizeLayout resizeLayout;
        t1 t1Var = this.X;
        if (t1Var != null && (resizeLayout = t1Var.f20198b) != null && !this.S) {
            long j10 = this.P;
            if (0 != j10) {
                GameViewManager.attachGame(j10, resizeLayout);
                this.S = true;
            }
        }
    }

    private final String I0() {
        Object obj;
        String str;
        GameItem gameItem = GameManager.getGameItem(this.P);
        s0 s0Var = s0.f39155a;
        String format = String.format("%s-%s", Arrays.copyOf(new Object[]{e0.a(gameItem), e0.j(gameItem.getGameType())}, 2));
        if (e0.B(gameItem.getType())) {
            obj = String.format("%s/%s", Arrays.copyOf(new Object[]{Double.valueOf(((double) gameItem.getLoBet()) / 100.0d), Double.valueOf(((double) gameItem.getHiBet()) / 100.0d)}, 2));
        } else {
            obj = Double.valueOf(((double) gameItem.getMinBuyIn()) / 100.0d);
        }
        if (gameItem.getIsPlayMoney()) {
            str = "pff-play";
        } else {
            str = "rm-" + gameItem.getCurrency();
        }
        return String.format("sn.game-pkr-%s-%s-%s", Arrays.copyOf(new Object[]{str, obj.toString(), format}, 3)).toLowerCase(Locale.ROOT);
    }

    private final void K0() {
        if (this.R && isResumed()) {
            if (GameManager.isGameItemReady(this.P)) {
                this.R = false;
                sd.a.h(i0());
                sd.c cVar = sd.c.f28159a;
                cVar.D(I0(), cVar.e((int) this.P));
                return;
            }
            f0.M.postDelayed(new c8(this), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(d8 d8Var) {
        d8Var.K0();
    }

    public void D0(@NotNull View view, @NotNull s sVar) {
    }

    public void I() {
        if (getLifecycle().b().isAtLeast(m.b.STARTED)) {
            H0();
        }
    }

    public final void J0(@NotNull String str) {
        if (this.Q == null) {
            this.Q = new b(str);
        }
    }

    public void M0(String str) {
        this.O = str;
    }

    public void R(boolean z10) {
        if (this.P != 0) {
            sd.a.h("sn.prompt.leave-table-prompt");
            GameManager.closeGame(this.P, z10);
        }
    }

    @NotNull
    public String i0() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        GameItem gameItem = GameManager.getGameItem(this.P);
        s0 s0Var = s0.f39155a;
        String format = String.format("%s-%s", Arrays.copyOf(new Object[]{e0.a(gameItem), gameItem.getGameTypeName()}, 2));
        if (gameItem.getIsPlayMoney()) {
            str = "play";
        } else {
            str = gameItem.getCurrency();
        }
        String format2 = String.format("sn.game-pkr-%s-%s", Arrays.copyOf(new Object[]{str, format}, 2));
        Locale locale = Locale.ROOT;
        String lowerCase = format2.toLowerCase(locale);
        e1 a10 = e1.Companion.a(gameItem.getCurrency());
        if (e0.B(gameItem.getType())) {
            e1 e1Var = a10;
            stringBuffer.append(String.format("%s-%s", Arrays.copyOf(new Object[]{lowerCase, String.format("%s/%s", Arrays.copyOf(new Object[]{f1.l(gameItem.getLoBet(), e1Var, 2, 0, (q) null, false, 56, (Object) null), f1.l(gameItem.getHiBet(), e1Var, 2, 0, (q) null, false, 56, (Object) null)}, 2))}, 2)));
        } else {
            stringBuffer.append(String.format("%s-%s", Arrays.copyOf(new Object[]{lowerCase, f1.l(gameItem.getMinBuyIn(), a10, 2, 0, (q) null, false, 56, (Object) null)}, 2)));
            if (p1.u(gameItem.getMobileName())) {
                stringBuffer.append(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX);
                stringBuffer.append(gameItem.getMobileName());
            }
            ArrayList arrayList = new ArrayList();
            long tournVariantFlags = gameItem.getTournVariantFlags();
            if (0 != (((long) PKRTournVariants.PKRTV_SitAndGo.swigValue()) & tournVariantFlags)) {
                arrayList.add("SNG");
            }
            if (0 != (((long) PKRTournVariants.PKRTV_SpinAndGo.swigValue()) & tournVariantFlags)) {
                arrayList.add("SAG");
            }
            if (0 != (((long) PKRTournVariants.PKRTV_SpinAndGoMax.swigValue()) & tournVariantFlags)) {
                arrayList.add("SAG-MAX");
            }
            if (0 != (((long) PKRTournVariants.PKRTV_Satellite.swigValue()) & tournVariantFlags)) {
                arrayList.add("SAT");
            }
            if (0 != (((long) PKRTournVariants.PKRTV_Rebuy.swigValue()) & tournVariantFlags)) {
                arrayList.add("REBUY");
            }
            if (0 != (((long) PKRTournVariants.PKRTV_Knockout.swigValue()) & tournVariantFlags)) {
                arrayList.add("KO");
            }
            if (0 != (((long) PKRTournVariants.PKRTV_Zoom.swigValue()) & tournVariantFlags)) {
                arrayList.add("ZOOM");
            }
            if (0 != (((long) PKRTournVariants.PKRTV_Time.swigValue()) & tournVariantFlags)) {
                arrayList.add("TIME");
            }
            if (0 != (tournVariantFlags & ((long) PKRTournVariants.PKRTV_Phase.swigValue()))) {
                arrayList.add("PHASE");
            }
            stringBuffer.append(z.r0(arrayList, "_", "-", (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null).toLowerCase(locale));
        }
        return stringBuffer.toString();
    }

    public boolean onBackPressed() {
        if (GameViewManager.onBackPressed(this.P)) {
            return true;
        }
        return super.onBackPressed();
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.P = arguments.getLong("GAME_ID");
            M0(arguments.getString("TABLE_TAG"));
        }
        if (bundle == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.R = z10;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        t1 c10 = t1.c(layoutInflater, viewGroup, false);
        this.X = c10;
        return c10.b();
    }

    public void onDestroy() {
        com.pokerstars.mf.d8 d8Var = this.Q;
        if (d8Var != null) {
            d8Var.a();
        }
        this.Q = null;
        super.onDestroy();
    }

    public void onDestroyView() {
        this.X = null;
        super.onDestroyView();
    }

    public void onPause() {
        t1 t1Var;
        ResizeLayout resizeLayout;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.T;
        if (!(onPreDrawListener == null || (t1Var = this.X) == null || (resizeLayout = t1Var.f20198b) == null || (viewTreeObserver = resizeLayout.getViewTreeObserver()) == null)) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        }
        this.T = null;
        super.onPause();
    }

    public void onResume() {
        t1 t1Var;
        ResizeLayout resizeLayout;
        super.onResume();
        if (!(this.S || (t1Var = this.X) == null || (resizeLayout = t1Var.f20198b) == null)) {
            this.T = new c(resizeLayout, this);
            resizeLayout.getViewTreeObserver().addOnPreDrawListener(this.T);
        }
        K0();
    }

    public void onStop() {
        long j10 = this.P;
        if (0 != j10) {
            GameViewManager.detachGame(j10);
        }
        this.S = false;
        super.onStop();
    }

    public void r0(boolean z10) {
        View view;
        int i10;
        if (Build.VERSION.SDK_INT == 25 && (view = getView()) != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            view.setVisibility(i10);
        }
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
