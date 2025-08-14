package com.pokerstars.casinog.fragments;

import ae.g2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.l0;
import com.pokerstars.casinog.fragments.l1;
import com.pokerstars.mf.MfDialogServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.p8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.VectorString;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.util.Attributes;
import hf.u0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jf.r0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.j1;
import ld.m1;
import ld.o1;
import le.k0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import tf.q;
import we.a;
import we.d2;
import we.g0;
import we.i0;
import we.i2;
import we.p1;
import we.z;
import wf.s0;

public final class tc extends l0 {
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    public static final a f24516s0 = new a((DefaultConstructorMarker) null);

    /* renamed from: t0  reason: collision with root package name */
    private static WeakReference<tc> f24517t0;
    /* access modifiers changed from: private */
    public boolean R;
    /* access modifiers changed from: private */
    public String S;
    private Integer T;
    /* access modifiers changed from: private */
    public boolean X;
    /* access modifiers changed from: private */
    public boolean Y;
    /* access modifiers changed from: private */
    public Error Z;
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public Error f24518a0;
    /* access modifiers changed from: private */

    /* renamed from: f0  reason: collision with root package name */
    public Error f24519f0;

    /* renamed from: g0  reason: collision with root package name */
    private boolean f24520g0;
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    private String f24521h0 = "";
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    private String f24522i0 = "";
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    private String f24523j0 = "";
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public MfDialogServiceDelegate f24524k0;
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public boolean f24525l0;
    /* access modifiers changed from: private */

    /* renamed from: m0  reason: collision with root package name */
    public boolean f24526m0;
    /* access modifiers changed from: private */

    /* renamed from: n0  reason: collision with root package name */
    public boolean f24527n0;

    /* renamed from: o0  reason: collision with root package name */
    private boolean f24528o0;
    /* access modifiers changed from: private */

    /* renamed from: p0  reason: collision with root package name */
    public g2 f24529p0;
    @NotNull

    /* renamed from: q0  reason: collision with root package name */
    private final f f24530q0 = new f(this);

    /* renamed from: r0  reason: collision with root package name */
    private p8 f24531r0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final tc a() {
            return new tc();
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f24532a;

        public b(@NotNull View view) {
            this.f24532a = (TextView) view.findViewById(m1.Eg);
        }

        public final TextView a() {
            return this.f24532a;
        }
    }

    public static final class c extends BaseAdapter {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f24533a;

        public c(@NotNull List<String> list) {
            this.f24533a = list;
        }

        @NotNull
        /* renamed from: a */
        public String getItem(int i10) {
            return this.f24533a.get(i10);
        }

