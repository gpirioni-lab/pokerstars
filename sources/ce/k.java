package ce;

import ae.u0;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cf.h0;
import com.google.android.material.card.MaterialCardView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.o;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpsrv.Error;
import ge.l;
import java.util.ArrayList;
import java.util.List;
import le.l0;
import le.r0;
import nd.s0;
import ne.d;
import org.jetbrains.annotations.NotNull;
import we.i;
import wf.s;

public final class k extends o implements l {
    private final l0 O;
    @NotNull
    private final List<ne.b> P;
    @NotNull
    private final String Q;
    private final ge.a R;
    private u0 S;
    private s0 T;
    /* access modifiers changed from: private */
    public boolean X = true;
    private boolean Y;
    /* access modifiers changed from: private */
    public d Z;

    public static final class a implements RecyclerView.t {
        a() {
        }

        public void a(@NotNull RecyclerView recyclerView, @NotNull MotionEvent motionEvent) {
        }

        public boolean b(@NotNull RecyclerView recyclerView, @NotNull MotionEvent motionEvent) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }

        public void c(boolean z10) {
        }
    }

    public static final class b implements View.OnTouchListener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final GestureDetector f20766a;

        public static final class a extends GestureDetector.SimpleOnGestureListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ k f20767a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ u0 f20768b;

            a(k kVar, u0 u0Var) {
                this.f20767a = kVar;
                this.f20768b = u0Var;
            }

            public boolean onDoubleTap(@NotNull MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return true;
                }
                this.f20767a.N0();
                return true;
            }

            public boolean onSingleTapConfirmed(@NotNull MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0 || this.f20767a.X) {
                    return true;
                }
                sd.c.f28159a.q("enteredAddress");
                i.e(i.f28681a, this.f20768b.f20221f, (a1) null, 2, (Object) null);
                this.f20767a.V0();
                this.f20767a.U0();
                this.f20767a.Z = null;
                return true;
            }
        }

        b(MaterialCardView materialCardView, k kVar, u0 u0Var) {
            this.f20766a = new GestureDetector(materialCardView.getContext(), new a(kVar, u0Var));
        }

        public boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            this.f20766a.onTouchEvent(motionEvent);
            return true;
        }
    }

    public static final class c implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k f20769a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f20770b;

        c(k kVar, boolean z10) {
            this.f20769a = kVar;
            this.f20770b = z10;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (obj2 instanceof d) {
                this.f20769a.Z = (d) obj2;
                if (this.f20770b) {
                    this.f20769a.N0();
                }
            }
        }
    }

    public k(l0 l0Var, @NotNull List<ne.b> list, @NotNull String str, ge.a aVar) {
        this.O = l0Var;
        this.P = list;
        this.Q = str;
        this.R = aVar;
        boolean z10 = true;
        this.Y = str.length() <= 0 ? false : z10;
    }

    private final void L0(boolean z10) {
        String str;
        if (z10) {
            str = "@r2d-suggested-address-item-selected";
        } else {
            str = "@r2d-suggested-address-item";
        }
        JsonObject L = w1.L(y7.e().h(str));
        u0 u0Var = this.S;
        if (u0Var != null) {
            com.pokerstars.casinog.views.d.h(u0Var.f20221f, L);
        }
    }

    private final List<r0> M0(List<ne.b> list) {
        List<ne.b> e02 = z.e0(list);
        ArrayList arrayList = new ArrayList(s.u(e02, 10));
        for (ne.b r0Var : e02) {
            arrayList.add(new r0(r0Var, false));
        }
        return arrayList;
    }

    private final void O0(int i10, boolean z10, boolean z11) {
        List<r0> G;
        sd.c.f28159a.q("suggestedAddress");
        if ((z10 && this.X) || !z10) {
            U0();
        }
        s0 s0Var = this.T;
        if (s0Var != null && (G = s0Var.G()) != null) {
            S0(G.get(i10).a().a(), z11);
            int i11 = 0;
            for (T next : G) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                r0 r0Var = (r0) next;
                if (i11 != i10) {
                    r0Var.c(false);
                }
                i11 = i12;
            }
            s0 s0Var2 = this.T;
            if (s0Var2 != null) {
                s0Var2.notifyItemRangeChanged(0, G.size());
            }
        }
    }

    static /* synthetic */ void P0(k kVar, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        kVar.O0(i10, z10, z11);
    }

    /* access modifiers changed from: private */
    public static final void Q0(k kVar, View view) {
        kVar.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void R0(k kVar, View view) {
        sd.c.f28159a.q("continue");
        kVar.N0();
    }

    private final void S0(String str, boolean z10) {
        s.f40719a.k(str, new c(this, z10));
    }

    private final void T0(d dVar) {
        l0 l0Var = this.O;
        if (l0Var != null) {
            l0Var.j1(dVar.g());
            l0Var.M0(dVar.a());
            l0Var.k0(dVar.h());
            l0Var.k1(dVar.b());
            h0.a aVar = h0.f29689m;
            aVar.a(l0Var.c0());
            l0Var.g1(dVar.e());
            aVar.b(l0Var.W());
            l0Var.e1(dVar.d());
            l0Var.j0(dVar.c());
        }
    }

    /* access modifiers changed from: private */
    public final void U0() {
        boolean z10 = !this.X;
        this.X = z10;
        L0(z10);
    }

    /* access modifiers changed from: private */
    public final void V0() {
        List<r0> G;
        s0 s0Var = this.T;
        if (s0Var != null && (G = s0Var.G()) != null) {
            for (r0 c10 : G) {
                c10.c(false);
            }
            s0 s0Var2 = this.T;
            if (s0Var2 != null) {
                s0Var2.notifyItemRangeChanged(0, G.size());
            }
        }
    }

    public void N0() {
        d dVar = this.Z;
        if (dVar != null) {
            T0(dVar);
        }
        ge.a aVar = this.R;
        if (aVar != null) {
            aVar.d();
        }
        dismissAllowingStateLoss();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        u0 c10 = u0.c(layoutInflater, viewGroup, false);
        this.S = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.S = null;
        super.onDestroyView();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: le.r0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewCreated(@org.jetbrains.annotations.NotNull android.view.View r14, android.os.Bundle r15) {
        /*
            r13 = this;
            super.onViewCreated(r14, r15)
            sd.c r14 = sd.c.f28159a
            java.lang.String r15 = "sn.confirm_address"
            r14.C(r15)
            nd.s0 r14 = new nd.s0
            java.util.List<ne.b> r15 = r13.P
            java.util.List r15 = r13.M0(r15)
            r14.<init>(r15, r13)
            r13.T = r14
            ae.u0 r15 = r13.S
            r0 = 0
            r1 = 1
            r2 = 0
            if (r15 == 0) goto L_0x00c1
            androidx.recyclerview.widget.RecyclerView r3 = r15.f20227l
            r3.setAdapter(r14)
            androidx.recyclerview.widget.LinearLayoutManager r14 = new androidx.recyclerview.widget.LinearLayoutManager
            androidx.fragment.app.s r4 = r13.getActivity()
            r14.<init>(r4, r1, r2)
            r3.setLayoutManager(r14)
            r3.setItemAnimator(r0)
            androidx.recyclerview.widget.RecyclerView r14 = r15.f20227l
            ce.k$a r3 = new ce.k$a
            r3.<init>()
            r14.addOnItemTouchListener(r3)
            com.google.android.material.card.MaterialCardView r14 = r15.f20221f
            boolean r3 = r13.Y
            r4 = 8
            if (r3 == 0) goto L_0x0046
            r3 = 0
            goto L_0x0048
        L_0x0046:
            r3 = 8
        L_0x0048:
            r14.setVisibility(r3)
            r13.L0(r1)
            ce.k$b r3 = new ce.k$b
            r3.<init>(r14, r13, r15)
            r14.setOnTouchListener(r3)
            android.widget.ImageView r14 = r15.f20222g
            boolean r3 = we.g0.E()
            r3 = r3 ^ r1
            if (r3 == 0) goto L_0x0061
            r3 = 0
            goto L_0x0063
        L_0x0061:
            r3 = 8
        L_0x0063:
            r14.setVisibility(r3)
            android.widget.TextView r14 = r15.f20229n
            boolean r3 = r13.Y
            if (r3 == 0) goto L_0x006e
            r3 = 0
            goto L_0x0070
        L_0x006e:
            r3 = 8
        L_0x0070:
            r14.setVisibility(r3)
            android.widget.TextView r14 = r15.f20232q
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 62
            r12 = 0
            java.lang.String r5 = "TXTCLI_Confirm_Address"
            java.lang.String r3 = com.pokerstars.mf.z2.r(r5, r6, r7, r8, r9, r10, r11, r12)
            r14.setText(r3)
            android.widget.TextView r14 = r15.f20230o
            java.lang.String r3 = r13.Q
            r14.setText(r3)
            android.widget.TextView r14 = r15.f20228m
            ce.i r3 = new ce.i
            r3.<init>(r13)
            r14.setOnClickListener(r3)
            android.widget.TextView r14 = r15.f20231p
            java.util.List<ne.b> r3 = r13.P
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x00a2
            goto L_0x00a3
        L_0x00a2:
            r4 = 0
        L_0x00a3:
            r14.setVisibility(r4)
            android.widget.Button r14 = r15.f20217b
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 62
            r10 = 0
            java.lang.String r3 = "TXTCLI_Confirm"
            java.lang.String r15 = com.pokerstars.mf.z2.r(r3, r4, r5, r6, r7, r8, r9, r10)
            r14.setText(r15)
            ce.j r15 = new ce.j
            r15.<init>(r13)
            r14.setOnClickListener(r15)
        L_0x00c1:
            boolean r14 = r13.Y
            if (r14 != 0) goto L_0x00ea
            java.util.List<ne.b> r14 = r13.P
            boolean r14 = r14.isEmpty()
            r14 = r14 ^ r1
            if (r14 == 0) goto L_0x00ea
            r13.X = r2
            nd.s0 r14 = r13.T
            if (r14 == 0) goto L_0x00e1
            java.util.List r14 = r14.G()
            if (r14 == 0) goto L_0x00e1
            java.lang.Object r14 = kotlin.collections.z.j0(r14)
            r0 = r14
            le.r0 r0 = (le.r0) r0
        L_0x00e1:
            if (r0 != 0) goto L_0x00e4
            goto L_0x00e7
        L_0x00e4:
            r0.c(r1)
        L_0x00e7:
            r13.v(r2, r1)
        L_0x00ea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ce.k.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public void u(int i10, boolean z10) {
        O0(i10, z10, true);
    }

    public void v(int i10, boolean z10) {
        P0(this, i10, z10, false, 4, (Object) null);
    }

    public void z0(@NotNull View view) {
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@r2d-confirm-address-style")));
    }
}
