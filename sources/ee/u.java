package ee;

import ae.g1;
import ag.v;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.google.android.exoplayer2.C;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.m8;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.p8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.i;
import hf.u0;
import java.lang.ref.WeakReference;
import java.util.List;
import jf.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import ld.m1;
import le.k0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import we.g0;
import we.i2;
import we.p1;
import we.q0;
import we.v0;

public final class u extends q {
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public static final a f25278g0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public long O;
    private boolean P = true;
    private g1 Q;
    @NotNull
    private final Runnable R = new l(this);
    @NotNull
    private final f4 S = f4.f31157e.a();
    @NotNull
    private final b T = new b();
    @NotNull
    private String X = "";
    @NotNull
    private String Y = "";
    private w2 Z = new f(this);

    /* renamed from: a0  reason: collision with root package name */
    private p8 f25279a0 = new h(this);

    /* renamed from: f0  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f25280f0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public static final void c(WeakReference weakReference) {
            b bVar;
            u uVar = (u) weakReference.get();
            if (uVar != null) {
                uVar.d1(true);
                Fragment parentFragment = uVar.getParentFragment();
                if (parentFragment instanceof b) {
                    bVar = (b) parentFragment;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    bVar.M0();
                }
            }
        }

        @NotNull
        public final Runnable b(@NotNull u uVar) {
            return new t(new WeakReference(uVar));
        }

        @NotNull
        public final u d() {
            return new u();
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f25281a;

        public final void a(String str) {
            this.f25281a = str;
        }
    }

    public static final class c implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g1 f25282a;

        c(g1 g1Var) {
            this.f25282a = g1Var;
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            View findViewById = this.f25282a.f19534l.findViewById(m1.Df);
            if (findViewById != null) {
                g1 g1Var = this.f25282a;
                ViewParent parent = findViewById.getParent();
                if (parent instanceof FrameLayout) {
                    FrameLayout frameLayout = (FrameLayout) parent;
                    frameLayout.setPadding(0, 0, Math.abs((g1Var.f19538p.getLeft() + (g1Var.f19538p.getWidth() / 2)) - (findViewById.getLeft() + (findViewById.getWidth() / 2))) + Math.abs(g1Var.f19539q.getWidth() - frameLayout.getWidth()), 0);
                }
                g1Var.f19534l.removeOnLayoutChangeListener(this);
            }
        }
    }

    public static final class d implements v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f25283a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f25284b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f25285c;

        d(u uVar, String str, String str2) {
            this.f25283a = uVar;
            this.f25284b = str;
            this.f25285c = str2;
        }

        public void a(boolean z10) {
            if (z10) {
                u uVar = this.f25283a;
                uVar.O = uVar.b1(this.f25284b, this.f25285c);
                sd.c.f28159a.b(this.f25283a.O, "login", "");
                return;
            }
            String r10 = z2.r("TXTMOB_To_continueX_we_need_to_verify_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            u uVar2 = this.f25283a;
            we.h.j(r10, uVar2, false, u.f25278g0.b(uVar2), (List) null, 0, (String) null, 112, (Object) null);
        }
    }

    public static final class e extends k {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WeakReference<u> f25286b;

        e(WeakReference<u> weakReference) {
            this.f25286b = weakReference;
        }

        public void H(@NotNull String str) {
            super.H(str);
            sd.c.f28159a.C("login-success");
            u uVar = this.f25286b.get();
            if (uVar != null) {
                uVar.d1(true);
                uVar.c1();
            }
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            super.b0(error, pYRLoginAction, str);
            u uVar = this.f25286b.get();
            if (uVar != null) {
                uVar.d1(true);
                if (error.getRequestId() != uVar.O) {
                    return;
                }
                if (pYRLoginAction == PYRLoginAction.PYRLA_None) {
                    String errStr = error.getErrStr();
                    if (p1.u(errStr)) {
                        we.h.j(errStr, uVar, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
                        return;
                    }
                    return;
                }
                uVar.c1();
                f0.A0().K0(error, pYRLoginAction, str);
            }
        }
    }

    public static final class f extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f25287a;

        f(u uVar) {
            this.f25287a = uVar;
        }

        public void g(boolean z10) {
            View view;
            if (!z10 && (view = this.f25287a.getView()) != null) {
                this.f25287a.y0(view);
            }
        }
    }

    public static final class g extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g1 f25288a;

        g(g1 g1Var) {
            this.f25288a = g1Var;
        }

        public void a(@NotNull String str) {
            tf.q b10;
            TextView textView = this.f25288a.f19540r;
            String q10 = o8.f31506c.q(str);
            String str2 = null;
            if (!(q10 == null || (b10 = tf.q.f39874p0.b(q10)) == null)) {
                str2 = b10.k0();
            }
            textView.setText(str2);
        }
    }

    public static final class h extends p8 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f25289a;

        h(u uVar) {
            this.f25289a = uVar;
        }

        public void b() {
            this.f25289a.U0();
        }

        public void c() {
            this.f25289a.U0();
        }
    }

    public u() {
        MfRAMService.R1().N2();
    }

    private final void R0() {
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.f19534l.addOnLayoutChangeListener(new c(g1Var));
        }
    }

    private final void S0(String str, String str2) {
        boolean z10;
        if (MfRAMService.R1().Y2()) {
            we.h.j(z2.r("TEMP_TXTMOB_MIGRATION_MESSAGE", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), this, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
            return;
        }
        boolean z11 = true;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (str2.length() <= 0) {
                z11 = false;
            }
            if (z11) {
                d1(false);
                if (!q0.d() || !k1.COUNTRY_FILTERING.on()) {
                    String str3 = str;
                    String str4 = str2;
                    long b12 = b1(str, str2);
                    this.O = b12;
                    sd.c.f28159a.b(b12, "login", "");
                    return;
                }
                ag.q.K(requireActivity(), new d(this, str, str2));
                return;
            }
        }
        we.h.j(z2.r("TXTCLI_The_User_ID_and_password_you_h_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), this, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void T0(u uVar) {
        uVar.d1(true);
    }

    /* JADX WARNING: type inference failed for: r10v8, types: [android.view.ViewGroup$LayoutParams] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00b7 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00ce A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:96:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void V0(ee.u r12, android.widget.ScrollView r13) {
        /*
            ae.g1 r0 = r12.Q
            if (r0 == 0) goto L_0x00f1
            android.widget.ImageView r0 = r0.f19530h
            if (r0 == 0) goto L_0x00f1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r13.getWindowVisibleDisplayFrame(r1)
            android.view.View r13 = r13.getRootView()
            int r13 = r13.getHeight()
            int r2 = r1.bottom
            int r1 = r1.top
            int r2 = r2 - r1
            int r1 = r13 - r2
            int r13 = r13 / 3
            r2 = 1
            r3 = 0
            if (r1 <= r13) goto L_0x0027
            r13 = 1
            goto L_0x0028
        L_0x0027:
            r13 = 0
        L_0x0028:
            boolean r1 = we.g0.D()
            r4 = 8
            if (r1 == 0) goto L_0x00e9
            ae.g1 r1 = r12.Q
            if (r1 == 0) goto L_0x003d
            android.widget.ImageView r1 = r1.f19530h
            if (r1 == 0) goto L_0x003d
            int r1 = r1.getTop()
            goto L_0x003e
        L_0x003d:
            r1 = 0
        L_0x003e:
            ae.g1 r5 = r12.Q
            r6 = 0
            if (r5 == 0) goto L_0x0058
            android.widget.ImageView r5 = r5.f19530h
            if (r5 == 0) goto L_0x0058
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            boolean r7 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L_0x0052
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L_0x0053
        L_0x0052:
            r5 = r6
        L_0x0053:
            if (r5 == 0) goto L_0x0058
            int r5 = r5.topMargin
            goto L_0x0059
        L_0x0058:
            r5 = 0
        L_0x0059:
            ae.g1 r7 = r12.Q
            if (r7 == 0) goto L_0x0066
            android.widget.TextView r7 = r7.f19527e
            if (r7 == 0) goto L_0x0066
            int r7 = r7.getTop()
            goto L_0x0067
        L_0x0066:
            r7 = 0
        L_0x0067:
            ae.g1 r8 = r12.Q
            if (r8 == 0) goto L_0x0080
            android.widget.TextView r8 = r8.f19527e
            if (r8 == 0) goto L_0x0080
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r9 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L_0x007a
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            goto L_0x007b
        L_0x007a:
            r8 = r6
        L_0x007b:
            if (r8 == 0) goto L_0x0080
            int r8 = r8.topMargin
            goto L_0x0081
        L_0x0080:
            r8 = 0
        L_0x0081:
            ae.g1 r9 = r12.Q
            if (r9 == 0) goto L_0x008e
            android.widget.TextView r9 = r9.f19537o
            if (r9 == 0) goto L_0x008e
            int r9 = r9.getTop()
            goto L_0x008f
        L_0x008e:
            r9 = 0
        L_0x008f:
            ae.g1 r10 = r12.Q
            if (r10 == 0) goto L_0x00a7
            android.widget.TextView r10 = r10.f19537o
            if (r10 == 0) goto L_0x00a7
            android.view.ViewGroup$LayoutParams r10 = r10.getLayoutParams()
            boolean r11 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto L_0x00a2
            r6 = r10
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
        L_0x00a2:
            if (r6 == 0) goto L_0x00a7
            int r6 = r6.topMargin
            goto L_0x00a8
        L_0x00a7:
            r6 = 0
        L_0x00a8:
            ae.g1 r10 = r12.Q
            if (r10 == 0) goto L_0x00b7
            android.widget.TextView r10 = r10.f19537o
            if (r10 == 0) goto L_0x00b7
            int r10 = r10.getVisibility()
            if (r10 != 0) goto L_0x00bb
            goto L_0x00b9
        L_0x00b7:
            if (r9 == 0) goto L_0x00bb
        L_0x00b9:
            r10 = 1
            goto L_0x00bc
        L_0x00bb:
            r10 = 0
        L_0x00bc:
            if (r10 == 0) goto L_0x00bf
            r7 = r9
        L_0x00bf:
            ae.g1 r12 = r12.Q
            if (r12 == 0) goto L_0x00ce
            android.widget.TextView r12 = r12.f19537o
            if (r12 == 0) goto L_0x00ce
            int r12 = r12.getVisibility()
            if (r12 != 0) goto L_0x00d2
            goto L_0x00d0
        L_0x00ce:
            if (r6 == 0) goto L_0x00d2
        L_0x00d0:
            r12 = 1
            goto L_0x00d3
        L_0x00d2:
            r12 = 0
        L_0x00d3:
            if (r12 == 0) goto L_0x00d6
            r8 = r6
        L_0x00d6:
            int r1 = r1 + r5
            int r7 = r7 + r8
            if (r1 >= r7) goto L_0x00db
            goto L_0x00dc
        L_0x00db:
            r2 = 0
        L_0x00dc:
            if (r13 != 0) goto L_0x00e1
            r0.setVisibility(r3)
        L_0x00e1:
            if (r13 == 0) goto L_0x00f1
            if (r2 == 0) goto L_0x00f1
            r0.setVisibility(r4)
            goto L_0x00f1
        L_0x00e9:
            if (r13 != 0) goto L_0x00ec
            goto L_0x00ee
        L_0x00ec:
            r3 = 8
        L_0x00ee:
            r0.setVisibility(r3)
        L_0x00f1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ee.u.V0(ee.u, android.widget.ScrollView):void");
    }

    /* access modifiers changed from: private */
    public static final void W0(View view) {
        l.f38944o.a().V();
    }

