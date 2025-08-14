package cf;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.emoji.widget.EmojiTextView;
import androidx.fragment.app.Fragment;
import be.e;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.MapUserDataUpdateToString;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.mpsrvConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.j1;
import ld.k1;
import ld.m1;
import le.i;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import sk.m;
import we.f0;
import we.i2;
import wf.m0;
import wf.s0;

public final class w5 extends i0 {
    @NotNull
    private final m A = o.a(c.f30198l);
    /* access modifiers changed from: private */
    @NotNull
    public final m0 B = new m0(s0.NationalDocument);

    /* renamed from: l  reason: collision with root package name */
    private final TextInputEditText f30181l;

    /* renamed from: m  reason: collision with root package name */
    private final TextInputLayout f30182m;

    /* renamed from: n  reason: collision with root package name */
    private final ImageView f30183n;

    /* renamed from: o  reason: collision with root package name */
    private final ImageView f30184o;

    /* renamed from: p  reason: collision with root package name */
    private final TextView f30185p;

    /* renamed from: q  reason: collision with root package name */
    private final EmojiTextView f30186q;

    /* renamed from: r  reason: collision with root package name */
    private final TextView f30187r;

    /* renamed from: s  reason: collision with root package name */
    private final TextView f30188s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final LinearLayoutCompat f30189t;

    /* renamed from: u  reason: collision with root package name */
    private final LinearLayoutCompat f30190u;

    /* renamed from: v  reason: collision with root package name */
    private final MfErrorView f30191v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public final RelativeLayout f30192w;

    /* renamed from: x  reason: collision with root package name */
    private final RelativeLayout f30193x;

    /* renamed from: y  reason: collision with root package name */
    private final RelativeLayout f30194y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f30195z;

    public static final class a extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w5 f30196a;

        a(w5 w5Var) {
            this.f30196a = w5Var;
        }

        public void a(@NotNull String str) {
            this.f30196a.k0(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            if (str.length() >= this.f30196a.B.getConfig().getMin()) {
                boolean unused = this.f30196a.m0();
            }
            LinearLayoutCompat Z = this.f30196a.f30189t;
            boolean z10 = true;
            if (Z == null || !Z.isSelected()) {
                z10 = false;
            }
            if (z10) {
                this.f30196a.j0();
            }
        }
    }

    public static final class b implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w5 f30197a;

        b(w5 w5Var) {
            this.f30197a = w5Var;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            RelativeLayout a02 = this.f30197a.f30192w;
            if (a02 != null) {
                a02.setEnabled(true);
            }
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f30198l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return z2.r("TXTCLI_Please_select_your_citizenship", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
    }

    public w5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30181l = (TextInputEditText) view.findViewById(m1.etCNP);
        this.f30182m = (TextInputLayout) view.findViewById(m1.tilCNP);
        this.f30183n = (ImageView) view.findViewById(m1.ivInfo);
        this.f30184o = (ImageView) view.findViewById(m1.ivTick);
        this.f30185p = (TextView) view.findViewById(m1.tvCNPLabel);
        this.f30186q = (EmojiTextView) view.findViewById(m1.tvCountry);
        this.f30187r = (TextView) view.findViewById(m1.tvOtherCountryName);
        this.f30188s = (TextView) view.findViewById(m1.tvCitizenshipLabel);
        this.f30189t = (LinearLayoutCompat) view.findViewById(m1.llRomaniaView);
        this.f30190u = (LinearLayoutCompat) view.findViewById(m1.llOtherView);
        this.f30191v = (MfErrorView) view.findViewById(m1.errorView);
        this.f30192w = (RelativeLayout) view.findViewById(m1.rlCountry);
        this.f30193x = (RelativeLayout) view.findViewById(m1.rlOtherBottomContainer);
        this.f30194y = (RelativeLayout) view.findViewById(m1.rlRomaniaBottomContainer);
    }

