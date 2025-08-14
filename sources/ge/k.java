package ge;

import ae.x1;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.h;
import cf.i0;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.NoSelectionLinkMovementMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.h0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import le.l0;
import nd.k0;
import org.jetbrains.annotations.NotNull;
import sk.y;
import we.a1;
import we.g0;
import we.i1;
import we.i2;
import we.m0;
import we.p1;
import we.z;
import wf.e0;
import wf.p;
import wf.r0;

public final class k extends q {
    @NotNull
    public static final a Z = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public x1 O;
    private f P;
    private l0 Q;
    private k0 R;
    /* access modifiers changed from: private */
    public p S;
    /* access modifiers changed from: private */
    public androidx.activity.result.c<Intent> T;
    private w2 X;
    @NotNull
    private String Y = "continue";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k a(@NotNull JsonElement jsonElement, int i10, e0 e0Var, String str, String str2) {
            String str3;
            k kVar = new k();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_STEP", jsonElement.toString());
            bundle.putInt("ARG_POSITION", i10);
            String str4 = null;
            if (e0Var != null) {
                str3 = e0Var.name();
            } else {
                str3 = null;
            }
            bundle.putString("ARG_FLOW", str3);
            if (e0Var != null) {
                str4 = e0Var.name();
            }
            if (Intrinsics.a(str4, "NativeRSAToken")) {
                bundle.putString("RSA_ACTION", str);
            }
            bundle.putString("navigatorTag", str2);
            kVar.setArguments(bundle);
            return kVar;
        }
    }

    public static final class b extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f26034a;

        b(k kVar) {
            this.f26034a = kVar;
        }

        public void g(boolean z10) {
            String str;
            if (!z10) {
                Bundle arguments = this.f26034a.getArguments();
                boolean z11 = false;
                if (arguments != null && arguments.getInt("ARG_POSITION") == 0) {
                    z11 = true;
                }
                if (z11) {
                    Bundle arguments2 = this.f26034a.getArguments();
                    if (arguments2 != null) {
                        str = arguments2.getString("ARG_STEP");
                    } else {
                        str = null;
                    }
                    this.f26034a.b1(w1.G(p1.C(str)));
                }
            }
        }
    }

    public static final class c implements m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f26035a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<String> f26036b;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f26037l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                ke.a.f26474a.c();
            }
        }

        static final class b extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f26038l = new b();

            b() {
                super(0);
            }

            public final void invoke() {
                ke.a.f26474a.c();
            }
        }

        c(k kVar, ArrayList<String> arrayList) {
            this.f26035a = kVar;
            this.f26036b = arrayList;
        }

        public void a(String str) {
            f N0 = this.f26035a.N0();
            if (N0 != null) {
                N0.a(str);
            }
        }

        public void b(Navigator.OnCompletedListener onCompletedListener) {
            f N0 = this.f26035a.N0();
            if (N0 != null) {
                N0.b(onCompletedListener);
            }
        }

        public void c(View view, boolean z10) {
            f N0 = this.f26035a.N0();
            if (N0 != null) {
                N0.c(view, z10);
            }
        }

        public void d() {
            if (j4.f31247a.g0()) {
                a1.f28614a.a(true, this.f26035a);
            }
            this.f26035a.c1(true);
            z.b(b.f26038l);
            p I0 = this.f26035a.S;
            if (I0 != null) {
                I0.z(new LinkedList(this.f26036b));
            }
        }

        public void e(boolean z10) {
            f N0 = this.f26035a.N0();
            if (N0 != null) {
                N0.e(z10);
            }
        }

        public void f(String str) {
            x1 K0 = this.f26035a.O;
            Button button = K0 != null ? K0.f20316b : null;
            if (button != null) {
                if (str == null) {
                    str = z2.r("TXTCLI_Continue", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
                button.setText(str);
            }
        }

        public void g(@NotNull List<String> list) {
            z.b(a.f26037l);
            p I0 = this.f26035a.S;
            if (I0 != null) {
                I0.z(new LinkedList(list));
            }
        }

        public void h(@NotNull Intent intent) {
            try {
                androidx.activity.result.c J0 = this.f26035a.T;
                if (J0 != null) {
                    J0.a(intent);
                }
            } catch (ActivityNotFoundException unused) {
            }
        }

        public void i(boolean z10) {
            f N0 = this.f26035a.N0();
            if (N0 != null) {
                N0.i(z10);
            }
        }

        public void j() {
            this.f26035a.Z0();
        }

        public void k(boolean z10) {
            x1 K0 = this.f26035a.O;
            Button button = K0 != null ? K0.f20316b : null;
            if (button != null) {
                button.setEnabled(z10);
            }
        }

        public void updateNavigationElements() {
            f N0 = this.f26035a.N0();
            if (N0 != null) {
                N0.updateNavigationElements();
            }
        }
    }

    public static final class d implements TextView.OnEditorActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f26039a;

        d(k kVar) {
            this.f26039a = kVar;
        }

        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            Button button;
            if (i10 != 6) {
                return false;
            }
            x1 K0 = this.f26039a.O;
            if (K0 == null || (button = K0.f20316b) == null) {
                return true;
            }
            button.performClick();
            button.requestFocus();
            return true;
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f26040l = new e();

        e() {
            super(0);
        }

        public final void invoke() {
            new ce.b().D0();
        }
    }

    private final List<r0> O0() {
        List<i0> P0 = P0();
        ArrayList arrayList = new ArrayList(s.u(P0, 10));
        for (i0 O2 : P0) {
            arrayList.add(O2.O());
        }
        return s.w(arrayList);
    }

    private final List<i0> P0() {
        int i10;
        RecyclerView.f0 f0Var;
        RecyclerView recyclerView;
        k0 k0Var = this.R;
        if (k0Var != null) {
            i10 = k0Var.getItemCount();
        } else {
            i10 = 0;
        }
        IntRange r10 = m.r(0, i10);
        ArrayList arrayList = new ArrayList(s.u(r10, 10));
        Iterator it = r10.iterator();
        while (it.hasNext()) {
            int nextInt = ((h0) it).nextInt();
            x1 x1Var = this.O;
            if (x1Var == null || (recyclerView = x1Var.f20317c) == null) {
                f0Var = null;
            } else {
                f0Var = recyclerView.findViewHolderForAdapterPosition(nextInt);
            }
            arrayList.add(f0Var);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            if (next instanceof i0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    private final List<Unit> Q0(androidx.activity.result.a aVar) {
        List<i0> P0 = P0();
        ArrayList arrayList = new ArrayList(s.u(P0, 10));
        for (i0 H : P0) {
            H.H(aVar);
            arrayList.add(Unit.f39065a);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void R0(k kVar, androidx.activity.result.a aVar) {
        kVar.Q0(aVar);
    }

    /* access modifiers changed from: private */
    public static final void S0(k kVar) {
        kVar.Y0(false);
    }

    /* access modifiers changed from: private */
    public static final void T0(k kVar) {
        kVar.Y0(true);
        kVar.Z0();
        kVar.c1(false);
    }

    /* access modifiers changed from: private */
    public static final void U0(k kVar, c cVar, View view) {
        View view2;
        sd.c.f28159a.q(kVar.Y);
        if (j4.f31247a.D()) {
            i1 i1Var = i1.f28685a;
            List<r0> O0 = kVar.O0();
            s activity = kVar.getActivity();
            if (activity != null) {
                view2 = activity.getCurrentFocus();
            } else {
                view2 = null;
            }
            if (i1Var.f(O0, view2)) {
                return;
            }
        }
        if (kVar.isResumed() && kVar.e1()) {
            cVar.d();
        }
    }

    private final void W0(EditText editText, boolean z10) {
        if (z10) {
            editText.setImeOptions(5);
            return;
        }
        editText.setImeOptions(6);
        editText.setOnEditorActionListener(new d(this));
    }

    private final List<Unit> Y0(boolean z10) {
        List<i0> P0 = P0();
        ArrayList arrayList = new ArrayList(s.u(P0, 10));
        for (i0 s10 : P0) {
            s10.s(z10);
            arrayList.add(Unit.f39065a);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0056 A[LOOP:2: B:19:0x0056->B:22:0x0066, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Z0() {
        /*
            r6 = this;
            java.util.List r0 = r6.P0()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x000d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0021
            java.lang.Object r2 = r0.next()
            cf.i0 r2 = (cf.i0) r2
            java.util.List r2 = r2.O()
            boolean unused = kotlin.collections.w.z(r1, r2)
            goto L_0x000d
        L_0x0021:
            java.util.Iterator r0 = r1.iterator()
            r2 = 0
            r3 = 0
        L_0x0027:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x004e
            java.lang.Object r4 = r0.next()
            int r5 = r3 + 1
            if (r3 >= 0) goto L_0x0038
            kotlin.collections.r.t()
        L_0x0038:
            wf.r0 r4 = (wf.r0) r4
            int r3 = r1.size()
            if (r3 <= r5) goto L_0x0042
            r3 = 1
            goto L_0x0043
        L_0x0042:
            r3 = 0
        L_0x0043:
            android.widget.EditText r4 = r4.a()
            if (r4 == 0) goto L_0x004c
            r6.W0(r4, r3)
        L_0x004c:
            r3 = r5
            goto L_0x0027
        L_0x004e:
            java.util.List r0 = r6.P0()
            java.util.Iterator r0 = r0.iterator()
        L_0x0056:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0068
            java.lang.Object r1 = r0.next()
            cf.i0 r1 = (cf.i0) r1
            boolean r1 = r1.I()
            if (r1 == 0) goto L_0x0056
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ge.k.Z0():void");
    }

    private final List<Unit> a1() {
        List<i0> P0 = P0();
        ArrayList arrayList = new ArrayList(s.u(P0, 10));
        for (i0 t10 : P0) {
            t10.t();
            arrayList.add(Unit.f39065a);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final void b1(JsonObject jsonObject) {
        TextView textView;
        boolean z10;
        String u10 = z2.f31909a.u(p1.C(w1.z(jsonObject, OTUXParamsKeys.OT_UX_DESCRIPTION)), p1.C(w1.z(jsonObject, "descriptionArg")));
        int i10 = 0;
        boolean p10 = w1.p(jsonObject, "withInfoScreen", false);
        x1 x1Var = this.O;
        if (x1Var != null && (textView = x1Var.f20318d) != null) {
            if (p10) {
                textView.setText(m0.f28724a.f(this, u10, e.f26040l));
                textView.setMovementMethod(NoSelectionLinkMovementMethod.Companion.getInstance());
            } else {
                textView.setText(u10);
            }
            if (g0.E() || !p1.u(u10)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
    }

    private final boolean e1() {
        List<i0> P0 = P0();
        ArrayList<Pair> arrayList = new ArrayList<>(s.u(P0, 10));
        for (i0 i0Var : P0) {
            arrayList.add(y.a(i0Var, Boolean.valueOf(i0Var.T())));
        }
        i1.f28685a.e(arrayList);
        if (arrayList.isEmpty()) {
            return true;
        }
        for (Pair b10 : arrayList) {
            if (!((Boolean) b10.b()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final f N0() {
        return this.P;
    }

    public final void V0(l0 l0Var) {
        this.Q = l0Var;
    }

    public final void X0(f fVar) {
        this.P = fVar;
    }

    public final void c1(boolean z10) {
        for (i0 J : P0()) {
            J.J(z10);
        }
    }

    public final void d1(boolean z10) {
        for (i0 O2 : P0()) {
            for (r0 e10 : O2.O()) {
                e10.e(z10);
            }
        }
    }

    public final boolean handleBackPressed() {
        List<i0> P0 = P0();
        ArrayList arrayList = new ArrayList(s.u(P0, 10));
        for (i0 B : P0) {
            arrayList.add(Boolean.valueOf(B.B()));
        }
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((Boolean) it.next()).booleanValue()) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        i2.l(getView());
        return z10;
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.T = registerForActivityResult(new h(), new g(this));
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x1 c10 = x1.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        a1();
        this.O = null;
        super.onDestroyView();
        p pVar = this.S;
        if (pVar != null) {
            pVar.w();
        }
        f fVar = this.P;
        if (fVar != null) {
            fVar.f0(false);
        }
    }

    public void onPause() {
        RecyclerView recyclerView;
        super.onPause();
        x1 x1Var = this.O;
        if (!(x1Var == null || (recyclerView = x1Var.f20317c) == null)) {
            recyclerView.post(new i(this));
        }
        w2 w2Var = this.X;
        if (w2Var != null) {
            w2Var.b();
        }
        this.X = null;
        f fVar = this.P;
        if (fVar != null) {
            fVar.i(false);
        }
    }

    public void onResume() {
        RecyclerView recyclerView;
        super.onResume();
        x1 x1Var = this.O;
        if (!(x1Var == null || (recyclerView = x1Var.f20317c) == null)) {
            recyclerView.post(new j(this));
        }
        if (this.X == null) {
            this.X = new b(this);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        super.onViewCreated(view, bundle);
        x1 x1Var = this.O;
        if (x1Var != null) {
            this.S = new p(this.P, this.Q, getArguments(), x1Var.f20316b);
            Bundle arguments = getArguments();
            String str4 = null;
            if (arguments != null) {
                str = arguments.getString("ARG_STEP");
            } else {
                str = null;
            }
            JsonObject G = w1.G(p1.C(str));
            e0.a aVar = e0.Companion;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                str2 = arguments2.getString("ARG_FLOW");
            } else {
                str2 = null;
            }
            e0 a10 = aVar.a(str2);
            ArrayList<String> c10 = w1.c(w1.n(G, "actions"));
            JsonArray n10 = w1.n(G, "widgets");
            boolean p10 = w1.p(G, "withButton", true);
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                str4 = arguments3.getString("navigatorTag");
            }
            b1(G);
            int i10 = 0;
            x1Var.f20317c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
            c cVar = new c(this, c10);
            k0 k0Var = new k0(this, cVar, this.Q, a10, str4);
            k0Var.H(i1.f28685a.n(n10));
            this.R = k0Var;
            x1Var.f20317c.setAdapter(k0Var);
            Button button = x1Var.f20316b;
            if (!p10) {
                i10 = 8;
            }
            button.setVisibility(i10);
            button.setEnabled(true);
            if (c10.contains("SIGN_UP")) {
                this.Y = "createAccount";
                str3 = z2.r("TXTCLI_Create_Account", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                this.Y = "continue";
                str3 = z2.r("TXTCLI_Continue", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            button.setText(str3);
            button.setOnClickListener(new h(this, cVar));
        }
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@r2d-step-fragment-style")));
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
