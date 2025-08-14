package cf;

import ae.r3;
import android.view.View;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.d8;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import le.t0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import vf.r0;
import we.w1;

public final class a1 extends o {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f29332i = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final e1 f29333j = e1.ALL;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public x f29334d;

    /* renamed from: e  reason: collision with root package name */
    private d8 f29335e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final r3 f29336f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private List<t0> f29337g = new ArrayList();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public ArrayList<f0> f29338h = new ArrayList<>();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final String e(List<t0> list, int i10) {
            long a10 = list.get(i10).a();
            if (0 < a10) {
                return f1.l(a10, a1.f29333j, 2, 1, (q) null, false, 48, (Object) null);
            }
            return "-";
        }

        /* access modifiers changed from: private */
        public final String f(List<t0> list, int i10) {
            t0 t0Var = list.get(i10);
            String l10 = f1.l(t0Var.b(), a1.f29333j, 2, 1, (q) null, false, 48, (Object) null);
            if (t0Var.d() == 0 || t0Var.d() == t0Var.b()) {
                return l10;
            }
            String l11 = f1.l(t0Var.d(), a1.f29333j, 2, 1, (q) null, false, 48, (Object) null);
            return l11 + "/" + l10;
        }

        /* access modifiers changed from: private */
        public final String g(List<t0> list, int i10) {
            long j10;
            if (i10 < list.size() - 1) {
                j10 = list.get(i10 + 1).c() - list.get(i10).c();
            } else {
                j10 = 0;
            }
            if (j10 <= 0) {
                return "∞";
            }
            return w1.O(j10);
        }

        /* access modifiers changed from: private */
        public final String h(List<t0> list, int i10) {
            long j10;
            if (i10 == 0) {
                j10 = r0.f40477a.d2();
            } else {
                j10 = list.get(i10).e();
            }
            if (j10 == 0) {
                return "-";
            }
            String O = w1.O(j10);
            if (i10 == 0) {
                return O;
            }
            return "+" + O;
        }
    }

    public static final class b extends d8 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a1 f29339b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, a1 a1Var) {
            super(str);
            this.f29339b = a1Var;
        }

        public void k() {
            super.k();
            this.f29339b.y(r0.f40477a.L0());
            x u10 = this.f29339b.f29334d;
            if (u10 != null) {
                u10.H(this.f29339b.f29338h);
            }
        }
    }

    public a1(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29336f = r3.a(view);
    }

    /* access modifiers changed from: private */
    public final void y(List<t0> list) {
        if (!Intrinsics.a(this.f29337g, list)) {
            this.f29337g = list;
            this.f29338h.clear();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ArrayList<f0> arrayList = this.f29338h;
                a aVar = f29332i;
                arrayList.add(new f0(aVar.f(list, i10), aVar.e(list, i10), aVar.h(list, i10), aVar.g(list, i10)));
            }
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        y(r0.f40477a.L0());
        this.f29334d = new x(this.f29338h);
        this.f29336f.f20145b.setLayoutManager(new MfLinearLayoutManager(this.itemView.getContext(), 1, false));
        this.f29336f.f20145b.setAdapter(this.f29334d);
    }

    public void s(boolean z10) {
        String l22;
        if (!z10) {
            d8 d8Var = this.f29335e;
            if (d8Var != null) {
                d8Var.a();
            }
        } else if (this.f29335e == null && (l22 = r0.l2()) != null) {
            this.f29335e = new b(l22, this);
        }
    }
}
