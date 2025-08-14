package com.pokerstars.casinog.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.RevalidationOptions;
import com.pokerstars.mpsrv.VectorRevalidationMethod;
import com.pokerstars.mpsrv.VectorString;
import java.util.List;
import ld.m1;
import ld.o1;
import we.g0;
import we.j;

public class j8 extends q implements NavigationBarDelegate, View.OnClickListener {
    private String O;
    private String P;
    private boolean Q;
    private boolean R;

    class a extends t6 {
        a() {
        }

        public void H(@NonNull String str) {
            g3.f(j8.this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public void R() {
            g3.f(j8.this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f24200a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.pokerstars.mpsrv.PYRRevalidationMethod[] r0 = com.pokerstars.mpsrv.PYRRevalidationMethod.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f24200a = r0
                com.pokerstars.mpsrv.PYRRevalidationMethod r1 = com.pokerstars.mpsrv.PYRRevalidationMethod.PYRRV_ChallengeQuestions     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f24200a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRRevalidationMethod r1 = com.pokerstars.mpsrv.PYRRevalidationMethod.PYRRV_SMS     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.j8.b.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String F0() {
        return "Mf - MfRevalidationFragment.newInstance...";
    }

    public static j8 G0(String str, String str2, RevalidationOptions revalidationOptions) {
        a3.f30956a.u(j8.class, new i8());
        j8 j8Var = new j8();
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putString("warning", str2);
        VectorRevalidationMethod revalidationMethods = revalidationOptions.getRevalidationMethods();
        if (revalidationMethods != null) {
            for (int i10 = 0; i10 < revalidationMethods.size(); i10++) {
                int i11 = b.f24200a[revalidationMethods.get(i10).ordinal()];
                if (i11 == 1) {
                    bundle.putBoolean("questionsEnabled", true);
                    VectorString challengeQuestions = revalidationOptions.getChallengeQuestions();
                    bundle.putStringArray("questions", new String[]{challengeQuestions.get(0), challengeQuestions.get(challengeQuestions.size() - 1)});
                } else if (i11 == 2) {
                    bundle.putBoolean("sms", true);
                }
            }
        }
        j8Var.setArguments(bundle);
        return j8Var;
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    @NonNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @Nullable
    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE : "@platform-screen-full-screen";
    }

    @Nullable
    public String getTitleText() {
        return this.O;
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NonNull
    public String i0() {
        return "sn.revalidation";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        Fragment fragment;
        int id2 = view.getId();
        Bundle arguments = getArguments();
        if (id2 == m1.smsBtn) {
            Authentication.requestSendRevalidationSms();
            fragment = n8.F0();
        } else {
            fragment = null;
        }
        if (id2 == m1.questionsBtn && arguments != null) {
            fragment = l8.G0(arguments.getStringArray("questions"));
        }
        if (j.e(fragment) && fragment != null) {
            g3.J(fragment, this, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O = arguments.getString("title");
            this.P = arguments.getString("warning");
            this.Q = arguments.getBoolean("sms", false);
            this.R = arguments.getBoolean("questionsEnabled", false);
        }
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_mf_revalidation, viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(m1.mainLbl);
        if (textView != null) {
            textView.setText(this.P);
        }
        TextView textView2 = (TextView) view.findViewById(m1.secondaryLbl);
        String format = String.format("%s %s", new Object[]{z2.n("TXTCLI_Please_contact_Xa_hrefXXmailto_ELL_6"), z2.n("TXTCLI_If_you_are_unable_to_complete__ELL")});
        if (textView2 != null) {
            textView2.setText(HtmlCompat.fromHtml(this, format));
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        View findViewById = view.findViewById(m1.smsBtn);
        View findViewById2 = view.findViewById(m1.questionsBtn);
        TextView textView3 = (TextView) view.findViewById(m1.smsText);
        TextView textView4 = (TextView) view.findViewById(m1.questionsText);
        if (this.Q) {
            if (textView3 != null) {
                textView3.setText(z2.n("TXTCLI_SMS_Validation"));
            }
            if (findViewById != null) {
                findViewById.setOnClickListener(this);
            }
        } else if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        if (this.R) {
            if (textView4 != null) {
                textView4.setText(z2.n("TXTCLI_Security_Questions"));
            }
            if (findViewById2 != null) {
                findViewById2.setOnClickListener(this);
            }
        } else if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NonNull View view) {
        super.y0(view);
        d.L(view, w1.L(y7.e().h("revalidation-style")), true);
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return new a();
    }
}
