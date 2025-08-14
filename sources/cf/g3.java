package cf;

import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.k3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.HomeGamesProvider;
import de.h;
import hf.i;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.b;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.random.c;
import ld.f0;
import ln.c1;
import ln.k2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import me.a;
import org.jetbrains.annotations.NotNull;
import sk.u;
import vf.e;
import vf.q;

public final class g3 extends z2 {
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public final String f29606w;

    @f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyItemHolder$bind$1", f = "WidgetLobbyItemHolder.kt", l = {74}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f29607q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ g3 f29608r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ me.a f29609s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ int f29610t;

        @f(c = "com.pokerstars.casinog.views.viewholders.WidgetLobbyItemHolder$bind$1$1", f = "WidgetLobbyItemHolder.kt", l = {136}, m = "invokeSuspend")
        /* renamed from: cf.g3$a$a  reason: collision with other inner class name */
        static final class C0466a extends l implements Function2<m0, d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f29611q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f29612r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ boolean f29613s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ g3 f29614t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ JsonObject f29615u;

            /* renamed from: v  reason: collision with root package name */
            final /* synthetic */ me.a f29616v;

            /* renamed from: w  reason: collision with root package name */
            final /* synthetic */ JsonObject f29617w;

            /* renamed from: x  reason: collision with root package name */
            final /* synthetic */ int[] f29618x;

            /* renamed from: y  reason: collision with root package name */
            final /* synthetic */ int f29619y;

            /* renamed from: z  reason: collision with root package name */
            final /* synthetic */ String f29620z;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0466a(boolean z10, g3 g3Var, JsonObject jsonObject, me.a aVar, JsonObject jsonObject2, int[] iArr, int i10, String str, d<? super C0466a> dVar) {
                super(2, dVar);
                this.f29613s = z10;
                this.f29614t = g3Var;
                this.f29615u = jsonObject;
                this.f29616v = aVar;
                this.f29617w = jsonObject2;
                this.f29618x = iArr;
                this.f29619y = i10;
                this.f29620z = str;
            }

            /* access modifiers changed from: private */
            public static final void n(g3 g3Var, View view) {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (g3Var.O() + 600 < uptimeMillis) {
                    g3Var.a0(uptimeMillis);
                    f0.A0().r0();
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("uuid", "action-lobby-show_all");
                    jsonObject.addProperty("d", g3Var.J());
                    jsonObject.addProperty("title", g3Var.H().f19219h.getText().toString());
                    jsonObject.addProperty("lobby", ((h) g3Var.u()).n1());
                    i.j().g(g3Var.u(), jsonObject);
                }
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                C0466a aVar = new C0466a(this.f29613s, this.f29614t, this.f29615u, this.f29616v, this.f29617w, this.f29618x, this.f29619y, this.f29620z, dVar);
                aVar.f29612r = obj;
                return aVar;
            }

