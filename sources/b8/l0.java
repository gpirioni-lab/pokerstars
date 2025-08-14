package b8;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import b8.p0;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.liveperson.infra.i;
import com.liveperson.infra.l;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.ref.WeakReference;
import o9.m;
import s9.i0;
import sa.n0;
import y7.o;
import y7.p;
import y7.q;
import y7.s;
import y7.t;
import y7.v;
import y7.y;

public class l0 extends Fragment implements o0, m {
    private Handler I;
    private LinearLayout K;
    private TextView L;
    /* access modifiers changed from: private */
    public TextView O;
    private Button P;
    /* access modifiers changed from: private */
    public LinearLayout Q;
    private ImageView[] R;
    private Button S;
    private Button T;
    /* access modifiers changed from: private */
    public p0 X;
    private String Y;
    private String Z;

    /* renamed from: a0  reason: collision with root package name */
    private String f17327a0;

    /* renamed from: f0  reason: collision with root package name */
    private String[] f17328f0;

    /* renamed from: g0  reason: collision with root package name */
    private int f17329g0;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f17330h0 = false;

    /* renamed from: i0  reason: collision with root package name */
    private boolean f17331i0 = false;

    /* renamed from: j0  reason: collision with root package name */
    private boolean f17332j0 = false;
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public b f17333k0 = null;

    class a implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f17334a;

        a(boolean z10) {
            this.f17334a = z10;
        }

        public void onAnimationEnd(Animation animation) {
            if (this.f17334a) {
                if (l0.this.Q != null) {
                    l0.this.Q.requestFocus();
                }
                if (l0.this.O != null) {
                    l0.this.O.requestFocus();
                }
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    private enum b {
        CSAT,
        THANK_YOU
    }

    private static class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<l0> f17336a;

        public c(l0 l0Var) {
            this.f17336a = new WeakReference<>(l0Var);
        }

        public void handleMessage(Message message) {
            WeakReference<l0> weakReference = this.f17336a;
            if (weakReference == null || weakReference.get() == null) {
                u7.c.f17176a.a("FeedbackFragment", "CSAT_FLOW: handleMessage, reference is not available");
                this.f17336a = null;
                return;
            }
            l0 l0Var = this.f17336a.get();
            if (message.what == 3) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("FeedbackFragment", "CSAT_FLOW: handleMessage SLIDE_OUT_FRAGMENT");
                removeCallbacksAndMessages((Object) null);
                if (l0Var != null && !l0Var.isDetached() && l0Var.X != null) {
                    cVar.a("FeedbackFragment", "CSAT_FLOW: Handler, running Slide out fragment from conversation fragment");
                    l0Var.X.U();
                } else if (l0Var != null) {
                    cVar.a("FeedbackFragment", "CSAT_FLOW: feedFragment.isDetached() = " + l0Var.isDetached());
                    cVar.a("FeedbackFragment", "CSAT_FLOW:  feedFragment.mNestedFragmentsContainerCallbacks = " + l0Var.X);
                } else {
                    cVar.d("FeedbackFragment", r7.a.ERR_0000014E, "Feed fragment is null while sliding out");
                }
                if (l0Var != null) {
                    b unused = l0Var.f17333k0 = null;
                } else {
                    cVar.d("FeedbackFragment", r7.a.ERR_0000014E, "Feed fragment is null while setting screen state");
                }
            }
        }
    }

    private void G0(@NonNull View view) {
        m9.a.a(view.findViewById(t.lpui_feedbackLayoutRootView), q.feedback_fragment_background_color);
        m9.a.d(this.O, q.feedback_fragment_title_question);
        m9.a.d(this.L, q.feedback_fragment_rate_text);
        m9.a.d((TextView) view.findViewById(t.lpui_yesno_title), q.feedback_fragment_title_yesno);
    }

    private void H0(@NonNull View view) {
        view.setVisibility(0);
        this.T.setOnClickListener(new i0(this));
        this.S.setOnClickListener(new j0(this));
    }

    private void I0() {
        if (!this.P.isEnabled()) {
            this.P.setEnabled(l.a());
        }
    }

