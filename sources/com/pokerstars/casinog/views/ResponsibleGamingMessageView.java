package com.pokerstars.casinog.views;

import ae.d4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.f1;
import ld.k1;
import ld.m1;
import le.o0;
import org.jetbrains.annotations.NotNull;
import we.p1;
import we.t;
import ze.j0;
import ze.k0;
import ze.l0;
import ze.m0;

public final class ResponsibleGamingMessageView extends FrameLayout {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f30656b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final List<Integer> f30657c = r.m(Integer.valueOf(k1.responsible_gaming_message_1), Integer.valueOf(k1.responsible_gaming_message_2));
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public d4 f30658a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f30659a = new b();

        private b() {
        }

        private final void a(String str) {
            if (Intrinsics.a(str, "openResponsibleGamingMessage")) {
                i();
            } else if (Intrinsics.a(str, "openPlayersInfoService")) {
                h();
            }
        }

        public static /* synthetic */ void c(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            bVar.b(str);
        }

        public static /* synthetic */ void e(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            bVar.d(str);
        }

        public static /* synthetic */ void g(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            bVar.f(str);
        }

        private final void h() {
            if (p1.u("https://www.joueurs-info-service.fr/")) {
                f0.A0().w1("https://www.joueurs-info-service.fr/");
            }
        }

        private final void i() {
            i.j().g((Fragment) null, u0.J("sn.responsible-gaming-message", y6.b.DIALOG));
        }

        public final void b(String str) {
            if (str == null) {
                str = new o0(MfLobbyService.n1().P1()).b();
            }
            a(str);
        }

        public final void d(String str) {
            if (str == null) {
                str = new o0(MfLobbyService.n1().P1()).c();
            }
            a(str);
        }