    /* access modifiers changed from: private */
    public static final void e0(w5 w5Var, View view) {
        sd.c.f28159a.q("info");
        f0 f0Var = f0.f28664a;
        String r10 = z2.r("TXTWCL_CNP", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r11 = z2.r("TXTWCL_Your_CNP_number_is_found_on_yo_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r12 = z2.r("TXTWCL_Your_date_of_birth_and_CNP_mus_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        f0.k(f0Var, r11 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r12, true, r10, false, false, "@r2d-cnp-dialog-style", w5Var.A(), (Navigator.DialogPriority) null, 152, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void f0(w5 w5Var, View view) {
        RelativeLayout relativeLayout = w5Var.f30192w;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        sd.c.f28159a.q("other country picker");
        g3.F(e.f20626h0.a(), Navigator.AnimationType.DEFAULT, new b(w5Var));
    }

    /* access modifiers changed from: private */
    public static final void g0(w5 w5Var, LinearLayoutCompat linearLayoutCompat, View view) {
        sd.c.f28159a.q("romanianCitizenship");
        MfErrorView mfErrorView = w5Var.f30191v;
        if (mfErrorView != null) {
            mfErrorView.a();
        }
        l0 w10 = w5Var.w();
        if (w10 != null) {
            w10.S0((String) null);
        }
        linearLayoutCompat.setSelected(true);
        RelativeLayout relativeLayout = w5Var.f30194y;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = w5Var.f30193x;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        linearLayoutCompat.setBackground(androidx.core.content.a.getDrawable(linearLayoutCompat.getContext(), k1.btn_r2d_citizenship_selected));
        LinearLayoutCompat linearLayoutCompat2 = w5Var.f30190u;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setSelected(false);
            linearLayoutCompat2.setBackground(androidx.core.content.a.getDrawable(linearLayoutCompat2.getContext(), k1.btn_r2d_citizenship_unselected));
        }
    }

    /* access modifiers changed from: private */
    public static final void h0(LinearLayoutCompat linearLayoutCompat, w5 w5Var, View view) {
        l0 w10;
        sd.c.f28159a.q("otherCitizenship");
        linearLayoutCompat.setSelected(true);
        i2.l(linearLayoutCompat);
        l0 w11 = w5Var.w();
        if (w11 != null) {
            w11.t0((String) null);
        }
        RelativeLayout relativeLayout = w5Var.f30193x;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = w5Var.f30194y;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        linearLayoutCompat.setBackground(androidx.core.content.a.getDrawable(linearLayoutCompat.getContext(), k1.btn_r2d_citizenship_selected));
        LinearLayoutCompat linearLayoutCompat2 = w5Var.f30189t;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setSelected(false);
            linearLayoutCompat2.setBackground(androidx.core.content.a.getDrawable(linearLayoutCompat2.getContext(), k1.btn_r2d_citizenship_unselected));
        }
        i r22 = MfRAMService.R1().r2();
        if (!(r22 == null || (w10 = w5Var.w()) == null)) {
            w10.t0(r22.c());
        }
        MfErrorView mfErrorView = w5Var.f30191v;
        if (mfErrorView == null) {
            return;
        }
        if (w5Var.f30195z) {
            mfErrorView.b(w5Var.i0());
        } else {
            mfErrorView.a();
        }
    }

    private final String i0() {
        return (String) this.A.getValue();
    }

    /* access modifiers changed from: private */
    public final void j0() {
        MfRAMService.R1().v6((i) null);
        this.f30195z = false;
        l0 w10 = w();
        if (w10 != null) {
            w10.t0((String) null);
        }
        EmojiTextView emojiTextView = this.f30186q;
        if (emojiTextView != null) {
            emojiTextView.setText("");
        }
        RelativeLayout relativeLayout = this.f30192w;
        if (relativeLayout != null) {
            relativeLayout.setBackground(androidx.core.content.a.getDrawable(relativeLayout.getContext(), k1.bg_cnp_search_with_grey_border));
            TextView textView = this.f30188s;
            if (textView != null) {
                textView.setTextColor(androidx.core.content.a.getColor(relativeLayout.getContext(), j1.drawableBackground));
            }
            MfErrorView mfErrorView = this.f30191v;
            if (mfErrorView != null) {
                mfErrorView.a();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void k0(String str) {
        Drawable drawable;
        boolean E = r.E(str);
        TextInputLayout textInputLayout = this.f30182m;
        if (textInputLayout != null) {
            R(textInputLayout, str, E);
            if (r.E(str)) {
                drawable = androidx.core.content.a.getDrawable(textInputLayout.getContext(), k1.bg_cnp_search_with_grey_border);
            } else {
                drawable = androidx.core.content.a.getDrawable(textInputLayout.getContext(), k1.bg_cnp_search_with_red_border);
            }
            textInputLayout.setBackground(drawable);
        }
    }

    private final boolean l0() {
        boolean z10;
        ImageView imageView = this.f30184o;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        l0 w10 = w();
        CharSequence charSequence = null;
        if (w10 != null) {
            w10.t0((String) null);
        }
        l0 w11 = w();
        if (w11 != null) {
            w11.S0((String) null);
        }
        TextInputEditText textInputEditText = this.f30181l;
        if (textInputEditText != null) {
            charSequence = textInputEditText.getText();
        }
        if (charSequence == null) {
            charSequence = "";
        }
        if (!r.E(charSequence)) {
            sd.c.f28159a.x("romanianCitizenship", d.a.kBEInputType_text, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        long generateNewRequestId = Configuration.generateNewRequestId();
        sd.c.f28159a.b(generateNewRequestId, mpsrvConstants.PYRErrorContextSignUp, "romanianCitizenship");
        AcceptanceStatus checkNationalDocument = Authentication.checkNationalDocument(charSequence.toString(), new MapUserDataUpdateToString(), generateNewRequestId);
        int i10 = 0;
        for (Object next : checkNationalDocument.getCriteria()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) next;
            if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeAccepted) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                k0(acceptanceCriterion.getError().getMessage());
                return false;
            }
            i10 = i11;
        }
        if (checkNationalDocument.getAccepted()) {
            ImageView imageView2 = this.f30184o;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            l0 w12 = w();
            if (w12 != null) {
                w12.t0("RO");
            }
            l0 w13 = w();
            if (w13 != null) {
                w13.S0(charSequence.toString());
            }
        }
        return checkNationalDocument.getAccepted();
    }

    /* access modifiers changed from: private */
    public final boolean m0() {
        LinearLayoutCompat linearLayoutCompat = this.f30189t;
        boolean z10 = true;
        if (linearLayoutCompat == null || !linearLayoutCompat.isSelected()) {
            z10 = false;
        }
        return z10 ? l0() : n0();
    }

    private final boolean n0() {
        String str;
        RelativeLayout relativeLayout = this.f30192w;
        if (relativeLayout == null) {
            return false;
        }
        l0 w10 = w();
        if (w10 != null) {
            str = w10.l();
        } else {
            str = null;
        }
        if (str != null) {
            relativeLayout.setBackground(androidx.core.content.a.getDrawable(relativeLayout.getContext(), k1.bg_cnp_search_with_grey_border));
            TextView textView = this.f30188s;
            if (textView != null) {
                textView.setTextColor(androidx.core.content.a.getColor(relativeLayout.getContext(), j1.drawableBackground));
            }
            MfErrorView mfErrorView = this.f30191v;
            if (mfErrorView != null) {
                mfErrorView.a();
            }
            this.f30195z = false;
            return true;
        }
        relativeLayout.setBackground(androidx.core.content.a.getDrawable(relativeLayout.getContext(), k1.bg_cnp_search_with_red_border));
        TextView textView2 = this.f30188s;
        if (textView2 != null) {
            textView2.setTextColor(androidx.core.content.a.getColor(relativeLayout.getContext(), j1.error_red));
        }
        MfErrorView mfErrorView2 = this.f30191v;
        if (mfErrorView2 != null) {
            mfErrorView2.b(i0());
        }
        sd.c.f28159a.w("INVALID_ADDRESS", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, mpsrvConstants.PYRErrorContextSignUp, "otherCitizenship");
        this.f30195z = true;
        return false;
    }

    public boolean T() {
        return m0();
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        TextInputEditText textInputEditText = this.f30181l;
        if (textInputEditText != null) {
            textInputEditText.setFilters(this.B.c());
            textInputEditText.setTag(l8.f31330a.m(), "romanianCNP");
            textInputEditText.addTextChangedListener(new a(this));
        }
        String str = z2.r("TXTWCL_CNP", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + ":";
        TextView textView = this.f30187r;
        if (textView != null) {
            textView.setText(z2.r("TXTMOB_Other_Citizenship", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        TextView textView2 = this.f30185p;
        if (textView2 != null) {
            textView2.setText(str);
        }
        ImageView imageView = this.f30183n;
        if (imageView != null) {
            imageView.setOnClickListener(new s5(this));
        }
        LinearLayoutCompat linearLayoutCompat = this.f30189t;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setSelected(true);
            linearLayoutCompat.setOnClickListener(new t5(this, linearLayoutCompat));
        }
        LinearLayoutCompat linearLayoutCompat2 = this.f30190u;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setOnClickListener(new u5(linearLayoutCompat2, this));
        }
        v5 v5Var = new v5(this);
        RelativeLayout relativeLayout = this.f30192w;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(v5Var);
        }
        RelativeLayout relativeLayout2 = this.f30193x;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(v5Var);
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.citizenship";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            TextInputEditText textInputEditText = this.f30181l;
            if (textInputEditText != null) {
                l8.f31330a.q(textInputEditText);
            }
            sd.c.f28159a.C(q());
            sd.a.h(q());
            i r22 = MfRAMService.R1().r2();
            if (r22 != null) {
                EmojiTextView emojiTextView = this.f30186q;
                if (emojiTextView != null) {
                    emojiTextView.setText(we.a.b(r22.c()));
                }
                l0 w10 = w();
                if (w10 != null) {
                    w10.t0(r22.c());
                }
                l0 w11 = w();
                if (w11 != null) {
                    w11.S0((String) null);
                }
                ImageView imageView = this.f30184o;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                n0();
                TextInputEditText textInputEditText2 = this.f30181l;
                if (textInputEditText2 != null) {
                    textInputEditText2.setText("");
                }
                k0(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
        }
    }
}
