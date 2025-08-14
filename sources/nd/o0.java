package nd;

import ag.e;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import cf.v0;
import cf.w0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.JsonObject;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.n1;
import com.pokerstars.mf.o3;
import com.pokerstars.mpbba.api.Navigator;
import com.urbanairship.remotedata.RemoteData;
import hf.i;
import hf.u0;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.o1;
import le.f;
import org.jetbrains.annotations.NotNull;
import se.r0;
import tf.q;
import we.g0;
import we.o;
import we.p1;

public final class o0 extends t<w0, v0> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Fragment f27370n;

    public static final class a implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JsonObject f27371a;

        a(JsonObject jsonObject) {
            this.f27371a = jsonObject;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            i.j().g((Fragment) null, this.f27371a);
        }
    }

    public static final class b implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f27372a;

        b(f fVar) {
            this.f27372a = fVar;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            r0.y1(new n1(this.f27372a.c(), "internal.search"));
        }
    }

    public o0(@NotNull Fragment fragment, int i10) {
        super((List) null, j.CATEGORY_ID, i10, true, 1, (DefaultConstructorMarker) null);
        this.f27370n = fragment;
    }

    private final String N(m3 m3Var) {
        return p1.C(m3Var.c(2));
    }

    private final void O(View view, o3 o3Var) {
        view.setOnLongClickListener(new n0(o3Var, this));
    }

    /* access modifiers changed from: private */
    public static final boolean P(o3 o3Var, o0 o0Var, View view) {
        JsonObject I = u0.I("sn.casino.game.card");
        long x10 = o3Var.x();
        long v10 = o3Var.v();
        e1 f10 = o3Var.f();
        if (f10 != null) {
            String l10 = f1.l(x10, f10, 2, 1, (q) null, false, 48, (Object) null);
            String l11 = f1.l(v10, f10, 2, 1, (q) null, false, 48, (Object) null);
            I.addProperty("minBet", l10);
            I.addProperty("maxBet", l11);
        }
        I.addProperty(AppMeasurementSdk.ConditionalUserProperty.NAME, o3Var.o().k());
        I.addProperty("imageUrl", o0Var.N(o3Var.o()));
        I.addProperty(OTUXParamsKeys.OT_UX_DESCRIPTION, o3Var.g());
        I.addProperty("gameUUID", o3Var.E());
        I.addProperty("catId", o3Var.l());
        I.addProperty("isNew", Boolean.valueOf(o3Var.o().p("New")));
        I.addProperty("isHot", Boolean.valueOf(o3Var.o().p("Hot")));
        I.addProperty("isExclusive", Boolean.valueOf(o3Var.o().p("Exclusive")));
        I.addProperty("multiplier", Boolean.valueOf(o3Var.R()));
        I.addProperty("isHighRoller", Boolean.valueOf(o3Var.o().p("High Roller")));
        I.addProperty("isWithMarketingIcon", Boolean.valueOf(o3Var.o().p("o_Exclusive")));
        I.addProperty("isJackpotGame", Boolean.valueOf(o3Var.P()));
        I.addProperty("vId", (Number) Long.valueOf(o3Var.G()));
        I.addProperty("hasFreeSpins", Boolean.valueOf(o3Var.O()));
        I.addProperty("hasBonusRound", Boolean.valueOf(o3Var.L()));
        I.addProperty("lines", o3Var.u());
        I.addProperty("gameId", (Number) Long.valueOf(o3Var.G()));
        I.addProperty("hasWilds", Boolean.valueOf(o3Var.q()));
        I.addProperty("hasMultiplier", Boolean.valueOf(o3Var.p()));
        if (o3Var.r() != null) {
            I.addProperty("jackpotCurrency", String.valueOf(o3Var.r()));
        }
        I.addProperty("jackpotValue", (Number) Long.valueOf(o3Var.t()));
        if (g0.F()) {
            g3.f(o0Var.f27370n, Navigator.AnimationType.SYMMETRIC, new a(I));
            return false;
        }
        i.j().g((Fragment) null, I);
        return false;
    }

    /* access modifiers changed from: private */
    public static final void S(o0 o0Var, f fVar, View view) {
        g3.f(o0Var.f27370n, Navigator.AnimationType.SYMMETRIC, new b(fVar));
    }

    public int H(int i10) {
        return 1;
    }

    /* renamed from: Q */
    public void i(@NotNull v0 v0Var, int i10) {
        String str;
        f E = E(i10);
        String str2 = null;
        if (E != null) {
            str = E.a();
        } else {
            str = null;
        }
        if (E != null) {
            str2 = E.b();
        }
        String valueOf = String.valueOf(this.f27414j.get(str));
        TextView textView = v0Var.f30107d;
        if (textView != null) {
            textView.setText(str2);
        }
        TextView textView2 = v0Var.f30108e;
        if (textView2 != null) {
            textView2.setText(valueOf);
        }
    }

    /* renamed from: R */
    public void onBindViewHolder(@NotNull w0 w0Var, int i10) {
        int i11;
        f E;
        String str;
        boolean z10;
        TextView textView;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        int i20;
        int i21;
        int i22;
        w0 w0Var2 = w0Var;
        int i23 = i10;
        int itemViewType = getItemViewType(i23);
        View view = w0Var2.itemView;
        if (itemViewType == 1) {
            i11 = 0;
        } else {
            i11 = 4;
        }
        view.setVisibility(i11);
        if (itemViewType == 1 && (E = E(i23)) != null) {
            long D = E.c().D();
            String k10 = E.c().o().k();
            boolean R = E.c().R();
            boolean z12 = E.c().F;
            boolean p10 = E.c().o().p("o_Exclusive");
            boolean p11 = E.c().o().p("New");
            boolean p12 = E.c().o().p("Exclusive");
            boolean p13 = E.c().o().p("Hot");
            boolean p14 = E.c().o().p("High Roller");
            int r10 = E.c().o().r();
            e1 r11 = E.c().r();
            e1 f10 = E.c().f();
            if (f10 != null) {
                str = f10.toString();
            } else {
                str = null;
            }
            if (!E.c().P() || r11 == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            String valueOf = String.valueOf(r11);
            long t10 = E.c().t();
            boolean N = E.c().N();
            long x10 = E.c().x();
            long v10 = E.c().v();
            String u10 = E.c().u();
            String g10 = E.c().g();
            String c10 = E.c().o().c(1);
            we.o0.h(c10).r(we.o0.c(Long.valueOf(D))).l(w0Var2.f30158e, we.o0.e(c10));
            ImageView imageView = w0Var2.f30159f;
            if (imageView != null) {
                if (R) {
                    i22 = 0;
                } else {
                    i22 = 8;
                }
                imageView.setVisibility(i22);
            }
            ImageView imageView2 = w0Var2.f30160g;
            if (imageView2 != null) {
                if (z12) {
                    i21 = 0;
                } else {
                    i21 = 8;
                }
                imageView2.setVisibility(i21);
            }
            ImageView imageView3 = w0Var2.f30161h;
            if (imageView3 != null) {
                if (p10) {
                    i20 = 0;
                } else {
                    i20 = 8;
                }
                imageView3.setVisibility(i20);
            }
            TextView textView2 = w0Var2.f30162i;
            if (textView2 != null) {
                textView2.setText(k10);
            }
            String str2 = u10;
            o.b(w0Var2.f30163j, p11, p12, p13, p14, r10);
            TextView textView3 = w0Var2.f30164k;
            if (textView3 != null) {
                if (!N || !z10) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    i19 = 0;
                } else {
                    i19 = 8;
                }
                textView3.setVisibility(i19);
            }
            TextView textView4 = w0Var2.f30165l;
            if (textView4 != null) {
                if (N) {
                    i18 = 0;
                } else {
                    i18 = 8;
                }
                textView4.setVisibility(i18);
            }
            TextView textView5 = w0Var2.f30166m;
            if (textView5 != null) {
                if (N) {
                    i17 = 0;
                } else {
                    i17 = 8;
                }
                textView5.setVisibility(i17);
            }
            TextView textView6 = w0Var2.f30167n;
            if (textView6 != null) {
                if (N) {
                    i16 = 0;
                } else {
                    i16 = 8;
                }
                textView6.setVisibility(i16);
            }
            TextView textView7 = w0Var2.f30168o;
            if (textView7 != null) {
                if (N) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
                textView7.setVisibility(i15);
            }
            TextView textView8 = w0Var2.f30169p;
            if (textView8 != null) {
                if (!N || TextUtils.isEmpty(str2)) {
                    i14 = 4;
                } else {
                    i14 = 0;
                }
                textView8.setVisibility(i14);
            }
            TextView textView9 = w0Var2.f30170q;
            if (textView9 != null) {
                if (!N || TextUtils.isEmpty(str2)) {
                    i13 = 4;
                } else {
                    i13 = 0;
                }
                textView9.setVisibility(i13);
            }
            TextView textView10 = w0Var2.f30171r;
            if (textView10 != null) {
                if (!N) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                textView10.setVisibility(i12);
            }
            if (N) {
                if (z10 && (textView = w0Var2.f30164k) != null) {
                    e.a(textView, valueOf, t10, RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
                }
                e1 a10 = e1.Companion.a(str);
                String l10 = f1.l(x10, a10, 2, 0, (q) null, false, 56, (Object) null);
                String l11 = f1.l(v10, a10, 2, 0, (q) null, false, 56, (Object) null);
                TextView textView11 = w0Var2.f30166m;
                if (textView11 != null) {
                    textView11.setText(l10);
                }
                TextView textView12 = w0Var2.f30168o;
                if (textView12 != null) {
                    textView12.setText(l11);
                }
                TextView textView13 = w0Var2.f30170q;
                if (textView13 != null) {
                    textView13.setText(str2);
                }
            } else {
                TextView textView14 = w0Var2.f30171r;
                if (textView14 != null) {
                    textView14.setText(g10);
                }
            }
            if (MfRAMService.R1().Q6()) {
                O(w0Var2.itemView, E.c());
            }
            w0Var2.itemView.setOnClickListener(new m0(this, E));
            w0Var2.m(z12);
        }
    }

    @NotNull
    /* renamed from: T */
    public v0 h(@NotNull ViewGroup viewGroup) {
        return new v0(LayoutInflater.from(viewGroup.getContext()).inflate(o1.search_result_item_header, viewGroup, false));
    }

    @NotNull
    /* renamed from: U */
    public w0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return new w0(LayoutInflater.from(viewGroup.getContext()).inflate(o1.search_result_item, viewGroup, false));
    }

    public final void V(@NotNull LinkedList<f> linkedList) {
        K(linkedList);
        I();
        J();
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return F().size();
    }
}