    /* access modifiers changed from: private */
    public static final void X0(g1 g1Var, boolean z10, View view) {
        View view2 = g1Var.f19528f;
        if (view2 != null) {
            view2.requestFocus();
        }
        if (z10) {
            o8.f31506c.G(false);
            if (!o8.u()) {
                l.f38944o.a().Z();
            } else {
                l.f38944o.a().X();
            }
        } else {
            l.f38944o.a().X();
        }
    }

    /* access modifiers changed from: private */
    public static final void Y0(g1 g1Var, View view) {
        int i10;
        TransformationMethod transformationMethod;
        EditText editText = g1Var.f19534l.getEditText();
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
    public static final boolean Z0(g1 g1Var, u uVar, TextView textView, int i10, KeyEvent keyEvent) {
        if (2 != i10) {
            return false;
        }
        i2.l(g1Var.f19533k);
        uVar.S0(String.valueOf(g1Var.f19541s.getText()), String.valueOf(g1Var.f19533k.getText()));
        return true;
    }

    /* access modifiers changed from: private */
    public static final void a1(g1 g1Var, u uVar, View view) {
        i2.l(g1Var.f19533k);
        uVar.S0(String.valueOf(g1Var.f19541s.getText()), String.valueOf(g1Var.f19533k.getText()));
    }

    /* access modifiers changed from: private */
    public final long b1(String str, String str2) {
        this.T.a(str);
        return MfRAMService.R1().T5(str, str2);
    }

    /* access modifiers changed from: private */
    public final void c1() {
        Editable text;
        String obj;
        g1 g1Var = this.Q;
        if (g1Var != null && (text = g1Var.f19541s.getText()) != null && (obj = text.toString()) != null) {
            this.S.C("mfprefs_starsid", obj);
        }
    }

    /* access modifiers changed from: private */
    public final void d1(boolean z10) {
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.f19541s.setEnabled(z10);
            g1Var.f19533k.setEnabled(z10);
            g1Var.f19532j.setEnabled(z10);
        }
        Handler handler = f0.M;
        handler.removeCallbacks(this.R);
        if (!z10) {
            handler.postDelayed(this.R, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    private final void e1() {
        String str;
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.f19541s.setText(this.S.r("mfprefs_starsid"));
            if (k1.UNI_CLIENT.on()) {
                MfRAMService R1 = MfRAMService.R1();
                o8 o8Var = o8.f31506c;
                Editable text = g1Var.f19541s.getText();
                if (text == null || (str = text.toString()) == null) {
                    str = "";
                }
                R1.w6(o8Var.p(str));
            }
            this.X = String.valueOf(g1Var.f19541s.getText());
        }
    }

    private final void f1() {
        String str;
        k0 k10;
        TextInputEditText textInputEditText;
        Editable text;
        g1 g1Var = this.Q;
        if (g1Var == null || (textInputEditText = g1Var.f19541s) == null || (text = textInputEditText.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        if (k1.UNI_CLIENT.on() && p1.u(str)) {
            o8 o8Var = o8.f31506c;
            if (o8Var.o() > 1) {
                if (str == null) {
                    str = "";
                }
                String q10 = o8Var.q(str);
                if (q10 != null && (k10 = we.a.f28610a.k(q10)) != null) {
                    MfRAMService.R1().y6(k10);
                    g1 g1Var2 = this.Q;
                    if (g1Var2 != null) {
                        g1Var2.f19540r.setText(k10.b());
                        g1Var2.f19539q.setVisibility(0);
                        g1Var2.f19538p.setOnClickListener(new s());
                    }
                    R0();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void g1(View view) {
        Fragment r10 = g3.r();
        if (r10 != null) {
            i.j().g(r10, u0.J("sn.login.switch.user", y6.b.DIALOG));
        }
    }

    public final void U0() {
        tf.q c10 = tf.q.f39874p0.c();
        g1 g1Var = this.Q;
        if (g1Var != null) {
            g1Var.f19540r.setText(c10.k0());
            m8 s22 = MfRAMService.R1().s2();
            if (s22 != null) {
                g1Var.f19541s.setText(s22.b());
            }
            xf.d.m(g1Var.f19535m, (View) null, c10, 2, (Object) null);
        }
        c1();
    }

    @NotNull
    public String i0() {
        return "sn.login";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        g1 g1Var;
        TextInputEditText textInputEditText;
        g1 c10 = g1.c(layoutInflater, viewGroup, false);
        this.Q = c10;
        ScrollView b10 = c10.b();
        if ((!g0.z() || g0.D()) && k1.TRUST_ICON.on()) {
            r rVar = new r(this, b10);
            this.f25280f0 = rVar;
            i2.o(b10, rVar);
        }
        if (!(!g0.F() || !k1.RESPONSIVE_TABLET_ORIENTATION.on() || bundle == null || (g1Var = this.Q) == null || (textInputEditText = g1Var.f19533k) == null)) {
            textInputEditText.setText(bundle.getString("PASS_IN_LOGIN_BUNDLE", ""));
        }
        return b10;
    }

    public void onDestroy() {
        super.onDestroy();
        w2 w2Var = this.Z;
        if (w2Var != null) {
            w2Var.b();
        }
        this.Z = null;
        p8 p8Var = this.f25279a0;
        if (p8Var != null) {
            p8Var.a();
        }
        this.f25279a0 = null;
        f0.M.removeCallbacks(this.R);
    }

    public void onDestroyView() {
        i2.p(getView(), this.f25280f0);
        this.f25280f0 = null;
        this.Q = null;
        super.onDestroyView();
    }

    public void onResume() {
        ImageView imageView;
        int i10;
        s activity;
        super.onResume();
        if (g0.D() && !g0.z() && Build.VERSION.SDK_INT != 26 && (activity = getActivity()) != null) {
            activity.setRequestedOrientation(g0.f28667a.c(FragmentDelegate.ScreenOrientation.PORTRAIT));
        }
        g1 g1Var = this.Q;
        if (g1Var != null) {
            imageView = g1Var.f19530h;
        } else {
            imageView = null;
        }
        if (imageView != null) {
            if (k1.TRUST_ICON.on()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        TextInputEditText textInputEditText;
        Editable text;
        String obj;
        if (g0.F() && k1.RESPONSIVE_TABLET_ORIENTATION.on()) {
            c1();
            g1 g1Var = this.Q;
            if (!(g1Var == null || (textInputEditText = g1Var.f19533k) == null || (text = textInputEditText.getText()) == null || (obj = text.toString()) == null)) {
                bundle.putString("PASS_IN_LOGIN_BUNDLE", obj);
            }
        }
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        super.onViewCreated(view, bundle);
        g1 g1Var = this.Q;
        if (g1Var != null) {
            if (this.S.t()) {
                textView2 = g1Var.f19524b;
                textView = g1Var.f19527e;
                g1Var.f19537o.setVisibility(8);
                str = "TXTCLI_Create_Account";
            } else {
                textView2 = g1Var.f19527e;
                textView = g1Var.f19537o;
                g1Var.f19524b.setVisibility(8);
                str = "TXTMOB_New_to_XXBrandXX_Join_Now";
            }
            TextView textView3 = textView;
            boolean on2 = k1.UNI_CLIENT.on();
            textView2.setText(z2.r(str, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            l8 l8Var = l8.f31330a;
            textView2.setTag(l8Var.m(), mpsrvConstants.PYRErrorContextSignUp);
            textView2.setOnClickListener(new m(g1Var, on2));
            TextInputLayout textInputLayout = g1Var.f19542t;
            String r10 = z2.r("TXTCLI_Stars_ID", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            if (MfRAMService.R1().O0()) {
                str2 = " / " + z2.r("TXTCLI_Email", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                str2 = "";
            }
            textInputLayout.setHint((CharSequence) r10 + str2);
            g1Var.f19541s.setHint("");
            if (on2) {
                g1Var.f19541s.addTextChangedListener(new g(g1Var));
            }
            g1Var.f19541s.setTag(l8Var.m(), "userId");
            g1Var.f19533k.setHint("");
            TextInputLayout textInputLayout2 = g1Var.f19534l;
            textInputLayout2.setHint((CharSequence) z2.r("TXTCLI_Password", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            textInputLayout2.setEndIconOnClickListener(new n(g1Var));
            g1Var.f19533k.setOnEditorActionListener(new o(g1Var, this));
            g1Var.f19533k.setTag(l8Var.m(), "password");
            g1Var.f19532j.setText(z2.r("TXTCLI_Login", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            g1Var.f19532j.setTag(l8Var.m(), "login");
            g1Var.f19532j.setOnClickListener(new p(g1Var, this));
            v0.f28793a.b(g1Var.f19526d, g1Var.f19525c, g1Var.f19536n);
            xf.d.m(g1Var.f19535m, (View) null, (tf.q) null, 6, (Object) null);
            textView3.setText(z2.r("TXTCLI_Forgot_passwordX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            textView3.setTag(l8Var.m(), "forgotPassword");
            textView3.setOnClickListener(new q());
            e1();
            f1();
            l8Var.q(g1Var.f19532j, g1Var.f19541s, g1Var.f19533k, textView3, textView2);
        }
    }

    public boolean shouldClose() {
        sd.c.f28159a.q("close");
        return super.shouldClose();
    }

    public void y0(@NotNull View view) {
        String str;
        super.y0(view);
        if (this.S.t()) {
            str = "fullscreen-login-first-open-style";
        } else {
            str = "fullscreen-login-style";
        }
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h(str)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new e(new WeakReference(this));
    }
}
