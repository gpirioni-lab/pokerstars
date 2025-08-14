package de;

import ag.g;
import android.view.View;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.p;
import cf.o;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.s0;
import ze.i;

public final class n extends h {
    @NotNull

    /* renamed from: t0  reason: collision with root package name */
    public static final a f25039t0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: u0  reason: collision with root package name */
    public static WeakReference<n> f25040u0;
    @NotNull

    /* renamed from: r0  reason: collision with root package name */
    private final String f25041r0 = "OneLobbyFragment";

    /* renamed from: s0  reason: collision with root package name */
    private ArrayList<me.a> f25042s0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n a() {
            n nVar = new n();
            b(new WeakReference(nVar));
            return nVar;
        }

        public final void b(WeakReference<n> weakReference) {
            n.f25040u0 = weakReference;
        }
    }

    public static final class b implements p {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f25043a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<me.a> f25044b;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ n f25045l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ int f25046m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ int f25047n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ Object f25048o;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(n nVar, int i10, int i11, Object obj) {
                super(0);
                this.f25045l = nVar;
                this.f25046m = i10;
                this.f25047n = i11;
                this.f25048o = obj;
            }

            @NotNull
            public final String invoke() {
                String F1 = this.f25045l.I1();
                int i10 = this.f25046m;
                int i11 = this.f25047n;
                Object obj = this.f25048o;
                return F1 + " - onChanged position = " + i10 + ", count = " + i11 + ", payload = " + obj;
            }
        }

        /* renamed from: de.n$b$b  reason: collision with other inner class name */
        static final class C0355b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ n f25049l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ int f25050m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ int f25051n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0355b(n nVar, int i10, int i11) {
                super(0);
                this.f25049l = nVar;
                this.f25050m = i10;
                this.f25051n = i11;
            }

            @NotNull
            public final String invoke() {
                String F1 = this.f25049l.I1();
                int i10 = this.f25050m;
                int i11 = this.f25051n;
                return F1 + " - onInserted position = " + i10 + ", count = " + i11;
            }
        }

        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ n f25052l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ int f25053m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ int f25054n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(n nVar, int i10, int i11) {
                super(0);
                this.f25052l = nVar;
                this.f25053m = i10;
                this.f25054n = i11;
            }

            @NotNull
            public final String invoke() {
                String F1 = this.f25052l.I1();
                int i10 = this.f25053m;
                int i11 = this.f25054n;
                return F1 + " - onMoved fromPosition = " + i10 + ", toPosition = " + i11;
            }
        }

        static final class d extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ n f25055l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ b f25056m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ int f25057n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ int f25058o;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(n nVar, b bVar, int i10, int i11) {
                super(0);
                this.f25055l = nVar;
                this.f25056m = bVar;
                this.f25057n = i10;
                this.f25058o = i11;
            }

            @NotNull
            public final String invoke() {
                String F1 = this.f25055l.I1();
                String simpleName = this.f25056m.getClass().getSimpleName();
                int i10 = this.f25057n;
                int i11 = this.f25058o;
                return F1 + " - onRemoved " + simpleName + " position = " + i10 + ", count = " + i11;
            }
        }

        b(n nVar, ArrayList<me.a> arrayList) {
            this.f25043a = nVar;
            this.f25044b = arrayList;
        }

        private final void e(int i10) {
            int i11;
            ArrayList<me.a> arrayList;
            me.a aVar;
            o oVar;
            ArrayList<me.a> arrayList2 = this.f25044b;
            if (arrayList2 != null) {
                i11 = arrayList2.size();
            } else {
                i11 = 0;
            }
            if (i10 < i11 && (arrayList = this.f25044b) != null && (aVar = (me.a) z.k0(arrayList, i10)) != null) {
                n nVar = this.f25043a;
                boolean c10 = g.c(aVar.l(), false, 2, (Object) null);
                if (!nVar.f24998m0 && Intrinsics.a("casino-races-lobby-widget", aVar.k())) {
                    nVar.f24998m0 = true;
                }
                if (c10) {
                    oVar = bf.b.b(aVar, nVar, nVar.f24993h0);
                    i.f40865a.c(oVar, aVar, i10);
                } else {
                    oVar = i.f40865a.d("common-divider-widget", "", nVar.f24993h0, nVar.m1());
                }
                if (nVar.f24993h0.getChildCount() >= i10) {
                    nVar.f24993h0.addView(oVar.itemView, i10);
                    nVar.f24990a0.add(i10, oVar);
                }
            }
        }

        private final void f(int i10) {
            View childAt = this.f25043a.f24993h0.getChildAt(i10);
            Iterator<o> it = this.f25043a.f24990a0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o next = it.next();
                if (next.itemView == childAt) {
                    this.f25043a.f24990a0.remove(next);
                    next.t();
                    break;
                }
            }
            if (childAt != null) {
                this.f25043a.f24993h0.removeView(childAt);
            }
        }

        public void a(int i10, int i11) {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, f.APP_STRATEGY, (e) null, (f[]) null, new C0355b(this.f25043a, i10, i11), 6, (Object) null);
            for (int i12 = 0; i12 < i11; i12++) {
                e(i10 + i12);
            }
        }

        public void b(int i10, int i11) {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, f.APP_STRATEGY, (e) null, (f[]) null, new d(this.f25043a, this, i10, i11), 6, (Object) null);
            for (int i12 = 0; i12 < i11; i12++) {
                f(i10);
            }
        }

        public void c(int i10, int i11, Object obj) {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, f.APP_STRATEGY, (e) null, (f[]) null, new a(this.f25043a, i10, i11, obj), 6, (Object) null);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = i10 + i12;
                f(i13);
                e(i13);
            }
        }

        public void d(int i10, int i11) {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, f.APP_STRATEGY, (e) null, (f[]) null, new c(this.f25043a, i10, i11), 6, (Object) null);
            View childAt = this.f25043a.f24993h0.getChildAt(i10);
            View childAt2 = this.f25043a.f24993h0.getChildAt(i11);
            this.f25043a.f24993h0.removeView(childAt);
            this.f25043a.f24993h0.addView(childAt, i11);
            this.f25043a.f24990a0.set(i10, this.f25043a.f24990a0.get(i11));
            this.f25043a.f24993h0.removeView(childAt2);
            this.f25043a.f24993h0.addView(childAt2, i10);
            this.f25043a.f24990a0.set(i11, this.f25043a.f24990a0.get(i10));
        }
    }

    private final void H1(ArrayList<me.a> arrayList) {
        h.b(new s0(this.f25042s0, arrayList)).b(new b(this, arrayList));
    }

    /* access modifiers changed from: private */
    public final String I1() {
        return n.class.getSimpleName();
    }

    @NotNull
    public String i0() {
        return "sn.one_lobby_frg";
    }

    /* access modifiers changed from: protected */
    public void l1(boolean z10) {
        if (z10) {
            H1((ArrayList<me.a>) null);
            this.f25042s0 = null;
            this.f24993h0.removeAllViews();
        }
        ArrayList<me.a> arrayList = new ArrayList<>();
        for (JsonElement asJsonObject : MfLobbyService.n1().C1()) {
            JsonArray<JsonElement> asJsonArray = asJsonObject.getAsJsonObject().getAsJsonArray("widgets");
            if (asJsonArray != null) {
                for (JsonElement fromJson : asJsonArray) {
                    arrayList.add(new Gson().fromJson(fromJson, me.a.class));
                }
            }
        }
        H1(arrayList);
        this.f25042s0 = arrayList;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String o1() {
        return "";
    }
}
