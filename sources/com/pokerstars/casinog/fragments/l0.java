package com.pokerstars.casinog.fragments;

import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import ld.f0;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.j1;

public abstract class l0 extends q implements NavigationBarDelegate {
    @NotNull
    public static final a O = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static long P;
    /* access modifiers changed from: private */
    public static long Q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return l0.P;
        }

        public final long b() {
            return l0.Q;
        }

        public final void c(long j10) {
            l0.Q = j10;
        }
    }

    public static /* synthetic */ void J0(l0 l0Var, String str, String str2, String str3, boolean z10, String str4, Date date, Long l10, String str5, int i10, Object obj) {
        int i11 = i10;
        if (obj == null) {
            l0Var.I0(str, str2, str3, z10, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? null : date, (i11 & 64) != 0 ? null : l10, (i11 & 128) != 0 ? null : str5);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createNewAccount");
    }

    private final ImageView K0(int i10) {
        ImageView imageView = new ImageView(getActivity());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.right_button_min_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.right_button_padding);
        imageView.setMinimumWidth(dimensionPixelSize);
        imageView.setMinimumHeight(dimensionPixelSize);
        imageView.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        imageView.setImageResource(i10);
        return imageView;
    }

    /* access modifiers changed from: private */
    public static final void L0(l0 l0Var, View view) {
        O0(l0Var, (Navigator.OnCompletedListener) null, 1, (Object) null);
    }

    private final void M0() {
        long j10 = Q;
        if (j10 > 0) {
            int ceil = (int) Math.ceil(((double) j10) / 1000.0d);
            sd.a.f("PYR_72922_Sign_Up_Duration", sd.a.f28144a.c(ceil), "", (long) ceil);
            Q = 0;
        }
    }

    public static /* synthetic */ void O0(l0 l0Var, Navigator.OnCompletedListener onCompletedListener, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                onCompletedListener = null;
            }
            l0Var.N0(onCompletedListener);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showResponsibleGamingWarning");
    }

    /* access modifiers changed from: protected */
    public final void I0(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10, @NotNull String str4, Date date, Long l10, String str5) {
        M0();
        j1.b(j1.f28696a, str, str2, str3, z10, str4, false, date, l10, str5, 32, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void N0(Navigator.OnCompletedListener onCompletedListener) {
        s0 s0Var = s0.f39155a;
        g3.K(new b8().init(f0.A0().getAppName(), String.format("%s %s", Arrays.copyOf(new Object[]{z2.r("TXTCLI_For_the_purposes_of_responsibl_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTCLI_If_you_are_interested_in_imple_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)}, 2)), "sn.responsiblegaming"), this, Navigator.AnimationType.FADE_IN_OUT, onCompletedListener);
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    @NotNull
    public List<View> getRightButtons() {
        ArrayList arrayList = new ArrayList();
        if (q.f39874p0.c().O()) {
            ImageView K0 = K0(k1.ic_info_selector);
            K0.setOnClickListener(new k0(this));
            arrayList.add(K0);
        }
        return arrayList;
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_Create_Account", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    public void onPause() {
        Q += SystemClock.elapsedRealtime() - P;
        super.onPause();
    }

    public void onResume() {
        P = SystemClock.elapsedRealtime();
        super.onResume();
    }
}