        public int getCount() {
            return this.f24533a.size();
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        @NotNull
        public View getView(int i10, View view, @NotNull ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(f0.y0()).inflate(o1.row_suggestion, viewGroup, false);
                view.setTag(new b(view));
                com.pokerstars.casinog.views.d.K(view, y7.f("signup-suggestions-cell-style"));
            }
            TextView a10 = ((b) view.getTag()).a();
            if (a10 != null) {
                a10.setText(getItem(i10));
            }
            return view;
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24534a;

        d(tc tcVar) {
            this.f24534a = tcVar;
        }

        /* access modifiers changed from: private */
        public static final void f0(tc tcVar) {
            g3.h(tcVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }

        /* access modifiers changed from: private */
        public static final void g0(g2 g2Var, tc tcVar, AdapterView adapterView, View view, int i10, long j10) {
            g2Var.f19564v.setText(p1.C((String) g2Var.E.getAdapter().getItem(i10)));
            g2Var.C.setVisibility(8);
            tc.k2(tcVar, false, 1, (Object) null);
            sd.c.f28159a.x("Suggested UserName", d.a.kBEInputType_dropdown, "Suggested UserName");
            s activity = tcVar.getActivity();
            if (activity != null) {
                i2.f28687a.t(activity.getCurrentFocus());
            }
        }

        public void r(Error error) {
            if (error != null) {
                we.h hVar = we.h.f28672a;
                we.h.j(error.getErrStr(), this.f24534a, false, new uc(this.f24534a), (List) null, 0, (String) null, 112, (Object) null);
            }
        }

        public void s() {
            this.f24534a.f24518a0 = null;
            if (this.f24534a.Y) {
                this.f24534a.Y = false;
                if (this.f24534a.X) {
                    return;
                }
                if (k1.BLACKLIST_CHECK.on()) {
                    this.f24534a.S1();
                } else {
                    this.f24534a.T1();
                }
            }
        }

        public void t(@NotNull Error error) {
            TextInputLayout textInputLayout;
            this.f24534a.Y = false;
            if (this.f24534a.isResumed()) {
                this.f24534a.f24518a0 = error;
                g2 i12 = this.f24534a.f24529p0;
                if (i12 != null) {
                    textInputLayout = i12.f19550h;
                } else {
                    textInputLayout = null;
                }
                if (textInputLayout != null) {
                    textInputLayout.setError(error.getErrStr());
                }
                new ArrayList().add(p1.x(error.getErrStr()));
                if (!this.f24534a.f24525l0) {
                    this.f24534a.f24525l0 = true;
                }
            }
        }

        public void u() {
            this.f24534a.Z = null;
            if (this.f24534a.X) {
                this.f24534a.X = false;
                if (!this.f24534a.Y && this.f24534a.isResumed()) {
                    if (k1.BLACKLIST_CHECK.on()) {
                        this.f24534a.S1();
                    } else {
                        this.f24534a.T1();
                    }
                }
            }
        }

        public void v(@NotNull Error error, VectorString vectorString) {
            g2 i12;
            boolean z10;
            this.f24534a.X = false;
            if (this.f24534a.isResumed() && vectorString != null && (i12 = this.f24534a.f24529p0) != null) {
                tc tcVar = this.f24534a;
                i2.l(i12.f19564v);
                tcVar.Z = error;
                i12.f19565w.setError(error.getErrStr());
                ArrayList arrayList = new ArrayList();
                Editable text = i12.f19564v.getText();
                if (text != null) {
                    z10 = r.E(text);
                } else {
                    z10 = true;
                }
                arrayList.add("username has already been taken. Please choose another username.");
                if ((tcVar.R || (!z10 && tcVar.f24526m0)) && !z10) {
                    sd.c.f28159a.A("Suggested UserName", d.a.kBEInputType_dropdown);
                }
                i12.C.setVisibility(0);
                i12.C.setAlpha(0.0f);
                i12.C.animate().alpha(1.0f).start();
                i12.E.setAdapter(new c(vectorString));
                i12.E.setOnItemClickListener(new vc(i12, tcVar));
            }
        }

        public void x(@NotNull Object obj) {
            if (this.f24534a.isResumed()) {
                g3.h(this.f24534a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
            }
        }

        public void y(@NotNull Error error) {
            we.f0.k(we.f0.f28664a, error.getMessage(), true, error.getTitle(), false, false, "@info-dialog-style", this.f24534a.getTag(), (Navigator.DialogPriority) null, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE, (Object) null);
        }
    }

    public static final class e extends MfDialogServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24535a;

        e(tc tcVar) {
            this.f24535a = tcVar;
        }

        public void c(int i10, @NotNull String str) {
            Button button;
            String str2;
            if (i10 == 105) {
                if (!Intrinsics.a(str, "EVENT_DIALOG_RESUMED")) {
                    b();
                    this.f24535a.f24524k0 = null;
                }
                if (Intrinsics.a(str, "EVENT_LEAVE_ACCEPTED")) {
                    o8.f31506c.G(true);
                    g2 i12 = this.f24535a.f24529p0;
                    if (i12 != null && (button = i12.f19562t) != null) {
                        button.callOnClick();
                    }
                }
            } else if (i10 == 111) {
                if (!Intrinsics.a(str, "EVENT_DIALOG_RESUMED")) {
                    b();
                    this.f24535a.f24524k0 = null;
                }
                if (Intrinsics.a(str, "EVENT_LEAVE_ACCEPTED")) {
                    q.a aVar = tf.q.f39874p0;
                    tf.q c10 = aVar.c();
                    if (c10 instanceof tf.d) {
                        str2 = tf.f.f39827v0.o();
                    } else if (c10 instanceof tf.f) {
                        str2 = tf.d.f39816v0.o();
                    } else if (c10 instanceof tf.l) {
                        str2 = tf.d.f39816v0.o();
                    } else {
                        str2 = aVar.c().o();
                    }
                    String D1 = MfLobbyService.n1().D1(str2);
                    if (p1.u(D1)) {
                        f0.A0().w1(D1);
                    }
                }
            }
        }
    }

    public static final class f extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24536a;

        f(tc tcVar) {
            this.f24536a = tcVar;
        }

        public void g(boolean z10) {
            View view;
            if (!z10 && (view = this.f24536a.getView()) != null) {
                this.f24536a.y0(view);
            }
        }
    }

    static final class g extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final g f24537l = new g();

        g() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    public static final class h extends p8 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24538a;

        h(tc tcVar) {
            this.f24538a = tcVar;
        }

        public void c() {
            this.f24538a.V1();
        }
    }

    public static final class i extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24539a;

        i(tc tcVar) {
            this.f24539a = tcVar;
        }