    private void J0(@NonNull View view) {
        ((TextView) view.findViewById(t.lpui_feedback_avatar_view_details_name)).setText(this.Y);
        ImageView imageView = (ImageView) view.findViewById(t.lpui_feedback_avatar_view_details_bubble_avatar);
        if (TextUtils.isEmpty(this.f17327a0)) {
            imageView.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
            imageView.setColorFilter(androidx.core.content.a.getColor(requireContext(), q.agent_avatar_icon_color), PorterDuff.Mode.MULTIPLY);
            return;
        }
        imageView.setColorFilter((ColorFilter) null);
        imageView.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
        i0.a(requireContext()).p(this.f17327a0).p().x(new r9.a()).k(imageView);
    }

    private int K0() {
        if (this.T.isSelected()) {
            return 0;
        }
        if (this.S.isSelected()) {
            return 1;
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(View view) {
        this.S.setSelected(false);
        this.T.setSelected(true);
        I0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0(View view) {
        this.T.setSelected(false);
        this.S.setSelected(true);
        I0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(View view, View view2) {
        int intValue = ((Integer) view.getTag()).intValue();
        if (intValue != this.f17329g0) {
            this.f17329g0 = intValue;
            U0();
            I0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(View view) {
        int K0 = K0();
        u7.c cVar = u7.c.f17176a;
        cVar.i("FeedbackFragment", "Submit button presses. rate: " + this.f17329g0 + ", yesNoQuestionValue = " + K0);
        this.X.b0(this.f17329g0, K0);
        this.X.u0(this.Z, this.f17329g0);
        cVar.a("FeedbackFragment", "CSAT_FLOW: setSubmitListener");
        Y0();
    }

    public static l0 P0(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("AGENT_NAME_KEY", str);
        bundle.putString("AGENT_AVATAR_KEY", str2);
        bundle.putString("AGENT_CONVERSATION_ID_KEY", str3);
        l0 l0Var = new l0();
        l0Var.setArguments(bundle);
        l0Var.f17333k0 = b.CSAT;
        return l0Var;
    }

    private void R0() {
        this.S.setSelected(this.f17330h0);
        this.T.setSelected(this.f17331i0);
        this.P.setEnabled(this.f17332j0);
        u7.c cVar = u7.c.f17176a;
        cVar.a("FeedbackFragment", "CSAT_FLOW: restoreUIState " + this.f17329g0);
    }

    private void S0(View view, View view2) {
        if (m7.b.b(p.show_agent_details_csat)) {
            view2.setVisibility(0);
            if (m7.b.b(p.show_yes_no_question)) {
                view.setVisibility(8);
            }
            J0(view2);
            return;
        }
        view2.setVisibility(8);
    }

    private void T0() {
        int i10 = 0;
        while (true) {
            ImageView[] imageViewArr = this.R;
            if (i10 < imageViewArr.length) {
                ImageView imageView = imageViewArr[i10];
                i10++;
                imageView.setTag(Integer.valueOf(i10));
                imageView.setOnClickListener(new k0(this, imageView));
            } else {
                return;
            }
        }
    }

    private void U0() {
        int i10;
        int i11 = 0;
        while (true) {
            i10 = this.f17329g0;
            if (i11 >= i10) {
                break;
            }
            this.R[i11].setImageResource(s.lpmessaging_ui_star_full);
            if (i11 == this.f17329g0 - 1) {
                String str = i.instance.getApplicationContext().getResources().getString(y.lp_accessibility_selected) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f17328f0[i11];
                this.R[i11].announceForAccessibility(str);
                this.R[i11].setContentDescription(str);
            } else {
                this.R[i11].setContentDescription(this.f17328f0[i11]);
            }
            i11++;
        }
        while (true) {
            ImageView[] imageViewArr = this.R;
            if (i10 >= imageViewArr.length) {
                break;
            }
            imageViewArr[i10].setImageResource(s.lpmessaging_ui_star_empty);
            this.R[i10].setContentDescription(this.f17328f0[i10]);
            i10++;
        }
        int i12 = this.f17329g0 - 1;
        if (i12 >= 0) {
            this.L.setText(this.f17328f0[i12]);
        } else {
            this.L.setText("");
        }
    }

    private void V0() {
        this.P.setOnClickListener(new h0(this));
    }

    private void W0(View view) {
        if (m7.b.b(p.show_yes_no_question)) {
            H0(view);
        } else {
            view.setVisibility(8);
        }
    }

    private void X0() {
        int i10;
        this.f17333k0 = b.THANK_YOU;
        this.P.setVisibility(8);
        this.Q.setVisibility(8);
        this.K.setVisibility(0);
        this.K.requestFocus();
        if (s9.a.a(requireContext())) {
            i10 = 4500;
        } else {
            i10 = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        }
        this.I.sendEmptyMessageDelayed(3, (long) i10);
    }

    private void Y0() {
        if (m7.b.b(p.show_csat_thank_you)) {
            X0();
            return;
        }
        u7.c.f17176a.a("FeedbackFragment", "show thank you page configuration is false");
        this.f17333k0 = null;
        this.I.sendEmptyMessage(3);
    }

    public void M() {
        u7.c.f17176a.a("FeedbackFragment", "CSAT_FLOW: skipFeedBackScreen, sendEmptyMessage SLIDE_OUT_FRAGMENT");
        this.I.sendEmptyMessage(3);
        this.X.b0(-1, -1);
        n0.b().a().f28021l.b();
    }

    public void Q0() {
        if (getParentFragment() instanceof p0) {
            this.X = (p0) getParentFragment();
        } else {
            this.X = new p0.a();
        }
    }

    public boolean Z0() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("FeedbackFragment", "slideOutFragment");
        if (this.I != null) {
            cVar.a("FeedbackFragment", "CSAT_FLOW: slideOutFragment, mStarHandler is not null");
            if (!this.I.hasMessages(3)) {
                this.I.sendEmptyMessage(3);
            } else {
                cVar.a("FeedbackFragment", "CSAT_FLOW: slideOutFragment, there is an identical call in queue on delay");
            }
        } else {
            cVar.a("FeedbackFragment", "CSAT_FLOW: slideOutFragment, mStarHandler IS null, popBackStack");
            if (getParentFragment() != null) {
                getParentFragment().getChildFragmentManager().i1();
            } else {
                cVar.d("FeedbackFragment", r7.a.ERR_0000014F, "slideOutFragment: Attempt to access null parent fragment");
            }
        }
        this.f17333k0 = null;
        return true;
    }

    public void f(boolean z10) {
        if (this.P != null) {
            if (this.S.isSelected() || this.T.isSelected() || this.f17329g0 > 0) {
                this.P.setEnabled(true);
            } else {
                this.P.setEnabled(false);
            }
        }
    }

    public void m0() {
        u7.c.f17176a.a("FeedbackFragment", "CSAT_FLOW: closeFeedBackScreen, sendEmptyMessage SLIDE_OUT_FRAGMENT");
        this.I.sendEmptyMessage(3);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I = new c(this);
        Q0();
        u7.c cVar = u7.c.f17176a;
        cVar.a("FeedbackFragment", "CSAT_FLOW: onCreate " + hashCode());
        if (bundle != null) {
            this.f17333k0 = b.values()[bundle.getInt("screen_state")];
            this.f17329g0 = bundle.getInt("num_stars_selected", 0);
            this.f17330h0 = bundle.getBoolean("yes_button_selected", false);
            this.f17331i0 = bundle.getBoolean("no_button_selected", false);
            this.f17332j0 = bundle.getBoolean("submit_button_selected", false);
            cVar.a("FeedbackFragment", "CSAT_FLOW: restoreUIState, mScreenState = " + this.f17333k0 + " mSelectedStarNumber = " + this.f17329g0);
            return;
        }
        cVar.a("FeedbackFragment", "CSAT_FLOW: NO DATA to restore, mScreenState = " + this.f17333k0);
    }

    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        if (i11 == 0) {
            return null;
        }
        try {
            Animation loadAnimation = AnimationUtils.loadAnimation(getActivity(), i11);
            loadAnimation.setAnimationListener(new a(z10));
            return loadAnimation;
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(v.lpmessaging_ui_feedback_layout, viewGroup, false);
        G0(inflate);
        inflate.setClickable(true);
        Bundle arguments = getArguments();
        this.Y = arguments.getString("AGENT_NAME_KEY", "");
        this.Z = arguments.getString("AGENT_CONVERSATION_ID_KEY", "");
        this.f17327a0 = arguments.getString("AGENT_AVATAR_KEY", "");
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(t.lpui_feedback_layout);
        this.Q = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(t.lpui_stars_layout);
        ImageView[] imageViewArr = new ImageView[5];
        this.R = imageViewArr;
        imageViewArr[0] = (ImageView) linearLayout2.findViewById(t.lpui_star_1);
        this.R[1] = (ImageView) linearLayout2.findViewById(t.lpui_star_2);
        this.R[2] = (ImageView) linearLayout2.findViewById(t.lpui_star_3);
        this.R[3] = (ImageView) linearLayout2.findViewById(t.lpui_star_4);
        this.R[4] = (ImageView) linearLayout2.findViewById(t.lpui_star_5);
        this.f17328f0 = getResources().getStringArray(o.lp_feedback_array);
        this.L = (TextView) this.Q.findViewById(t.lpui_rate_text);
        this.O = (TextView) this.Q.findViewById(t.lpui_feedback_question);
        this.P = (Button) inflate.findViewById(t.lpui_feedback_submit_button);
        this.K = (LinearLayout) inflate.findViewById(t.lpui_feedback_thank_you);
        this.S = (Button) inflate.findViewById(t.lpui_csat_positive_button);
        this.T = (Button) inflate.findViewById(t.lpui_csat_negative_button);
        ViewGroup viewGroup2 = (ViewGroup) this.Q.findViewById(t.lpui_yesno_container);
        View findViewById = this.Q.findViewById(t.lpui_yesno_title);
        View findViewById2 = this.Q.findViewById(t.lpui_feedback_avatar_view_details);
        R0();
        U0();
        this.O.setText(getText(y.lp_feedback_question).toString());
        h8.a.b(this.O, true);
        if (findViewById != null) {
            h8.a.b(findViewById, true);
        }
        W0(viewGroup2);
        S0(viewGroup2, findViewById2);
        T0();
        V0();
        if (this.f17333k0 == b.THANK_YOU) {
            Y0();
        }
        return inflate;
    }

    public void onPause() {
        super.onPause();
        u7.c cVar = u7.c.f17176a;
        cVar.a("FeedbackFragment", "onPause");
        cVar.a("FeedbackFragment", "CSAT_FLOW: onPause, removing message SLIDE_OUT_FRAGMENT");
        this.I.removeMessages(3);
    }

    public void onResume() {
        super.onResume();
        u7.c cVar = u7.c.f17176a;
        cVar.a("FeedbackFragment", "onResume");
        b bVar = this.f17333k0;
        if (bVar == b.THANK_YOU || bVar == null) {
            cVar.a("FeedbackFragment", "CSAT_FLOW: onResume, calling closeFeedBackScreen, mScreenState = " + this.f17333k0);
            m0();
        }
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        boolean z10;
        boolean z11;
        boolean z12;
        u7.c cVar = u7.c.f17176a;
        cVar.a("FeedbackFragment", "CSAT_FLOW: onSaveInstanceState, mSelectedStarNumber = " + this.f17329g0);
        bundle.putInt("num_stars_selected", this.f17329g0);
        Button button = this.S;
        if (button != null) {
            z10 = button.isSelected();
        } else {
            z10 = this.f17330h0;
        }
        bundle.putBoolean("yes_button_selected", z10);
        Button button2 = this.T;
        if (button2 != null) {
            z11 = button2.isSelected();
        } else {
            z11 = this.f17331i0;
        }
        bundle.putBoolean("no_button_selected", z11);
        Button button3 = this.P;
        if (button3 != null) {
            z12 = button3.isEnabled();
        } else {
            z12 = this.f17332j0;
        }
        bundle.putBoolean("submit_button_selected", z12);
        if (this.f17333k0 != null) {
            cVar.a("FeedbackFragment", "CSAT_FLOW: onSaveInstanceState, mScreenState = " + this.f17333k0);
            bundle.putInt("screen_state", this.f17333k0.ordinal());
        }
        super.onSaveInstanceState(bundle);
    }
}
