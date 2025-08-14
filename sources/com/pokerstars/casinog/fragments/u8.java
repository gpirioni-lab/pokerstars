package com.pokerstars.casinog.fragments;

import ae.q0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mppoker.PKRHubWidgetType;
import com.pokerstars.mppoker.WebWidgetView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class u8 extends e {
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    public static final a f24574i0 = new a((DefaultConstructorMarker) null);

    /* renamed from: g0  reason: collision with root package name */
    private final int f24575g0 = o1.fragment_category_poker;

    /* renamed from: h0  reason: collision with root package name */
    private q0 f24576h0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final u8 a() {
            u8 u8Var = new u8();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_TITLE", y6.f("sn.the-rail"));
            bundle.putBoolean("ARG_SHOW_IMAGE", true);
            u8Var.setArguments(bundle);
            return u8Var;
        }
    }

    public static final class b extends RecyclerView.h<a> {

        public final class a extends RecyclerView.f0 {
            public a(@NotNull View view) {
                super(view);
            }

            public final void m(int i10) {
                PKRHubWidgetType pKRHubWidgetType;
                Context context = this.itemView.getContext();
                if (i10 == 0) {
                    pKRHubWidgetType = PKRHubWidgetType.PKRHWT_Feed;
                } else {
                    pKRHubWidgetType = PKRHubWidgetType.PKRHWT_Twitch;
                }
                WebWidgetView webWidgetView = new WebWidgetView(context, pKRHubWidgetType);
                ((NestedScrollView) this.itemView).addView(webWidgetView);
                webWidgetView.startSession();
            }
        }

        /* renamed from: E */
        public void onBindViewHolder(@NotNull a aVar, int i10) {
            aVar.m(i10);
        }

        @NotNull
        /* renamed from: F */
        public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
            NestedScrollView nestedScrollView = new NestedScrollView(viewGroup.getContext());
            nestedScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            return new a(nestedScrollView);
        }

        public int getItemCount() {
            return 2;
        }
    }

    @NotNull
    public static final u8 e1() {
        return f24574i0.a();
    }

    /* access modifiers changed from: private */
    public static final void f1(TabLayout.Tab tab, int i10) {
        tab.setText((CharSequence) z2.r(i10 == 0 ? "TXTMOB_Feed" : "TXTCLI_The_Rail", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
    }

    /* access modifiers changed from: private */
    public static final void g1(q0 q0Var, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int tabCount;
        TabLayout.TabView tabView;
        if (q0Var.f20074h.getContext() != null && (tabCount = q0Var.f20074h.getTabCount()) > 0) {
            JsonObject f10 = y7.f("poker-rail-menu-tab-style");
            for (int i18 = 0; i18 < tabCount; i18++) {
                TabLayout.Tab tabAt = q0Var.f20074h.getTabAt(i18);
                if (!(tabAt == null || (tabView = tabAt.view) == null)) {
                    int childCount = tabView.getChildCount();
                    for (int i19 = 0; i19 < childCount; i19++) {
                        View childAt = tabView.getChildAt(i19);
                        if (childAt instanceof TextView) {
                            TextView textView = (TextView) childAt;
                            if (!Intrinsics.a(textView.getTag(), "poker-rail-menu-tab-style")) {
                                d.h(childAt, f10);
                                textView.setTag("poker-rail-menu-tab-style");
                            }
                        }
                    }
                }
            }
        }
    }

    public int K0() {
        return this.f24575g0;
    }

    public int L0(String str) {
        return o0.b();
    }

    @NotNull
    public String i0() {
        return "sn.the-rail";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f24576h0 = q0.a(onCreateView);
        return onCreateView;
    }

    public void onDestroyView() {
        this.f24576h0 = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        super.onViewCreated(view, bundle);
        b bVar = new b();
        q0 q0Var = this.f24576h0;
        if (q0Var != null) {
            q0Var.f20076j.setAdapter(bVar);
            new TabLayoutMediator(q0Var.f20074h, q0Var.f20076j, new s8()).attach();
            q0Var.f20074h.addOnLayoutChangeListener(new t8(q0Var));
            TabLayout tabLayout = q0Var.f20074h;
            if (tabLayout.getTabCount() > 1) {
                d.h(q0Var.f20074h, w1.L(y7.e().h("pkr-branded-lobby-menu-style")));
                i10 = 0;
            } else {
                i10 = 8;
            }
            tabLayout.setVisibility(i10);
        }
        d.K(view, w1.L(y7.e().h("poker-therail-style")));
    }

    public boolean shouldClose() {
        return true;
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