        public void a(@NotNull String str) {
            this.f24539a.Z = null;
        }
    }

    public static final class j extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24540a;

        j(tc tcVar) {
            this.f24540a = tcVar;
        }

        public void a(@NotNull String str) {
            this.f24540a.f24519f0 = null;
        }
    }

    public static final class k extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24541a;

        k(tc tcVar) {
            this.f24541a = tcVar;
        }

        public void a(@NotNull String str) {
            this.f24541a.f24518a0 = null;
        }
    }

    public static final class l implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g2 f24542a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ tc f24543b;

        l(g2 g2Var, tc tcVar) {
            this.f24542a = g2Var;
            this.f24543b = tcVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            this.f24542a.f19544b.setEnabled(true);
            this.f24543b.f24527n0 = true;
        }
    }

    public static final class m implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g2 f24544a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ tc f24545b;

        m(g2 g2Var, tc tcVar) {
            this.f24544a = g2Var;
            this.f24545b = tcVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            this.f24544a.f19557o.setEnabled(true);
            this.f24544a.f19568z.setEnabled(true);
            if (!tf.q.f39874p0.c().O()) {
                this.f24545b.f24527n0 = true;
            }
        }
    }

    static final class n extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final n f24546l = new n();

        n() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    static final class o extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final o f24547l = new o();

        o() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    public static final class p implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24548a;

        p(tc tcVar) {
            this.f24548a = tcVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            this.f24548a.f24527n0 = true;
        }
    }

    public static final class q implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ tc f24549a;

        q(tc tcVar) {
            this.f24549a = tcVar;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error == null && this.f24549a.isResumed()) {
                tc tcVar = this.f24549a;
                if (obj2 != null) {
                    str = obj2.toString();
                } else {
                    str = null;
                }
                tcVar.S = str;
                this.f24549a.b2();
            }
        }
    }

    public static final class r extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f24550a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f24551b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f24552c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ tc f24553d;

        r(int i10, int i11, long j10, tc tcVar) {
            this.f24550a = i10;
            this.f24551b = i11;
            this.f24552c = j10;
            this.f24553d = tcVar;
        }

        /* access modifiers changed from: private */
        public static final void b(tc tcVar, ValueAnimator valueAnimator) {
            TextView textView;
            g2 i12 = tcVar.f24529p0;
            if (i12 != null && (textView = i12.f19559q) != null) {
                textView.setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(this.f24550a), Integer.valueOf(this.f24551b)});
            ofObject.setDuration(this.f24552c);
            ofObject.addUpdateListener(new wc(this.f24553d));
            ofObject.start();
        }
    }

    private final void A1() {
        this.f24524k0 = new e(this);
    }

    private final boolean B1(AcceptanceStatus acceptanceStatus, TextInputLayout textInputLayout, boolean z10) {
        Iterator it = acceptanceStatus.getCriteria().iterator();
        while (it.hasNext()) {
            AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) it.next();
            boolean unused = s.W(acceptanceCriterion.getLabel(), z2.f31909a.s(), false, 2, (Object) null);
            if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeError) {
                String label = acceptanceCriterion.getLabel();
                ArrayList arrayList = new ArrayList();
                textInputLayout.setError(label);
                arrayList.add(p1.x(label));
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static final tc C1() {
        return f24516s0.a();
    }

    /* access modifiers changed from: private */
    public static final void D1(tc tcVar) {
        g3.h(tcVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void E1(tc tcVar) {
        tcVar.R = true;
    }

    /* access modifiers changed from: private */
    public static final boolean F1(g2 g2Var, View view, MotionEvent motionEvent) {
        if (g2Var.C.getVisibility() != 0) {
            return false;
        }
        g2Var.C.setVisibility(8);
        return false;
    }

    /* access modifiers changed from: private */
    public static final void G1(tc tcVar, g2 g2Var, View view) {
        a.C0444a aVar;
        tc tcVar2;
        tcVar.f24526m0 = true;
        tcVar.f24527n0 = false;
        g2Var.f19551i.requestFocus();
        f0.M.postDelayed(new gc(), 250);
        g2Var.f19557o.setEnabled(false);
        g2Var.f19568z.setEnabled(false);
        tcVar.f24520g0 = true;
        tcVar.R = false;
        k1 k1Var = k1.UNI_CLIENT;
        if (k1Var.on()) {
            aVar = a.C0444a.CURRENT_CLUSTER;
        } else {
            aVar = a.C0444a.ALL;
        }
        WeakReference<tc> weakReference = f24517t0;
        if (weakReference != null && (tcVar2 = weakReference.get()) != null) {
            g3.J(be.o.f20652n0.a(aVar, k1Var.on()), tcVar2, Navigator.AnimationType.DEFAULT, new m(g2Var, tcVar));
        }
    }

    /* access modifiers changed from: private */
    public static final void H1() {
        sd.c.f28159a.q("province");
    }

    /* access modifiers changed from: private */
    public static final void I1(g2 g2Var, tc tcVar, View view) {
        z.b(g.f24537l);
        g2Var.f19551i.requestFocus();
        f0.M.postDelayed(new hc(), 250);
        tcVar.f24520g0 = true;
        if (!tcVar.j2(true) || !tcVar.g2(true) || !tcVar.e2(true) || !tcVar.m2() || !tcVar.i2() || !tcVar.l2() || !tcVar.c2() || !tcVar.d2()) {
            tcVar.f24520g0 = false;
            return;
        }
        String valueOf = String.valueOf(g2Var.f19564v.getText());
        String valueOf2 = String.valueOf(g2Var.f19555m.getText());
        String valueOf3 = String.valueOf(g2Var.f19549g.getText());
        if (k1.GDPR.on()) {
            tcVar.X = true;
            tcVar.Y = true;
            sd.c cVar = sd.c.f28159a;
            cVar.b(MfRAMService.R1().a1(valueOf), mpsrvConstants.PYRErrorContextSignUp, "userId");
            cVar.b(MfRAMService.R1().Y0(valueOf3), mpsrvConstants.PYRErrorContextSignUp, "email");
        } else {
            l0.J0(tcVar, valueOf, valueOf2, valueOf3, g2Var.f19554l.isChecked(), (String) null, (Date) null, (Long) null, (String) null, 240, (Object) null);
        }
        l0.a aVar = l0.O;
        aVar.c(aVar.b() + (SystemClock.elapsedRealtime() - aVar.a()));
    }

    /* access modifiers changed from: private */
    public static final void J1() {
        sd.c.f28159a.q("next");
    }

    /* access modifiers changed from: private */
    public static final void K1(View view) {
    }

    /* access modifiers changed from: private */
    public static final void L1(tc tcVar, g2 g2Var, View view, boolean z10) {
        boolean z11;
        if (z10 || tcVar.Z != null) {
            if (tcVar.R && z10) {
                sd.c.f28159a.A("userId", d.a.kBEInputType_text);
            }
        } else if (tcVar.R) {
            Editable text = g2Var.f19564v.getText();
            if (text == null || !r.E(text)) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                tcVar.Z = new Error();
                g2Var.f19565w.setError(z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                sd.c.f28159a.w("FIELD_CANNOT_BE_EMPTY", "", mpsrvConstants.PYRErrorContextSignUp, "userId");
                return;
            }
            if ((tcVar.f24526m0 && !Intrinsics.a(String.valueOf(g2Var.f19564v.getText()), tcVar.f24522i0)) || (!tcVar.f24520g0 && !Intrinsics.a(String.valueOf(g2Var.f19564v.getText()), tcVar.f24522i0))) {
                tcVar.f24522i0 = String.valueOf(g2Var.f19564v.getText());
                sd.c.f28159a.x("userId", d.a.kBEInputType_text, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
            if (tcVar.f24527n0 && k2(tcVar, false, 1, (Object) null)) {
                sd.c.f28159a.b(MfRAMService.R1().a1(String.valueOf(g2Var.f19564v.getText())), mpsrvConstants.PYRErrorContextSignUp, "userId");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void M1(tc tcVar, g2 g2Var, View view, boolean z10) {
        if (z10 || !tcVar.R || tcVar.f24519f0 != null) {
            if (z10 && tcVar.R) {
                sd.c.f28159a.A("password", d.a.kBEInputType_text);
            }
        } else if (r.E(String.valueOf(g2Var.f19555m.getText()))) {
            tcVar.f24519f0 = new Error();
            g2Var.f19556n.setError(z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            sd.c.f28159a.w("FIELD_CANNOT_BE_EMPTY", "", mpsrvConstants.PYRErrorContextSignUp, "password");
        } else {
            if ((tcVar.f24526m0 && !Intrinsics.a(tcVar.f24523j0, String.valueOf(g2Var.f19555m.getText()))) || (!tcVar.f24520g0 && !Intrinsics.a(tcVar.f24523j0, String.valueOf(g2Var.f19555m.getText())))) {
                tcVar.f24523j0 = String.valueOf(g2Var.f19555m.getText());
                sd.c.f28159a.x("password", d.a.kBEInputType_text, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
            h2(tcVar, false, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void N1(g2 g2Var, View view) {
        int i10;
        TransformationMethod transformationMethod;
        EditText editText = g2Var.f19556n.getEditText();
        if (editText != null) {
            i10 = editText.getSelectionEnd();
        } else {
            i10 = 0;
        }
        if (editText != null) {
            transformationMethod = editText.getTransformationMethod();
        } else {
            transformationMethod = null;
        }
        boolean z10 = transformationMethod instanceof PasswordTransformationMethod;
        if (z10) {
            if (editText != null) {
                editText.setTransformationMethod((TransformationMethod) null);
            }
        } else if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        sd.c.f28159a.x("securePassword", d.a.kBEInputType_switch, s.n1(String.valueOf(!z10)).toString());
        if (editText != null) {
            editText.setSelection(i10);
        }
    }

    /* access modifiers changed from: private */
    public static final void O1(tc tcVar, g2 g2Var, View view, boolean z10) {
        if (!z10 && tcVar.f24518a0 == null) {
            if ((tcVar.f24526m0 || (tcVar.R && !tcVar.f24520g0)) && (!r.E(String.valueOf(g2Var.f19549g.getText()))) && !Intrinsics.a(tcVar.f24521h0, String.valueOf(g2Var.f19549g.getText()))) {
                tcVar.f24521h0 = String.valueOf(g2Var.f19549g.getText());
                sd.c.f28159a.x("email", d.a.kBEInputType_text, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
            if (f2(tcVar, false, 1, (Object) null)) {
                sd.c.f28159a.b(MfRAMService.R1().Y0(String.valueOf(g2Var.f19549g.getText())), mpsrvConstants.PYRErrorContextSignUp, "email");
            }
        }
        if (z10 && tcVar.R) {
            sd.c.f28159a.A("email", d.a.kBEInputType_text);
        }
    }

    /* access modifiers changed from: private */
    public static final void P1(tc tcVar, g2 g2Var, View view) {
        tc tcVar2;
        tcVar.f24526m0 = true;
        tcVar.f24520g0 = true;
        tcVar.f24527n0 = false;
        g2Var.f19551i.requestFocus();
        f0.M.postDelayed(new ic(), 250);
        g2Var.f19544b.setEnabled(false);
        tcVar.f24520g0 = true;
        tcVar.R = false;
        WeakReference<tc> weakReference = f24517t0;
        if (weakReference != null && (tcVar2 = weakReference.get()) != null) {
            g3.J(be.h.f20635h0.a(), tcVar2, Navigator.AnimationType.DEFAULT, new l(g2Var, tcVar));
        }
    }

    /* access modifiers changed from: private */
    public static final void Q1() {
        sd.c.f28159a.q(Attributes.COUNTRY);
    }

    /* access modifiers changed from: private */
    public static final void R1(tc tcVar) {
        tcVar.R = true;
    }

    /* access modifiers changed from: private */
    public final void S1() {
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        TextInputEditText textInputEditText3;
        Editable editable;
        Editable editable2;
        Editable editable3;
        TextInputEditText textInputEditText4;
        TextInputEditText textInputEditText5;
        TextInputEditText textInputEditText6;
        if (this.Z == null && this.f24518a0 == null) {
            g2 g2Var = this.f24529p0;
            if (g2Var != null) {
                textInputEditText = g2Var.f19564v;
            } else {
                textInputEditText = null;
            }
            if (textInputEditText != null) {
                if (g2Var != null) {
                    textInputEditText2 = g2Var.f19555m;
                } else {
                    textInputEditText2 = null;
                }
                if (textInputEditText2 != null) {
                    if (g2Var != null) {
                        textInputEditText3 = g2Var.f19549g;
                    } else {
                        textInputEditText3 = null;
                    }
                    if (textInputEditText3 != null) {
                        if (g2Var == null || (textInputEditText6 = g2Var.f19564v) == null) {
                            editable = null;
                        } else {
                            editable = textInputEditText6.getText();
                        }
                        String valueOf = String.valueOf(editable);
                        g2 g2Var2 = this.f24529p0;
                        if (g2Var2 == null || (textInputEditText5 = g2Var2.f19555m) == null) {
                            editable2 = null;
                        } else {
                            editable2 = textInputEditText5.getText();
                        }
                        String valueOf2 = String.valueOf(editable2);
                        g2 g2Var3 = this.f24529p0;
                        if (g2Var3 == null || (textInputEditText4 = g2Var3.f19549g) == null) {
                            editable3 = null;
                        } else {
                            editable3 = textInputEditText4.getText();
                        }
                        w a10 = w.f24661g0.a(valueOf, valueOf2, String.valueOf(editable3));
                        z.b(n.f24546l);
                        g3.J(a10, this, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void T1() {
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        TextInputEditText textInputEditText3;
        Editable editable;
        Editable editable2;
        Editable editable3;
        TextInputEditText textInputEditText4;
        TextInputEditText textInputEditText5;
        TextInputEditText textInputEditText6;
        if (this.Z == null && this.f24518a0 == null) {
            g2 g2Var = this.f24529p0;
            if (g2Var != null) {
                textInputEditText = g2Var.f19564v;
            } else {
                textInputEditText = null;
            }
            if (textInputEditText != null) {
                if (g2Var != null) {
                    textInputEditText2 = g2Var.f19555m;
                } else {
                    textInputEditText2 = null;
                }
                if (textInputEditText2 != null) {
                    if (g2Var != null) {
                        textInputEditText3 = g2Var.f19549g;
                    } else {
                        textInputEditText3 = null;
                    }
                    if (textInputEditText3 != null) {
                        if (g2Var == null || (textInputEditText6 = g2Var.f19564v) == null) {
                            editable = null;
                        } else {
                            editable = textInputEditText6.getText();
                        }
                        String valueOf = String.valueOf(editable);
                        g2 g2Var2 = this.f24529p0;
                        if (g2Var2 == null || (textInputEditText5 = g2Var2.f19555m) == null) {
                            editable2 = null;
                        } else {
                            editable2 = textInputEditText5.getText();
                        }
                        String valueOf2 = String.valueOf(editable2);
                        g2 g2Var3 = this.f24529p0;
                        if (g2Var3 == null || (textInputEditText4 = g2Var3.f19549g) == null) {
                            editable3 = null;
                        } else {
                            editable3 = textInputEditText4.getText();
                        }
                        l1 d10 = l1.a.d(l1.X, valueOf, valueOf2, String.valueOf(editable3), (Date) null, (Long) null, (String) null, 56, (Object) null);
                        z.b(o.f24547l);
                        g3.J(d10, this, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
                    }
                }
            }
        }
    }

    private final boolean U1(String str, String str2) {
        Fragment r10 = g3.r();
        if (r10 == null) {
            return false;
        }
        String lowerCase = (str + str2).toLowerCase(Locale.ROOT);
        JsonObject J = u0.J("sn.caon_unsupported_province", y6.b.DIALOG);
        J.addProperty("caller_id", (Number) 111);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(RemoteConfigConstants.ResponseFieldKey.STATE, lowerCase);
        jsonObject.addProperty("ng_region", str2);
        jsonObject.addProperty("ng_country", str);
        Unit unit = Unit.f39065a;
        J.add("ngData", jsonObject);
        hf.i.j().g(r10, J);
        A1();
        return false;
    }

    /* access modifiers changed from: private */
    public final void V1() {
        g2 g2Var = this.f24529p0;
        ImageView imageView = g2Var != null ? g2Var.f19563u : null;
        if (imageView != null) {
            imageView.setVisibility(k1.TRUST_ICON.on() ? 0 : 4);
        }
    }

    /* access modifiers changed from: private */
    public static final void W1(tc tcVar) {
        g3.h(tcVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    private final void Y1() {
        String str;
        Fragment r10 = g3.r();
        if (r10 != null) {
            k0 u22 = MfRAMService.R1().u2();
            if (u22 != null) {
                str = u22.a();
            } else {
                str = null;
            }
            JsonObject J = u0.J("sn.prompt-confirm-state", y6.b.DIALOG);
            J.addProperty("caller_id", (Number) 105);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(RemoteConfigConstants.ResponseFieldKey.STATE, str);
            Unit unit = Unit.f39065a;
            J.add("ngData", jsonObject);
            if (str != null) {
                hf.i.j().g(r10, J);
                A1();
            }
        }
    }

    private final void Z1() {
        TextView textView;
        Object obj;
        String str;
        String str2;
        this.f24526m0 = false;
        if (isResumed()) {
            MfRAMService R1 = MfRAMService.R1();
            String c10 = R1.q2().c();
            if (!we.a.a(c10, R1.u2())) {
                R1.y6((k0) null);
            }
            g2 g2Var = this.f24529p0;
            if (g2Var != null) {
                textView = g2Var.f19546d;
            } else {
                textView = null;
            }
            if (textView != null) {
                textView.setText(we.a.b(c10));
            }
            if (k1.GDPR.off()) {
                if (this.S == null) {
                    g9.n().x("mc_eula", PYRWebTokenType.PYRT_None, new q(this));
                } else {
                    b2();
                }
            }
            g2 g2Var2 = this.f24529p0;
            if (g2Var2 != null) {
                boolean n42 = R1.n4(c10);
                boolean z10 = true;
                if (!(!we.a.h(c10, (a.C0444a) null, 2, (Object) null).isEmpty()) || !n42) {
                    z10 = false;
                }
                boolean on2 = k1.UNI_CLIENT.on();
                if (z10) {
                    g2Var2.f19557o.setVisibility(0);
                    TextView textView2 = g2Var2.f19561s;
                    k0 u22 = R1.u2();
                    if (u22 != null) {
                        str2 = u22.b();
                    } else {
                        str2 = null;
                    }
                    textView2.setText(str2);
                    g2Var2.f19559q.setText(z2.r("TXTCLI_A_State_Province_is_required_f_ELL", R1.q2().d(f0.y0()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
                } else {
                    g2Var2.f19557o.setVisibility(8);
                }
                if (on2) {
                    g2Var2.f19568z.setVisibility(0);
                    g2Var2.f19567y.setText(z2.r("TXTCLI_State_territory", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                    if (R1.u2() != null) {
                        TextView textView3 = g2Var2.A;
                        k0 u23 = R1.u2();
                        if (u23 != null) {
                            str = u23.b();
                        } else {
                            str = null;
                        }
                        textView3.setText(str);
                    } else {
                        Iterator it = we.a.h((String) null, (a.C0444a) null, 3, (Object) null).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (Intrinsics.a(((k0) obj).a(), tf.q.f39874p0.c().o())) {
                                break;
                            }
                        }
                        k0 k0Var = (k0) obj;
                        if (k0Var != null) {
                            g2Var2.A.setText(k0Var.b());
                            R1.y6(k0Var);
                        }
                    }
                } else {
                    g2Var2.f19568z.setVisibility(8);
                }
                if (!z10 && !on2) {
                    R1.y6((k0) null);
                }
            }
            f0.M.postDelayed(new fc(this), 1000);
        }
    }

    /* access modifiers changed from: private */
    public static final void a2(tc tcVar) {
        tcVar.R = true;
    }

    /* access modifiers changed from: private */
    public final void b2() {
        String str;
        g2 g2Var = this.f24529p0;
        if (g2Var != null) {
            if (tf.q.f39874p0.c().P()) {
                str = "TXTCLI_I_am_at_least_N0_years_of_age__ELL_1";
            } else {
                str = "TXTMOB_By_creating_accountX_I_confirm_ELL";
            }
            g2Var.f19548f.setText(p1.n(z2.r(str, MfRAMService.R1().p1(), p1.C(this.S), (String) null, (String) null, (String) null, 56, (Object) null)));
        }
    }

    private final boolean c2() {
        boolean z10;
        String a10;
        String a11;
        le.i q22 = MfRAMService.R1().q2();
        if (!r.B(q22.c(), "CA", true)) {
            return true;
        }
        k0 u22 = MfRAMService.R1().u2();
        if (u22 == null || !r.B(u22.a(), "ON", true)) {
            z10 = false;
        } else {
            z10 = true;
        }
        tf.q c10 = tf.q.f39874p0.c();
        String str = "";
        if (k1.CAON_APP_AVAILABLE.on()) {
            if (!z10) {
                return true;
            }
            String c11 = q22.c();
            if (!(u22 == null || (a11 = u22.a()) == null)) {
                str = a11;
            }
            return U1(c11, str);
        } else if (!(c10 instanceof tf.d) || z10) {
            return true;
        } else {
            String c12 = q22.c();
            if (!(u22 == null || (a10 = u22.a()) == null)) {
                str = a10;
            }
            return U1(c12, str);
        }
    }

    private final boolean d2() {
        String str;
        le.i q22 = MfRAMService.R1().q2();
        k0 u22 = MfRAMService.R1().u2();
        tf.q c10 = tf.q.f39874p0.c();
        String c11 = q22.c();
        if (u22 != null) {
            str = u22.a();
        } else {
            str = null;
        }
        boolean d10 = c10.d(c11, str);
        if (!d10) {
            we.h.j(z2.r("TXTWCL_SorryX_this_version_of_XXBrand_ELL", com.pokerstars.mf.l1.c(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null) + "\n\n" + z2.r("TXTMOB_Please_check_the_PokerStarsX_s_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), this, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
        }
        return d10;
    }

    private final boolean e2(boolean z10) {
        TextInputLayout textInputLayout;
        Editable editable;
        String str;
        boolean z11;
        TextInputLayout textInputLayout2;
        TextInputLayout textInputLayout3;
        TextInputLayout textInputLayout4;
        TextInputEditText textInputEditText;
        this.f24525l0 = false;
        CharSequence charSequence = null;
        this.f24518a0 = null;
        g2 g2Var = this.f24529p0;
        if (g2Var != null) {
            textInputLayout = g2Var.f19550h;
        } else {
            textInputLayout = null;
        }
        if (textInputLayout != null) {
            textInputLayout.setError((CharSequence) null);
        }
        g2 g2Var2 = this.f24529p0;
        if (g2Var2 == null || (textInputEditText = g2Var2.f19549g) == null) {
            editable = null;
        } else {
            editable = textInputEditText.getText();
        }
        String valueOf = String.valueOf(editable);
        int a10 = d2.f28646a.a(valueOf);
        if (a10 == 1) {
            g2 g2Var3 = this.f24529p0;
            if (g2Var3 != null) {
                textInputLayout3 = g2Var3.f19550h;
            } else {
                textInputLayout3 = null;
            }
            if (textInputLayout3 != null) {
                textInputLayout3.setError(z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            str = "FIELD_CANNOT_BE_EMPTY";
        } else if (a10 != 2) {
            str = "";
        } else {
            g2 g2Var4 = this.f24529p0;
            if (g2Var4 != null) {
                textInputLayout4 = g2Var4.f19550h;
            } else {
                textInputLayout4 = null;
            }
            if (textInputLayout4 != null) {
                textInputLayout4.setError(z2.r("TXTCLI_Email_address_is_not_valid", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            str = "INVALID_EMAIL";
        }
        g2 g2Var5 = this.f24529p0;
        if (!(g2Var5 == null || (textInputLayout2 = g2Var5.f19550h) == null)) {
            charSequence = textInputLayout2.getError();
        }
        String valueOf2 = String.valueOf(charSequence);
        ArrayList arrayList = new ArrayList();
        if (a10 != 0) {
            arrayList.add(p1.x(valueOf2));
            this.f24525l0 = true;
            this.f24518a0 = new Error();
            if (!z10) {
                sd.c.f28159a.w(str, "", mpsrvConstants.PYRErrorContextSignUp, "email");
            }
        }
        if ((!Intrinsics.a(valueOf, this.f24521h0) && !(z11 = this.f24520g0) && a10 != 0 && this.R && !z11 && !z10) || (this.f24526m0 && !z10)) {
            this.f24521h0 = valueOf;
        }
        if (a10 == 0) {
            return true;
        }
        return false;
    }

    static /* synthetic */ boolean f2(tc tcVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return tcVar.e2(z10);
    }

    private final boolean g2(boolean z10) {
        g2 g2Var = this.f24529p0;
        if (g2Var == null) {
            return false;
        }
        g2Var.f19556n.setError((CharSequence) null);
        this.f24519f0 = null;
        String valueOf = String.valueOf(g2Var.f19564v.getText());
        String valueOf2 = String.valueOf(g2Var.f19555m.getText());
        long generateNewRequestId = Configuration.generateNewRequestId();
        sd.c.f28159a.b(generateNewRequestId, mpsrvConstants.PYRErrorContextSignUp, "password");
        if (B1(Authentication.checkPasswordStrength(valueOf, valueOf2, generateNewRequestId), g2Var.f19556n, z10)) {
            return true;
        }
        this.f24519f0 = new Error();
        return false;
    }

    static /* synthetic */ boolean h2(tc tcVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return tcVar.g2(z10);
    }

    private final boolean i2() {
        boolean z10;
        g2 g2Var = this.f24529p0;
        if (g2Var == null) {
            return false;
        }
        if (g2Var.f19557o.getVisibility() == 0) {
            if (g2Var.f19561s.getText().length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                n2();
                return false;
            }
        }
        return true;
    }

    private final boolean j2(boolean z10) {
        g2 g2Var = this.f24529p0;
        if (g2Var == null) {
            return false;
        }
        g2Var.f19565w.setError((CharSequence) null);
        this.Z = null;
        String valueOf = String.valueOf(g2Var.f19564v.getText());
        long generateNewRequestId = Configuration.generateNewRequestId();
        sd.c.f28159a.b(generateNewRequestId, mpsrvConstants.PYRErrorContextSignUp, "userId");
        boolean B1 = B1(Authentication.checkStarsIdStrength(valueOf, generateNewRequestId), g2Var.f19565w, true);
        if (!B1) {
            this.Z = new Error();
        }
        if ((!r.E(this.f24523j0)) && Intrinsics.a(this.f24523j0, String.valueOf(g2Var.f19555m.getText())) && !s.W(this.f24523j0, this.f24522i0, false, 2, (Object) null)) {
            this.f24519f0 = null;
        }
        return B1;
    }

    static /* synthetic */ boolean k2(tc tcVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return tcVar.j2(z10);
    }

    private final boolean l2() {
        if (!k1.UNI_CLIENT.on() || o8.f31506c.w()) {
            return true;
        }
        Y1();
        return false;
    }

    private final boolean m2() {
        if (!tf.q.f39874p0.c().L() || k1.GDPR.on()) {
            return true;
        }
        g2 g2Var = this.f24529p0;
        if (g2Var == null) {
            return false;
        }
        if (g2Var.F.isChecked()) {
            g2Var.G.setVisibility(4);
            return true;
        }
        g2Var.G.setText(z2.r("TXTCLI_To_continue_you_must_agree_to__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        g2Var.G.setVisibility(0);
        String obj = g2Var.G.getText().toString();
        if (!this.f24520g0) {
            sd.c.f28159a.u(obj);
        }
        return false;
    }

    private final void n2() {
        int i10;
        Integer num = this.T;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = androidx.core.content.res.h.d(getResources(), j1.starsGrey, (Resources.Theme) null);
        }
        int i11 = i10;
        int d10 = androidx.core.content.res.h.d(getResources(), j1.starsRed, (Resources.Theme) null);
        ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i11), Integer.valueOf(d10)});
        ofObject.setDuration(500);
        ofObject.addUpdateListener(new jc(this));
        ofObject.start();
        ofObject.addListener(new r(d10, i11, 500, this));
    }

    /* access modifiers changed from: private */
    public static final void o2(tc tcVar, ValueAnimator valueAnimator) {
        TextView textView;
        g2 g2Var = tcVar.f24529p0;
        if (g2Var != null && (textView = g2Var.f19559q) != null) {
            textView.setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public final void X1() {
        if (!tf.q.f39874p0.c().O() || this.f24528o0) {
            this.f24527n0 = true;
            return;
        }
        this.f24527n0 = false;
        this.f24528o0 = true;
        N0(new p(this));
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public Class<r0> getStateToFinishOnDismiss() {
        return r0.class;
    }

    @NotNull
    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_STYLE : "@platform-screen-full-screen";
    }

    @NotNull
    public String i0() {
        return "sn.native.signup";
    }

    public boolean onBackPressed() {
        this.f24520g0 = true;
        this.R = false;
        f0.M.postDelayed(new bc(this), 25);
        return true;
    }

    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(4);
        }
    }

    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        g2 c10 = g2.c(layoutInflater, viewGroup, false);
        this.f24529p0 = c10;
        return c10.b();
    }

    public void onDestroy() {
        super.onDestroy();
        MfRAMService.R1().u6((le.i) null);
        MfRAMService.R1().y6((k0) null);
    }

    public void onDestroyView() {
        TextInputEditText textInputEditText;
        g2 g2Var = this.f24529p0;
        if (g2Var != null) {
            textInputEditText = g2Var.f19564v;
        } else {
            textInputEditText = null;
        }
        i2.l(textInputEditText);
        p8 p8Var = this.f24531r0;
        if (p8Var != null) {
            p8Var.a();
        }
        this.f24531r0 = null;
        f24517t0 = null;
        this.f24529p0 = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        if (z10) {
            this.f24526m0 = false;
            this.f24520g0 = false;
        }
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.B(z10);
        }
        if (z10) {
            g2 g2Var = this.f24529p0;
            if (g2Var != null && !TextUtils.isEmpty(g2Var.f19549g.getText()) && e2(true)) {
                sd.c.f28159a.b(MfRAMService.R1().Y0(String.valueOf(g2Var.f19549g.getText())), mpsrvConstants.PYRErrorContextSignUp, "email");
            }
        } else {
            View view = getView();
            if (view != null) {
                view.requestFocus();
            }
            i2.l(getView());
        }
        Z1();
    }

    public void onPause() {
        super.onPause();
        this.R = false;
    }

    public void onResume() {
        super.onResume();
        this.f24526m0 = false;
        Z1();
        this.f24520g0 = false;
        X1();
        f0.M.postDelayed(new kc(this), 1000);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        f24517t0 = new WeakReference<>(this);
        g2 g2Var = this.f24529p0;
        if (g2Var != null) {
            this.T = Integer.valueOf(g2Var.f19559q.getCurrentTextColor());
            g2Var.f19560r.setText(z2.r("TXTCLI_State___Province", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g2Var.f19559q.setText(z2.r("TXTCLI_A_State_Province_is_required_f_ELL", MfRAMService.R1().q2().d(f0.y0()), (String) null, (String) null, (String) null, (String) null, 60, (Object) null));
            g2Var.D.setText(z2.r("TXTMOB_Please_choose_one_of_the_avail_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g2Var.B.setOnTouchListener(new lc(g2Var));
            g2Var.f19565w.setHint((CharSequence) z2.r("TXTCLI_Stars_ID", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g2Var.f19564v.setHint("");
            g2Var.f19564v.setOnFocusChangeListener(new mc(this, g2Var));
            g2Var.f19564v.addTextChangedListener(new i(this));
            qe.f h10 = j4.f31247a.h(s0.Username);
            TextInputEditText textInputEditText = g2Var.f19564v;
            InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(h10.getMax());
            int i10 = 0;
            i0 i0Var = new i0(h10, (wf.j) null, 2, (DefaultConstructorMarker) null);
            boolean z10 = true;
            textInputEditText.setFilters(new InputFilter[]{lengthFilter, i0Var});
            g2Var.f19556n.setHint((CharSequence) z2.r("TXTCLI_Password", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g2Var.f19555m.setHint("");
            g2Var.f19555m.setOnFocusChangeListener(new nc(this, g2Var));
            g2Var.f19555m.addTextChangedListener(new j(this));
            g2Var.f19556n.setEndIconOnClickListener(new oc(g2Var));
            g2Var.f19550h.setHint((CharSequence) z2.r("TXTCLI_Email", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g2Var.f19549g.setHint("");
            g2Var.f19549g.setOnFocusChangeListener(new pc(this, g2Var));
            g2Var.f19549g.addTextChangedListener(new k(this));
            g2Var.f19544b.setOnClickListener(new qc(this, g2Var));
            rc rcVar = new rc(this, g2Var);
            g2Var.f19557o.setOnClickListener(rcVar);
            g2Var.f19568z.setOnClickListener(rcVar);
            if (k1.GDPR.on()) {
                g2Var.f19548f.setVisibility(8);
                g2Var.H.setVisibility(8);
                g2Var.f19554l.setVisibility(8);
            } else {
                g2Var.f19548f.setMovementMethod(LinkMovementMethod.getInstance());
                Z1();
                q.a aVar = tf.q.f39874p0;
                if (aVar.c().L()) {
                    g2Var.F.setText(z2.r("TXTMOB_I_agree_to_the_terms_of_the_EU_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                } else {
                    g2Var.H.setVisibility(8);
                }
                if (aVar.c().I()) {
                    g2Var.f19554l.setText(z2.r("TXTMOB_I_consent_to_receive_details_o_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                } else {
                    g2Var.f19554l.setVisibility(8);
                }
            }
            g2Var.f19562t.setOnClickListener(new sc(g2Var, this));
            g2Var.f19562t.setText(z2.r("TXTCLI_Next", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g2Var.f19556n.setEndIconContentDescription((CharSequence) z2.r("TXTMOB_Show_password", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g2Var.C.setOnClickListener(new cc());
            g2Var.f19547e.setText(z2.r("TXTCLI_Country_of_Residence", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            V1();
            this.f24531r0 = new h(this);
            if (we.j.e(g2Var.f19564v)) {
                g2Var.f19564v.requestFocus();
                i2.f28687a.t(g2Var.f19564v);
            }
            l0.O.c(0);
            q.a aVar2 = tf.q.f39874p0;
            if (aVar2.c().G().length() <= 0) {
                z10 = false;
            }
            if (z10) {
                MfRAMService.R1().u6(new le.i(aVar2.c().G()));
                RelativeLayout relativeLayout = g2Var.f19544b;
                if (!aVar2.c().H()) {
                    i10 = 8;
                }
                relativeLayout.setVisibility(i10);
            }
        }
        f0.M.postDelayed(new dc(this), 1000);
    }

    public boolean shouldClose() {
        sd.c.f28159a.q("close");
        this.f24520g0 = true;
        this.R = false;
        f0.M.postDelayed(new ec(this), 25);
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@sign-up-style")));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new d(this);
    }
}