            public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
                return ((C0466a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                int i10;
                int i11;
                boolean z10;
                String str;
                HomeGamesProvider e10;
                Object f10 = d.f();
                int i12 = this.f29611q;
                if (i12 == 0) {
                    u.b(obj);
                    m0 m0Var = (m0) this.f29612r;
                    Unit unit = null;
                    if (this.f29613s) {
                        q qVar = q.f40310c;
                        String J = this.f29614t.J();
                        if (J == null || (str = s.a1(J, "poker-", (String) null, 2, (Object) null)) == null) {
                            str = "";
                        }
                        if (qVar.K(str) && (e10 = e.f40132a.e(this.f29614t.N())) != null) {
                            b.d(e10.requestUserClubs());
                        }
                    }
                    TextView textView = this.f29614t.H().f19215d;
                    if (w1.I(this.f29615u.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                        i10 = 8;
                    } else {
                        i10 = 0;
                    }
                    textView.setVisibility(i10);
                    this.f29614t.H().f19219h.setText(this.f29616v.h());
                    TextView textView2 = this.f29614t.H().f19219h;
                    if (w1.I(this.f29617w.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                        i11 = 8;
                    } else if (w1.I(this.f29617w.get("lblHidden"), false)) {
                        i11 = 4;
                    } else {
                        i11 = 0;
                    }
                    textView2.setVisibility(i11);
                    String L = this.f29614t.L();
                    if (L == null || L.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        this.f29614t.H().f19214c.setVisibility(0);
                        this.f29614t.H().f19214c.setText(this.f29614t.L());
                        this.f29614t.H().f19214c.setOnClickListener(new f3(this.f29614t));
                    } else {
                        this.f29614t.H().f19215d.setVisibility(8);
                        this.f29614t.H().f19214c.setVisibility(8);
                        this.f29614t.H().f19214c.setOnClickListener((View.OnClickListener) null);
                    }
                    while (this.f29614t.H().f19216e.getItemDecorationCount() > 0) {
                        this.f29614t.H().f19216e.removeItemDecorationAt(0);
                    }
                    RecyclerView recyclerView = this.f29614t.H().f19216e;
                    int[] iArr = this.f29618x;
                    recyclerView.addItemDecoration(new qd.d(Arrays.copyOf(iArr, iArr.length)));
                    kotlin.jvm.internal.m0 m0Var2 = new kotlin.jvm.internal.m0();
                    oe.d T = this.f29614t.T();
                    if (T != null) {
                        this.f29614t.E(T, this.f29618x);
                        m0Var2.f39149a = new StaggeredGridLayoutManager(2, 0);
                        unit = Unit.f39065a;
                    }
                    if (unit == null) {
                        m0Var2.f39149a = new MfLinearLayoutManager(this.f29614t.itemView.getContext(), 0, false);
                    }
                    this.f29614t.H().f19216e.setLayoutManager((RecyclerView.p) m0Var2.f39149a);
                    if (this.f29613s) {
                        this.f29614t.D();
                    } else {
                        g3 g3Var = this.f29614t;
                        int i13 = this.f29619y;
                        me.a aVar = this.f29616v;
                        String str2 = this.f29620z;
                        this.f29611q = 1;
                        if (g3Var.l0(i13, aVar, str2, this) == f10) {
                            return f10;
                        }
                    }
                } else if (i12 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g3 g3Var, me.a aVar, int i10, d<? super a> dVar) {
            super(2, dVar);
            this.f29608r = g3Var;
            this.f29609s = aVar;
            this.f29610t = i10;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f29608r, this.f29609s, this.f29610t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            String str2;
            Object f10 = d.f();
            int i10 = this.f29607q;
            if (i10 == 0) {
                u.b(obj);
                g3 g3Var = this.f29608r;
                g3Var.g0(g3Var.G(this.f29609s.i(), this.f29608r.f29606w));
                this.f29608r.Y(this.f29609s.c());
                JsonObject u10 = w1.u(MfLobbyService.n1().t0(), "widget-lobby-cell-icons");
                boolean a10 = k3.f31309b.a(this.f29608r.J());
                if (a10) {
                    str = "max_poker";
                } else {
                    str = "max";
                }
                boolean z10 = false;
                this.f29608r.f0(w1.K(u10.get("min"), 0));
                this.f29608r.e0(m.d(w1.K(u10.get(str), 0), 4));
                JsonObject L = w1.L(this.f29608r.V().get("title"));
                String h10 = this.f29609s.h();
                String str3 = null;
                if (h10 != null) {
                    g3 g3Var2 = this.f29608r;
                    if (h10.length() == 0) {
                        z10 = true;
                    }
                    if (z10) {
                        String J = g3Var2.J();
                        if (J != null) {
                            h10 = s1.s(J);
                        } else {
                            h10 = null;
                        }
                    }
                    str2 = h10;
                } else {
                    str2 = null;
                }
                JsonObject L2 = w1.L(this.f29608r.V().get("gameCount"));
                g3 g3Var3 = this.f29608r;
                a.b e10 = this.f29609s.e();
                if (e10 != null) {
                    str3 = e10.b();
                }
                g3Var3.Z(str3);
                int[] g02 = com.pokerstars.casinog.views.d.g0(w1.O(w1.L(this.f29608r.V().get("collection")).get("gap"), ""));
                k2 c10 = c1.c();
                C0466a aVar = new C0466a(a10, this.f29608r, L2, this.f29609s, L, g02, this.f29610t, str2, (d<? super C0466a>) null);
                this.f29607q = 1;
                if (ln.i.g(c10, aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    public g3(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29606w = str;
    }

    /* JADX WARNING: type inference failed for: r1v20, types: [nd.w] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object l0(int r15, me.a r16, java.lang.String r17, kotlin.coroutines.d<? super kotlin.Unit> r18) {
        /*
            r14 = this;
            r0 = r14
            nd.h0 r1 = r14.Q()
            r2 = 0
            if (r1 == 0) goto L_0x0012
            r1.i0()
            r1 = -1
            r14.d0(r1)
            r14.c0(r2)
        L_0x0012:
            int r1 = r14.R()
            r3 = r15
            if (r1 == r3) goto L_0x00dd
            me.a$b r1 = r16.e()
            java.lang.String r4 = ""
            if (r1 == 0) goto L_0x0027
            java.lang.String r1 = r1.a()
            if (r1 != 0) goto L_0x0028
        L_0x0027:
            r1 = r4
        L_0x0028:
            le.e$a r5 = le.e.Companion
            le.e r1 = r5.a(r1)
            le.e r5 = le.e.LIVE_CASINO
            r6 = 1
            r7 = 0
            if (r1 != r5) goto L_0x0058
            nd.w r1 = new nd.w
            com.google.gson.JsonObject r4 = r14.V()
            java.util.List r5 = kotlin.collections.r.j()
            androidx.fragment.app.Fragment r8 = r14.u()
            if (r8 == 0) goto L_0x004e
            androidx.lifecycle.m r8 = r8.getLifecycle()
            if (r8 == 0) goto L_0x004e
            androidx.lifecycle.m$b r2 = r8.b()
        L_0x004e:
            androidx.lifecycle.m$b r8 = androidx.lifecycle.m.b.RESUMED
            if (r2 != r8) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r6 = 0
        L_0x0054:
            r1.<init>(r4, r5, r6)
            goto L_0x00a5
        L_0x0058:
            ae.a3 r1 = r14.H()
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f19220i
            r1.measure(r7, r7)
            android.view.View r1 = r0.itemView
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            int r1 = r1.height
            ae.a3 r5 = r14.H()
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.f19220i
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 * 2
            int r11 = r1 - r5
            nd.a r1 = new nd.a
            java.lang.String r5 = r14.J()
            if (r5 != 0) goto L_0x0081
            r9 = r4
            goto L_0x0082
        L_0x0081:
            r9 = r5
        L_0x0082:
            com.google.gson.JsonObject r10 = r14.V()
            com.google.gson.JsonArray r12 = r16.i()
            androidx.fragment.app.Fragment r4 = r14.u()
            if (r4 == 0) goto L_0x009a
            androidx.lifecycle.m r4 = r4.getLifecycle()
            if (r4 == 0) goto L_0x009a
            androidx.lifecycle.m$b r2 = r4.b()
        L_0x009a:
            androidx.lifecycle.m$b r4 = androidx.lifecycle.m.b.RESUMED
            if (r2 != r4) goto L_0x00a0
            r13 = 1
            goto L_0x00a1
        L_0x00a0:
            r13 = 0
        L_0x00a1:
            r8 = r1
            r8.<init>(r9, r10, r11, r12, r13)
        L_0x00a5:
            r14.b0(r1)
            ae.a3 r1 = r14.H()
            androidx.recyclerview.widget.RecyclerView r1 = r1.f19216e
            boolean r2 = we.g0.F()
            if (r2 == 0) goto L_0x00b7
            r2 = 10
            goto L_0x00b8
        L_0x00b7:
            r2 = 3
        L_0x00b8:
            r1.setItemViewCacheSize(r2)
            ae.a3 r1 = r14.H()
            androidx.recyclerview.widget.RecyclerView r1 = r1.f19216e
            cf.y r2 = r14.P()
            r1.setAdapter(r2)
            r14.d0(r15)
            r1 = r17
            r2 = r18
            java.lang.Object r1 = r14.M(r1, r2)
            java.lang.Object r2 = vk.d.f()
            if (r1 != r2) goto L_0x00da
            return r1
        L_0x00da:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        L_0x00dd:
            kotlin.Unit r1 = kotlin.Unit.f39065a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.g3.l0(int, me.a, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public void o(@NotNull me.a aVar, int i10) {
        View view = this.itemView;
        c.a aVar2 = c.f39167a;
        view.setBackgroundColor(Color.argb(255, aVar2.d(256), aVar2.d(256), aVar2.d(256)));
        y1 unused = k.d(n0.a(c1.b()), (CoroutineContext) null, (o0) null, new a(this, aVar, i10, (d<? super a>) null), 3, (Object) null);
    }
}
