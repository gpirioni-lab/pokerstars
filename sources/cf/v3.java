package cf;

import ae.t;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewTreeObserver;
import com.arasthel.spannedgridlayoutmanager.f;
import com.pokerstars.mpbba.api.utils.ViewUtils;
import java.util.List;
import kotlin.jvm.functions.Function1;
import nd.a0;
import oe.d;
import org.jetbrains.annotations.NotNull;

public final class v3 extends m {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final t f30120e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public a0 f30121f;

    /* renamed from: g  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f30122g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f30123h;

    static final class a extends kotlin.jvm.internal.t implements Function1<Integer, f> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f30124l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ List<le.a0> f30125m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar, List<? extends le.a0> list) {
            super(1);
            this.f30124l = dVar;
            this.f30125m = list;
        }

        @NotNull
        public final f b(int i10) {
            oe.b a10 = this.f30124l.a(i10, this.f30125m.size());
            return new f(a10.d(), a10.b());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        private int f30126a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v3 f30127b;

        b(v3 v3Var) {
            this.f30127b = v3Var;
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public void onGlobalLayout() {
            int childCount = this.f30127b.f30120e.f20188b.getChildCount();
            int i10 = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f30127b.f30120e.f20188b.getChildAt(i11);
                i10 = (int) Math.max((float) i10, childAt.getY() + ((float) childAt.getHeight()));
            }
            if (this.f30126a != i10) {
                this.f30126a = i10;
                this.f30127b.f30120e.f20188b.getLayoutParams().height = i10;
                a0 v10 = this.f30127b.f30121f;
                if (v10 != null) {
                    v10.notifyDataSetChanged();
                }
            }
        }
    }

    public v3(@NotNull View view) {
        super(view);
        this.f30120e = t.a(view);
    }

    public void r() {
        ViewUtils.safeRemoveOnGlobalLayoutListener(this.itemView, this.f30122g);
        this.f30122g = null;
        super.r();
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [com.pokerstars.casinog.views.MosaicLayoutManager, com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u(androidx.fragment.app.Fragment r9) {
        /*
            r8 = this;
            ae.t r0 = r8.f30120e
            androidx.recyclerview.widget.RecyclerView r0 = r0.f20188b
            r0.removeAllViews()
            le.a0 r0 = r8.p()
            java.util.List r0 = r0.b()
            if (r0 == 0) goto L_0x0031
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x001a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0035
            java.lang.Object r2 = r0.next()
            r3 = r2
            le.a0 r3 = (le.a0) r3
            boolean r3 = r3.g()
            if (r3 == 0) goto L_0x001a
            r1.add(r2)
            goto L_0x001a
        L_0x0031:
            java.util.List r1 = kotlin.collections.r.j()
        L_0x0035:
            nd.a0 r0 = new nd.a0
            r0.<init>(r1, r9)
            r8.f30121f = r0
            le.a0 r9 = r8.p()
            java.lang.String r9 = r9.c()
            r0 = 1
            if (r9 == 0) goto L_0x0072
            boolean r9 = r8.f30123h
            if (r9 != 0) goto L_0x0072
            com.pokerstars.mf.y7 r9 = com.pokerstars.mf.y7.e()
            le.a0 r2 = r8.p()
            java.lang.String r2 = r2.c()
            com.google.gson.JsonElement r9 = r9.h(r2)
            com.google.gson.JsonObject r9 = com.pokerstars.mf.w1.L(r9)
            java.lang.String r2 = "gap"
            boolean r2 = r9.has(r2)
            if (r2 == 0) goto L_0x0072
            com.pokerstars.casinog.views.d r2 = com.pokerstars.casinog.views.d.f30691a
            ae.t r3 = r8.f30120e
            androidx.recyclerview.widget.RecyclerView r3 = r3.f20188b
            r2.x(r3, r9)
            r8.f30123h = r0
        L_0x0072:
            le.a0 r9 = r8.p()
            com.google.gson.JsonArray r9 = r9.t()
            com.google.gson.JsonArray r9 = com.pokerstars.mf.w1.H(r9)
            java.util.ArrayList r9 = com.pokerstars.mf.w1.c(r9)
            java.util.ListIterator r2 = r9.listIterator()
        L_0x0086:
            boolean r3 = r2.hasNext()
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L_0x00b6
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            r6 = 2
            java.lang.String r7 = "d"
            boolean r4 = kotlin.text.s.W(r3, r7, r5, r6, r4)
            if (r4 == 0) goto L_0x0086
            kotlin.text.Regex r4 = new kotlin.text.Regex
            r4.<init>((java.lang.String) r7)
            java.lang.String r5 = ""
            java.lang.String r3 = r4.replace(r3, r5)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L_0x00b2
            r2.remove()
            goto L_0x0086
        L_0x00b2:
            r2.set(r3)
            goto L_0x0086
        L_0x00b6:
            int r2 = r9.size()
            if (r2 <= 0) goto L_0x00c4
            oe.d r4 = new oe.d
            oe.c r2 = oe.c.VERTICAL
            r3 = 3
            r4.<init>(r2, r9, r3, r5)
        L_0x00c4:
            if (r4 == 0) goto L_0x00f6
            oe.c r9 = r4.b()
            oe.c r0 = oe.c.HORIZONTAL
            if (r9 != r0) goto L_0x00d1
            com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$c r9 = com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager.c.HORIZONTAL
            goto L_0x00d3
        L_0x00d1:
            com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$c r9 = com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager.c.VERTICAL
        L_0x00d3:
            com.pokerstars.casinog.views.MosaicLayoutManager r0 = new com.pokerstars.casinog.views.MosaicLayoutManager
            int r2 = r4.d()
            r0.<init>(r9, r2)
            com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$e r9 = new com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager$e
            cf.v3$a r2 = new cf.v3$a
            r2.<init>(r4, r1)
            r9.<init>(r2)
            r0.G(r9)
            cf.v3$b r9 = new cf.v3$b
            r9.<init>(r8)
            r8.f30122g = r9
            android.view.View r1 = r8.itemView
            com.pokerstars.mpbba.api.utils.ViewUtils.safeAddOnGlobalLayoutListener(r1, r9)
            goto L_0x0102
        L_0x00f6:
            com.pokerstars.casinog.views.MfLinearLayoutManager r9 = new com.pokerstars.casinog.views.MfLinearLayoutManager
            android.view.View r1 = r8.itemView
            android.content.Context r1 = r1.getContext()
            r9.<init>(r1, r0, r5)
            r0 = r9
        L_0x0102:
            ae.t r9 = r8.f30120e
            androidx.recyclerview.widget.RecyclerView r9 = r9.f20188b
            r9.setLayoutManager(r0)
            ae.t r9 = r8.f30120e
            androidx.recyclerview.widget.RecyclerView r9 = r9.f20188b
            nd.a0 r0 = r8.f30121f
            r9.setAdapter(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.v3.u(androidx.fragment.app.Fragment):void");
    }
}