        public final void f(String str) {
            if (str == null) {
                str = new o0(MfLobbyService.n1().P1()).e();
            }
            a(str);
        }
    }

    public static final class c extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        private int f30660a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List<Integer> f30661b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ResponsibleGamingMessageView f30662c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(List<Integer> list, ResponsibleGamingMessageView responsibleGamingMessageView) {
            super(180000, 180000);
            this.f30661b = list;
            this.f30662c = responsibleGamingMessageView;
        }

        public void onFinish() {
            int i10 = this.f30660a + 1;
            this.f30660a = i10;
            if (i10 == this.f30661b.size()) {
                this.f30660a = 0;
            }
            Drawable drawable = androidx.core.content.a.getDrawable(this.f30662c.getContext(), this.f30661b.get(this.f30660a).intValue());
            d4 e10 = this.f30662c.f30658a;
            if (e10 == null) {
                e10 = null;
            }
            e10.f19385e.setImageDrawable(drawable);
            cancel();
            start();
        }

        public void onTick(long j10) {
        }
    }

    public ResponsibleGamingMessageView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        f(context);
    }

    private final void f(Context context) {
        this.f30658a = d4.b(LayoutInflater.from(context), this, true);
        if (MfRAMService.R1().c4()) {
            JsonObject L = w1.L(y7.e().h("responsibleGamingMessageView"));
            o0 o0Var = new o0(MfLobbyService.n1().P1());
            if (!o0Var.g()) {
                l();
            } else if (!o0Var.h()) {
                k();
            }
            int i10 = 8;
            d4 d4Var = null;
            if (o0Var.i()) {
                d4 d4Var2 = this.f30658a;
                if (d4Var2 == null) {
                    d4Var2 = null;
                }
                d4Var2.f19386f.setVisibility(0);
                d4 d4Var3 = this.f30658a;
                if (d4Var3 == null) {
                    d4Var3 = null;
                }
                d4Var3.f19385e.setVisibility(4);
                d4 d4Var4 = this.f30658a;
                if (d4Var4 == null) {
                    d4Var4 = null;
                }
                ImageView imageView = d4Var4.f19382b;
                if (o0Var.f()) {
                    i10 = 0;
                }
                imageView.setVisibility(i10);
                imageView.setOnClickListener(new j0());
                d4 d4Var5 = this.f30658a;
                if (d4Var5 != null) {
                    d4Var = d4Var5;
                }
                TextView textView = d4Var.f19387g.f19423b;
                textView.setVisibility(0);
                textView.setText(o0Var.d());
                textView.setOnClickListener(new k0());
                d.K(this, L);
                return;
            }
            List<Integer> list = f30657c;
            if (true ^ list.isEmpty()) {
                d4 d4Var6 = this.f30658a;
                if (d4Var6 == null) {
                    d4Var6 = null;
                }
                d4Var6.f19386f.setVisibility(0);
                d4 d4Var7 = this.f30658a;
                if (d4Var7 == null) {
                    d4Var7 = null;
                }
                d4Var7.f19387g.f19423b.setVisibility(4);
                d4 d4Var8 = this.f30658a;
                if (d4Var8 == null) {
                    d4Var8 = null;
                }
                ImageSwitcher imageSwitcher = d4Var8.f19385e;
                imageSwitcher.setVisibility(0);
                imageSwitcher.setImageDrawable(androidx.core.content.a.getDrawable(context, ((Number) z.h0(list)).intValue()));
                imageSwitcher.setInAnimation(context, f1.slide_in_up);
                imageSwitcher.setOutAnimation(context, f1.slide_out_up);
                imageSwitcher.setOnClickListener(new l0());
                d4 d4Var9 = this.f30658a;
                if (d4Var9 != null) {
                    d4Var = d4Var9;
                }
                ImageView imageView2 = d4Var.f19382b;
                if (o0Var.f()) {
                    i10 = 0;
                }
                imageView2.setVisibility(i10);
                imageView2.setOnClickListener(new m0());
                d.K(this, L);
                m(list);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void g(View view) {
        b.c(b.f30659a, (String) null, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void h(View view) {
        b.g(b.f30659a, (String) null, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void i(View view) {
        b.e(b.f30659a, (String) null, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void j(View view) {
        b.c(b.f30659a, (String) null, 1, (Object) null);
    }

    private final void k() {
        t tVar = new t();
        int i10 = m1.f26671f6;
        d4 d4Var = this.f30658a;
        d4 d4Var2 = null;
        if (d4Var == null) {
            d4Var = null;
        }
        t c10 = tVar.c(i10, d4Var.f19386f);
        t.a aVar = t.f28781e;
        t d10 = c10.i((Integer) aVar.a()).d((Integer) aVar.a());
        int i11 = m1.secondaryIcon;
        t g10 = d10.g(Integer.valueOf(i11));
        int i12 = m1.responsibleGamingMessageTextView;
        g10.h(Integer.valueOf(i12)).b();
        t tVar2 = new t();
        d4 d4Var3 = this.f30658a;
        if (d4Var3 == null) {
            d4Var3 = null;
        }
        tVar2.c(i11, d4Var3.f19386f).d((Integer) aVar.a()).f((Integer) aVar.a()).h(Integer.valueOf(i10)).i((Integer) aVar.a()).b();
        t tVar3 = new t();
        d4 d4Var4 = this.f30658a;
        if (d4Var4 != null) {
            d4Var2 = d4Var4;
        }
        tVar3.c(i12, d4Var2.f19386f).g(Integer.valueOf(i10)).b();
    }

    private final void l() {
        d4 d4Var = this.f30658a;
        d4 d4Var2 = null;
        if (d4Var == null) {
            d4Var = null;
        }
        d4Var.f19388h.setVisibility(8);
        t tVar = new t();
        int i10 = m1.responsibleGamingMessageTextView;
        d4 d4Var3 = this.f30658a;
        if (d4Var3 == null) {
            d4Var3 = null;
        }
        t c10 = tVar.c(i10, d4Var3.f19386f);
        int i11 = m1.f26671f6;
        c10.g(Integer.valueOf(i11)).b();
        t tVar2 = new t();
        d4 d4Var4 = this.f30658a;
        if (d4Var4 != null) {
            d4Var2 = d4Var4;
        }
        t c11 = tVar2.c(i11, d4Var2.f19386f);
        t.a aVar = t.f28781e;
        c11.d((Integer) aVar.a()).f((Integer) aVar.a()).h(Integer.valueOf(i10)).i((Integer) aVar.a()).b();
    }

    private final void m(List<Integer> list) {
        new c(list, this).start();
    }
}
