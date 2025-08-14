package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.plaid.internal.f;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.casinog.views.MfGenderView;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.k1;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import tf.m;
import tf.p;
import tf.q;
import we.f0;
import we.h;
import we.i2;
import we.p1;
import we.v1;
import wf.b1;
import wf.p0;

public final class q6 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final MfInfoLabelView f29975l;

    /* renamed from: m  reason: collision with root package name */
    private final MfGenderView f29976m;

    /* renamed from: n  reason: collision with root package name */
    private final MfGenderView f29977n;

    /* renamed from: o  reason: collision with root package name */
    private final MfErrorView f29978o;

    /* renamed from: p  reason: collision with root package name */
    private final TextInputLayout f29979p;

    /* renamed from: q  reason: collision with root package name */
    private final TextInputEditText f29980q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final p0 f29981r = new p0();

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f29982a;

        static {
            int[] iArr = new int[b1.values().length];
            try {
                iArr[b1.Valid.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f29982a = iArr;
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q6 f29983l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(q6 q6Var) {
            super(0);
            this.f29983l = q6Var;
        }

        public final void invoke() {
            i2.l(this.f29983l.itemView);
            StringBuilder sb2 = new StringBuilder();
            q6 q6Var = this.f29983l;
            q c10 = q.f39874p0.c();
            if (c10 instanceof m) {
                sb2.append(z2.r("TXTWCL_As_per_French_regulationsX_we__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            } else if (c10 instanceof p) {
                sb2.append(z2.r("TXTWCL_As_per_Italian_regulationsX_we_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            } else {
                h.x("Missing description message for gender info dialog", q6Var.q(), (String) null, 4, (Object) null);
            }
            sb2.append(' ');
            sb2.append(z2.r("TXTWCL_It_needs_to_match_the_gender_o_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            f0.k(f0.f28664a, sb2.toString(), true, z2.r("TXTWCL_Why_do_we_need_itX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, false, "@info-dialog-style", this.f29983l.A(), (Navigator.DialogPriority) null, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE, (Object) null);
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q6 f29984l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(q6 q6Var) {
            super(0);
            this.f29984l = q6Var;
        }

        public final void invoke() {
            f0.o(f0.f28664a, z2.r("TXTMOB_Gender_is_locked", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (String) null, (List) null, (Function0) null, false, this.f29984l.A(), 30, (Object) null);
        }
    }

    public q6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29975l = (MfInfoLabelView) view.findViewById(m1.infoLabelView);
        this.f29976m = (MfGenderView) view.findViewById(m1.gvMale);
        this.f29977n = (MfGenderView) view.findViewById(m1.gvFemale);
        this.f29978o = (MfErrorView) view.findViewById(m1.errorView);
        this.f29979p = (TextInputLayout) view.findViewById(m1.tilLockedGender);
        this.f29980q = (TextInputEditText) view.findViewById(m1.etLockedGender);
    }

    private final void W(boolean z10) {
        MfErrorView mfErrorView = this.f29978o;
        if (mfErrorView == null) {
            return;
        }
        if (z10) {
            mfErrorView.a();
        } else {
            mfErrorView.b(z2.r("TXTWCL_Please_select_the_gender_which_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
    }

    /* access modifiers changed from: private */
    public static final void X(q6 q6Var, View view) {
        l0 w10 = q6Var.w();
        if (w10 != null) {
            w10.L0(mpsrvConstants.PYRGenderMale);
        }
        q6Var.a0();
    }

    /* access modifiers changed from: private */
    public static final void Y(q6 q6Var, View view) {
        l0 w10 = q6Var.w();
        if (w10 != null) {
            w10.L0(mpsrvConstants.PYRGenderFemale);
        }
        q6Var.a0();
    }

    private final void Z() {
        String str;
        String str2;
        int i10;
        String str3;
        TextInputEditText textInputEditText;
        if (q.f39874p0.c() instanceof p) {
            UserInfo F2 = MfRAMService.R1().F2();
            String str4 = null;
            if (F2 != null) {
                str = F2.getGender();
            } else {
                str = null;
            }
            boolean u10 = p1.u(str);
            if (F2 != null) {
                str2 = F2.getNationalDocument();
            } else {
                str2 = null;
            }
            boolean u11 = p1.u(str2);
            if (u10 && u11) {
                MfInfoLabelView mfInfoLabelView = this.f29975l;
                if (mfInfoLabelView != null) {
                    mfInfoLabelView.setVisibility(8);
                }
                MfGenderView mfGenderView = this.f29977n;
                if (mfGenderView != null) {
                    mfGenderView.setVisibility(8);
                }
                MfGenderView mfGenderView2 = this.f29976m;
                if (mfGenderView2 != null) {
                    mfGenderView2.setVisibility(8);
                }
                TextInputLayout textInputLayout = this.f29979p;
                if (textInputLayout != null) {
                    textInputLayout.setVisibility(0);
                }
                if (F2 != null) {
                    str4 = F2.getGender();
                }
                if (Intrinsics.a(str4, mpsrvConstants.PYRGenderFemale)) {
                    i10 = k1.ic_female_locked;
                } else {
                    i10 = k1.ic_male_locked;
                }
                TextInputEditText textInputEditText2 = this.f29980q;
                if (textInputEditText2 != null) {
                    textInputEditText2.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, 0, 0, 0);
                }
                if (Intrinsics.a(str4, mpsrvConstants.PYRGenderFemale)) {
                    str3 = "TXTCLI_Female";
                } else {
                    str3 = "TXTCLI_Male";
                }
                String r10 = z2.r(str3, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                TextInputLayout textInputLayout2 = this.f29979p;
                if (textInputLayout2 != null && (textInputEditText = this.f29980q) != null) {
                    v1.f28794a.h(r10, textInputLayout2, textInputEditText, new c(this));
                }
            }
        }
    }

    private final void a0() {
        String str;
        l0 w10 = w();
        if (w10 != null) {
            str = w10.E();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, mpsrvConstants.PYRGenderMale)) {
            MfGenderView mfGenderView = this.f29977n;
            if (mfGenderView != null) {
                mfGenderView.b();
            }
            MfGenderView mfGenderView2 = this.f29976m;
            if (mfGenderView2 != null) {
                mfGenderView2.c();
            }
            W(true);
        } else if (Intrinsics.a(str, mpsrvConstants.PYRGenderFemale)) {
            MfGenderView mfGenderView3 = this.f29976m;
            if (mfGenderView3 != null) {
                mfGenderView3.b();
            }
            MfGenderView mfGenderView4 = this.f29977n;
            if (mfGenderView4 != null) {
                mfGenderView4.c();
            }
            W(true);
        }
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return q.e(PYRUserDataUpdateType.PYRUPD_Gender);
    }

    public boolean T() {
        String str;
        p0 p0Var = this.f29981r;
        l0 w10 = w();
        if (w10 == null || (str = w10.E()) == null) {
            str = "";
        }
        b1 b10 = p0Var.b(str);
        boolean z10 = true;
        if (a.f29982a[b10.ordinal()] != 1) {
            i2.l(this.itemView);
            z10 = false;
        }
        W(z10);
        return z10;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        Z();
        MfInfoLabelView mfInfoLabelView = this.f29975l;
        if (mfInfoLabelView != null) {
            mfInfoLabelView.b(z2.r("TXTWCL_Please_select_the_gender_which_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new b(this));
        }
        MfGenderView mfGenderView = this.f29976m;
        if (mfGenderView != null) {
            mfGenderView.d(z2.r("TXTCLI_Male", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "@gender-male-normal-style", "@gender-male-pressed-style");
            mfGenderView.setOnClickListener(new o6(this));
        }
        MfGenderView mfGenderView2 = this.f29977n;
        if (mfGenderView2 != null) {
            mfGenderView2.d(z2.r("TXTCLI_Female", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "@gender-female-normal-style", "@gender-female-pressed-style");
            mfGenderView2.setOnClickListener(new p6(this));
        }
    }

    public void s(boolean z10) {
        String gender;
        boolean z11;
        String str;
        l0 w10;
        super.s(z10);
        if (z10) {
            UserInfo F2 = MfRAMService.R1().F2();
            if (!(F2 == null || (gender = F2.getGender()) == null)) {
                if (gender.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    l0 w11 = w();
                    if (w11 != null) {
                        str = w11.E();
                    } else {
                        str = null;
                    }
                    if (str == null && (w10 = w()) != null) {
                        w10.L0(gender);
                    }
                }
            }
            a0();
        }
    }
}
