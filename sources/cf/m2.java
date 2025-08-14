package cf;

import ae.y2;
import ag.g;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.a0;
import com.pokerstars.casinog.fragments.b0;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.urbanairship.actions.FetchDeviceInfoAction;
import de.h0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import le.e;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class m2 extends n {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final y2 f29843e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private JsonArray f29844f = new JsonArray();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public String f29845g = "";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public WeakReference<FragmentDelegate> f29846h = new WeakReference<>((Object) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public ViewPager2.i f29847i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f29848j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f29849k;

    public static final class a extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m2 f29850a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JsonArray f29851b;

        a(m2 m2Var, JsonArray jsonArray) {
            this.f29850a = m2Var;
            this.f29851b = jsonArray;
        }

        public void onPageSelected(int i10) {
            Fragment fragment;
            FragmentManager childFragmentManager;
            Fragment u10 = this.f29850a.u();
            if (u10 == null || (childFragmentManager = u10.getChildFragmentManager()) == null) {
                fragment = null;
            } else {
                fragment = childFragmentManager.n0("f" + i10);
            }
            FragmentDelegate fragmentDelegate = (FragmentDelegate) this.f29850a.f29846h.get();
            if ((fragment instanceof FragmentDelegate) && !Intrinsics.a(fragment, fragmentDelegate)) {
                if (fragmentDelegate != null) {
                    fragmentDelegate.onFragmentFocusChanged(false);
                }
                ((FragmentDelegate) fragment).onFragmentFocusChanged(true);
                this.f29850a.f29846h = new WeakReference(fragment);
                String n10 = g3.n();
                if (n10 != null) {
                    JsonArray jsonArray = this.f29851b;
                    m2 m2Var = this.f29850a;
                    if (s.W(n10, "sn.all-games-filter-", false, 2, (Object) null)) {
                        m2Var.f29848j = w1.z(w1.s(jsonArray.get(i10), ProductAction.ACTION_DETAIL), "pageId");
                        sd.c cVar = sd.c.f28159a;
                        cVar.q(m2Var.f29848j);
                        cVar.C("sn.all-games-filter-" + m2Var.f29848j);
                    }
                }
            }
        }
    }

    public static final class b extends FragmentStateAdapter {

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ JsonArray f29852o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ m2 f29853p;

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ boolean f29854q;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Fragment fragment, JsonArray jsonArray, m2 m2Var, boolean z10) {
            super(fragment);
            this.f29852o = jsonArray;
            this.f29853p = m2Var;
            this.f29854q = z10;
        }

        @NotNull
        public Fragment G(int i10) {
            Object obj;
            JsonElement s10 = w1.s(this.f29852o.get(i10), ProductAction.ACTION_DETAIL);
            String z10 = w1.z(s10, "pageId");
            e a10 = e.Companion.a(w1.A(s10, "design", ""));
            if (y6.h(z10)) {
                return h0.f25008a.a(z10);
            }
            if (Intrinsics.a(this.f29853p.f29845g, z10)) {
                return a0.a.c(a0.f23828h0, this.f29853p.f29845g, (String) null, this.f29854q, (String) null, a10, !this.f29853p.f29849k, 10, (Object) null);
            }
            Iterator it = MfLobbyService.n1().A0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.a(z.i0(w1.L((JsonElement) obj).keySet()), z10)) {
                    break;
                }
            }
            String N = w1.N(w1.L(w1.u((JsonElement) obj, z10).get("data")).get(FetchDeviceInfoAction.TAGS_KEY));
            ArrayList arrayList = new ArrayList();
            if (N != null) {
                arrayList.addAll(s.O0(N, new String[]{","}, false, 0, 6, (Object) null));
            }
            return a0.a.d(a0.f23828h0, this.f29853p.f29845g, arrayList, this.f29854q, (String) null, a10, !this.f29853p.f29849k, 8, (Object) null);
        }

        public int getItemCount() {
            return this.f29852o.size();
        }
    }

    public static final class c implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewPager2 f29855a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m2 f29856b;

        c(ViewPager2 viewPager2, m2 m2Var) {
            this.f29855a = viewPager2;
            this.f29856b = m2Var;
        }

        public void onViewAttachedToWindow(@NotNull View view) {
            ViewPager2 viewPager2 = this.f29855a;
            ViewPager2.i B = this.f29856b.f29847i;
            if (B == null) {
                B = null;
            }
            viewPager2.g(B);
        }

        public void onViewDetachedFromWindow(@NotNull View view) {
            ViewPager2 viewPager2 = this.f29855a;
            ViewPager2.i B = this.f29856b.f29847i;
            if (B == null) {
                B = null;
            }
            viewPager2.n(B);
        }
    }

    public m2(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment, true);
        this.f29843e = y2.a(view);
        this.f29849k = fragment instanceof b0;
    }

    /* access modifiers changed from: private */
    public static final void G(JsonArray jsonArray, TabLayout.Tab tab, int i10) {
        tab.setText((CharSequence) w1.z(jsonArray.get(i10), "title"));
    }

    /* access modifiers changed from: private */
    public static final void H(m2 m2Var, y2 y2Var, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int tabCount;
        TabLayout.TabView tabView;
        Context context = m2Var.itemView.getContext();
        if (context != null && (tabCount = y2Var.f20354c.getTabCount()) > 0) {
            int i18 = 0;
            for (int i19 = 0; i19 < tabCount; i19++) {
                View childAt = ((ViewGroup) y2Var.f20354c.getChildAt(0)).getChildAt(i19);
                TabLayout.Tab tabAt = y2Var.f20354c.getTabAt(i19);
                if (!(tabAt == null || (tabView = tabAt.view) == null)) {
                    String O = w1.O(w1.L(m2Var.f29844f.get(i19)).get(TtmlNode.TAG_STYLE), "");
                    int childCount = tabView.getChildCount();
                    for (int i20 = 0; i20 < childCount; i20++) {
                        View childAt2 = tabView.getChildAt(i20);
                        if (childAt2 instanceof TextView) {
                            TextView textView = (TextView) childAt2;
                            if (!Intrinsics.a(textView.getTag(), O)) {
                                d.h(childAt2, y7.f(O));
                                textView.setTag(O);
                            }
                        }
                    }
                }
                i18 += childAt.getWidth();
            }
            if (i18 < g0.t(context).x) {
                y2Var.f20354c.setTabMode(1);
            }
        }
    }

    private final JsonArray I(JsonArray jsonArray) {
        JsonArray jsonArray2 = new JsonArray();
        Iterator it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement jsonElement = (JsonElement) it.next();
            if (g.c(w1.s(jsonElement, "visibility"), false, 2, (Object) null)) {
                jsonArray2.add(jsonElement);
            }
        }
        return jsonArray2;
    }

    public final void J(int i10, boolean z10) {
        this.f29843e.f20353b.j(i10, z10);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        int i11;
        y2 y2Var = this.f29843e;
        String N = w1.N(jsonObject.get("catId"));
        if (N == null) {
            N = "";
        }
        this.f29845g = N;
        JsonArray I = I(jsonObject.getAsJsonArray(FirebaseAnalytics.Param.ITEMS));
        this.f29844f = I;
        int i12 = 0;
        boolean I2 = w1.I(jsonObject.get("show_legal_footer"), false);
        this.f29847i = new a(this, I);
        ViewPager2 viewPager2 = y2Var.f20353b;
        Fragment u10 = u();
        if (u10 != null) {
            viewPager2.setAdapter(new b(u10, I, this, I2));
        }
        viewPager2.setUserInputEnabled(false);
        RecyclerView.h adapter = y2Var.f20353b.getAdapter();
        if (adapter != null) {
            i11 = adapter.getItemCount() - 1;
        } else {
            i11 = 0;
        }
        if (i11 <= 0) {
            i11 = -1;
        }
        viewPager2.setOffscreenPageLimit(i11);
        viewPager2.addOnAttachStateChangeListener(new c(viewPager2, this));
        new TabLayoutMediator(y2Var.f20354c, y2Var.f20353b, new k2(I)).attach();
        TabLayout tabLayout = y2Var.f20354c;
        if (tabLayout.getTabCount() <= 1) {
            i12 = 8;
        }
        tabLayout.setVisibility(i12);
        y2Var.f20354c.addOnLayoutChangeListener(new l2(this, y2Var));
        d.K(this.itemView, y7.f(w1.N(jsonObject.get(TtmlNode.TAG_STYLE))));
    }

    public String q() {
        FragmentDelegate fragmentDelegate = this.f29846h.get();
        if (fragmentDelegate instanceof i4) {
            return ((i4) fragmentDelegate).i0();
        }
        return super.q();
    }

    public String r() {
        return this.f29848j;
    }
}
