package pd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.r5;
import com.pokerstars.casinog.views.TableIconView;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.GameManager;
import java.util.ArrayList;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import vf.e0;
import vf.f0;
import vf.k0;
import vf.t;
import vf.v;
import we.i2;
import we.o0;

public final class a extends RecyclerView.h<c> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<vf.b> f27673f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Enum<C0415a> f27674g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final e f27675h;

    /* renamed from: pd.a$a  reason: collision with other inner class name */
    public enum C0415a {
        GameButtonTable,
        GameButtonLobby,
        GameButtonControlCenter
    }

    public static final class b extends c {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final e f27676i;

        /* renamed from: j  reason: collision with root package name */
        private final TextView f27677j;

        /* renamed from: k  reason: collision with root package name */
        private final TextView f27678k;

        /* renamed from: l  reason: collision with root package name */
        private final TextView f27679l;

        /* renamed from: m  reason: collision with root package name */
        private final Button f27680m;

        /* renamed from: n  reason: collision with root package name */
        private final View f27681n;

        /* renamed from: o  reason: collision with root package name */
        private final ImageView f27682o;

        public b(@NotNull View view, @NotNull e eVar) {
            super(view, (e) null);
            this.f27676i = eVar;
            this.f27677j = (TextView) view.findViewById(m1.gameName);
            this.f27678k = (TextView) view.findViewById(m1.gameInfo);
            this.f27679l = (TextView) view.findViewById(m1.gameType);
            this.f27680m = (Button) view.findViewById(m1.btnAction);
            this.f27681n = view.findViewById(m1.vIndentDivider);
            this.f27682o = (ImageView) view.findViewById(m1.ivGameImage);
        }

        /* access modifiers changed from: private */
        public static final void A(b bVar, View view) {
            bVar.f27676i.a(bVar.getAbsoluteAdapterPosition());
        }

        /* access modifiers changed from: private */
        public static final void B(b bVar, View view) {
            bVar.f27676i.a(bVar.getAbsoluteAdapterPosition());
        }

        /* access modifiers changed from: private */
        public static final void C(vf.b bVar, View view) {
            String d10;
            r5.b bVar2;
            sd.c cVar = sd.c.f28159a;
            cVar.q(WebComponentsConstants.LEAVE);
            cVar.C("sn.prompt.leave-table-prompt");
            sd.a.h("sn.prompt.leave-table-prompt");
            if (bVar.w()) {
                GameManager.closeGame(Long.parseLong(bVar.f()), false);
            } else if (bVar.t()) {
                k0.l(3, (String) null, 2, (Object) null);
            } else {
                com.pokerstars.mf.m1 g10 = bVar.g();
                if (g10 != null && (d10 = g10.d()) != null && (bVar2 = r5.f24401f0.d().get(d10)) != null) {
                    bVar2.E(true);
                }
            }
        }

        /* access modifiers changed from: private */
        public static final void D(b bVar, View view) {
            bVar.f27676i.a(bVar.getAbsoluteAdapterPosition());
        }

        /* access modifiers changed from: private */
        public static final void y(b bVar, View view) {
            bVar.f27676i.a(bVar.getAbsoluteAdapterPosition());
        }

        /* access modifiers changed from: private */
        public static final void z(b bVar, View view) {
            bVar.f27676i.a(bVar.getAbsoluteAdapterPosition());
        }

        public void m(@NotNull vf.b bVar, int i10) {
            boolean z10;
            CharSequence charSequence;
            CharSequence charSequence2;
            String str;
            String str2;
            int i11;
            vf.b bVar2 = bVar;
            ViewGroup n10 = n();
            if (n10 != null) {
                n10.setSelected(bVar.x());
            }
            int i12 = 0;
            if (bVar.x() || !bVar.q()) {
                z10 = false;
            } else {
                z10 = true;
            }
            ViewGroup n11 = n();
            if (n11 != null) {
                n11.setActivated(z10);
            }
            ImageView q10 = q();
            if (q10 != null) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                q10.setVisibility(i11);
            }
            boolean w10 = bVar.w();
            TableIconView r10 = r();
            if (r10 != null) {
                if (w10) {
                    r10.setVisibility(0);
                    r10.setOnClickListener(new b(this));
                    r10.b(bVar2, false);
                } else {
                    r10.setVisibility(8);
                }
            }
            CharSequence a10 = bVar.a();
            ImageView imageView = this.f27682o;
            CharSequence charSequence3 = null;
            if (imageView != null) {
                if (bVar.w()) {
                    String z11 = w1.z(w1.L(y7.e().h(t.f40507a.g(new v(GameManager.getGameItem(Long.parseLong(bVar.f())), true), 1.0f))), "img");
                    if (z11 == null) {
                        z11 = "";
                    }
                    o0.j(imageView, z11, 0, 4, (Object) null);
                } else {
                    o0.j(this.f27682o, bVar2.m(false), 0, 4, (Object) null);
                }
                imageView.setOnClickListener(new c(this));
            }
            if (bVar.w()) {
                GameItem gameItem = GameManager.getGameItem(Long.parseLong(bVar.f()));
                if (gameItem.getIsPlayMoney()) {
                    str2 = e1.PLAY.getCode();
                } else {
                    str2 = gameItem.getCurrency();
                }
                if (e0.B(gameItem.getType())) {
                    charSequence = gameItem.getGameTypeName();
                    charSequence2 = f0.f40194a.s(gameItem, str2, w1.u(o(), "stakes"));
                } else {
                    JsonObject u10 = w1.u(o(), "buyin");
                    f0 f0Var = f0.f40194a;
                    CharSequence f10 = f0.f(f0Var, gameItem.getType(), gameItem.getMinBuyIn(), gameItem.getMaxBuyIn(), gameItem.getAmountOnHead(), gameItem.getRake(), str2, gameItem.getFppBuyIn(), gameItem.getTicketNames(), gameItem.getTournVariantFlags(), u10, 0, 1024, (Object) null);
                    if (e0.F(gameItem.getType())) {
                        charSequence3 = f0Var.h(gameItem.getMinPlayers(), gameItem.getMaxPlayers(), false, w1.u(o(), "players"));
                    }
                    charSequence2 = charSequence3;
                    charSequence = f10;
                }
            } else {
                com.pokerstars.mf.m1 g10 = bVar.g();
                if (g10 != null) {
                    str = g10.h();
                } else {
                    str = null;
                }
                charSequence = a10;
                a10 = str;
                charSequence2 = null;
            }
            View view = this.f27681n;
            if (view != null) {
                if (i10 - 1 == getAbsoluteAdapterPosition()) {
                    i12 = 8;
                }
                view.setVisibility(i12);
            }
            Button button = this.f27680m;
            if (button != null) {
                button.setText(z2.r("TXTCLI_Leave", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            Button button2 = this.f27680m;
            if (button2 != null) {
                button2.setOnClickListener(new d(bVar2));
            }
            TextView textView = this.f27678k;
            if (textView != null) {
                textView.setOnClickListener(new e(this));
            }
            TextView textView2 = this.f27677j;
            if (textView2 != null) {
                textView2.setOnClickListener(new f(this));
            }
            TextView textView3 = this.f27679l;
            if (textView3 != null) {
                textView3.setOnClickListener(new g(this));
            }
            i2 i2Var = i2.f28687a;
            i2Var.r(this.f27679l, a10);
            i2Var.r(this.f27677j, charSequence);
            i2Var.r(this.f27678k, charSequence2);
        }

        @NotNull
        public String p() {
            return "control_center_game_button_style";
        }
    }

    public static class c extends RecyclerView.f0 implements View.OnClickListener {

        /* renamed from: d  reason: collision with root package name */
        private final e f27683d;

        /* renamed from: e  reason: collision with root package name */
        private final ViewGroup f27684e;

        /* renamed from: f  reason: collision with root package name */
        private final TableIconView f27685f;

        /* renamed from: g  reason: collision with root package name */
        private final ImageView f27686g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final JsonObject f27687h;

        public c(@NotNull View view, e eVar) {
            super(view);
            this.f27683d = eVar;
            this.f27684e = (ViewGroup) view.findViewById(m1.mainLayout);
            this.f27685f = (TableIconView) view.findViewById(m1.tableIconView);
            this.f27686g = (ImageView) view.findViewById(m1.gameBadge);
            view.setOnClickListener(this);
            JsonObject L = w1.L(y7.e().h(p()));
            this.f27687h = L;
            com.pokerstars.casinog.views.d.K(view, L);
        }

        public void m(@NotNull vf.b bVar, int i10) {
            boolean z10;
            int i11;
            ViewGroup viewGroup = this.f27684e;
            if (viewGroup != null) {
                viewGroup.setSelected(bVar.x());
            }
            if (bVar.x() || !bVar.q()) {
                z10 = false;
            } else {
                z10 = true;
            }
            ViewGroup viewGroup2 = this.f27684e;
            if (viewGroup2 != null) {
                viewGroup2.setActivated(z10);
            }
            ImageView imageView = this.f27686g;
            if (imageView != null) {
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                imageView.setVisibility(i11);
            }
            TableIconView tableIconView = this.f27685f;
            if (tableIconView != null) {
                tableIconView.b(bVar, false);
            }
        }

        public final ViewGroup n() {
            return this.f27684e;
        }

        @NotNull
        public final JsonObject o() {
            return this.f27687h;
        }

        public void onClick(@NotNull View view) {
            e eVar = this.f27683d;
            if (eVar != null && getAbsoluteAdapterPosition() >= 0) {
                eVar.a(getAbsoluteAdapterPosition());
            }
        }

        @NotNull
        public String p() {
            return "game_root_game_button_style";
        }

        public final ImageView q() {
            return this.f27686g;
        }

        public final TableIconView r() {
            return this.f27685f;
        }
    }

    public static final class d extends c {

        /* renamed from: i  reason: collision with root package name */
        private final TextView f27688i;

        /* renamed from: j  reason: collision with root package name */
        private final TextView f27689j;

        /* renamed from: k  reason: collision with root package name */
        private final TextView f27690k;

        /* renamed from: l  reason: collision with root package name */
        private final TextView f27691l;

        public d(@NotNull View view, @NotNull e eVar) {
            super(view, eVar);
            this.f27688i = (TextView) view.findViewById(m1.gameTitle);
            this.f27689j = (TextView) view.findViewById(m1.gameType);
            this.f27690k = (TextView) view.findViewById(m1.gameName);
            this.f27691l = (TextView) view.findViewById(m1.gameInfo);
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0078  */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x007d  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x00b6  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x0154  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void m(@org.jetbrains.annotations.NotNull vf.b r27, int r28) {
            /*
                r26 = this;
                r0 = r26
                android.view.ViewGroup r1 = r26.n()
                if (r1 != 0) goto L_0x0009
                goto L_0x0010
            L_0x0009:
                boolean r2 = r27.q()
                r1.setSelected(r2)
            L_0x0010:
                boolean r1 = r27.w()
                r2 = 3
                r3 = 8
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0071
                r1 = 11
                com.pokerstars.mppoker.PKRGameType[] r1 = new com.pokerstars.mppoker.PKRGameType[r1]
                com.pokerstars.mppoker.PKRGameType r6 = com.pokerstars.mppoker.PKRGameType.PKRG_NL5Omaha
                r1[r4] = r6
                com.pokerstars.mppoker.PKRGameType r6 = com.pokerstars.mppoker.PKRGameType.PKRG_PL5Omaha
                r1[r5] = r6
                r6 = 2
                com.pokerstars.mppoker.PKRGameType r7 = com.pokerstars.mppoker.PKRGameType.PKRG_NL5OmahaHL
                r1[r6] = r7
                com.pokerstars.mppoker.PKRGameType r6 = com.pokerstars.mppoker.PKRGameType.PKRG_PL5OmahaHL
                r1[r2] = r6
                r6 = 4
                com.pokerstars.mppoker.PKRGameType r7 = com.pokerstars.mppoker.PKRGameType.PKRG_Limit5OmahaHL
                r1[r6] = r7
                r6 = 5
                com.pokerstars.mppoker.PKRGameType r7 = com.pokerstars.mppoker.PKRGameType.PKRG_NLCourchevel
                r1[r6] = r7
                r6 = 6
                com.pokerstars.mppoker.PKRGameType r7 = com.pokerstars.mppoker.PKRGameType.PKRG_PLCourchevel
                r1[r6] = r7
                r6 = 7
                com.pokerstars.mppoker.PKRGameType r7 = com.pokerstars.mppoker.PKRGameType.PKRG_NLCourchevelHL
                r1[r6] = r7
                com.pokerstars.mppoker.PKRGameType r6 = com.pokerstars.mppoker.PKRGameType.PKRG_PLCourchevelHL
                r1[r3] = r6
                r6 = 9
                com.pokerstars.mppoker.PKRGameType r7 = com.pokerstars.mppoker.PKRGameType.PKRG_LimitCourchevelHL
                r1[r6] = r7
                r6 = 10
                com.pokerstars.mppoker.PKRGameType r7 = com.pokerstars.mppoker.PKRGameType.PKRG_PL6Omaha
                r1[r6] = r7
                java.util.Set r1 = kotlin.collections.t0.i(r1)
                java.lang.String r6 = r27.f()
                long r6 = java.lang.Long.parseLong(r6)
                com.pokerstars.mppoker.GameItem r6 = com.pokerstars.mppoker.GameManager.getGameItem(r6)
                com.pokerstars.mppoker.PKRGameType r6 = r6.getGameType()
                boolean r1 = r1.contains(r6)
                if (r1 != 0) goto L_0x006f
                goto L_0x0071
            L_0x006f:
                r1 = 0
                goto L_0x0072
            L_0x0071:
                r1 = 1
            L_0x0072:
                com.pokerstars.casinog.views.TableIconView r6 = r26.r()
                if (r6 != 0) goto L_0x007d
                r7 = r27
            L_0x007a:
                r1 = r28
                goto L_0x0094
            L_0x007d:
                if (r1 == 0) goto L_0x008c
                com.pokerstars.casinog.views.TableIconView r1 = r26.r()
                r7 = r27
                if (r1 == 0) goto L_0x008a
                r1.b(r7, r5)
            L_0x008a:
                r1 = 0
                goto L_0x0090
            L_0x008c:
                r7 = r27
                r1 = 8
            L_0x0090:
                r6.setVisibility(r1)
                goto L_0x007a
            L_0x0094:
                if (r1 >= r2) goto L_0x009d
                boolean r1 = r27.w()
                if (r1 == 0) goto L_0x009d
                goto L_0x009e
            L_0x009d:
                r5 = 0
            L_0x009e:
                android.widget.ImageView r1 = r26.q()
                if (r1 != 0) goto L_0x00a5
                goto L_0x00af
            L_0x00a5:
                boolean r2 = r27.q()
                if (r2 == 0) goto L_0x00ac
                r3 = 0
            L_0x00ac:
                r1.setVisibility(r3)
            L_0x00af:
                java.lang.String r1 = r27.a()
                r2 = 0
                if (r5 == 0) goto L_0x0154
                java.lang.String r3 = r27.f()
                long r3 = java.lang.Long.parseLong(r3)
                com.pokerstars.mppoker.GameItem r3 = com.pokerstars.mppoker.GameManager.getGameItem(r3)
                boolean r4 = r3.getIsPlayMoney()
                if (r4 == 0) goto L_0x00cf
                com.pokerstars.mf.e1 r4 = com.pokerstars.mf.e1.PLAY
                java.lang.String r4 = r4.getCode()
                goto L_0x00d3
            L_0x00cf:
                java.lang.String r4 = r3.getCurrency()
            L_0x00d3:
                r15 = r4
                com.pokerstars.mppoker.PKRGameItemType r4 = r3.getType()
                boolean r4 = vf.e0.B(r4)
                if (r4 == 0) goto L_0x00f3
                java.lang.String r4 = r3.getGameTypeName()
                com.google.gson.JsonObject r5 = r26.o()
                java.lang.String r6 = "stakes"
                com.google.gson.JsonObject r5 = com.pokerstars.mf.w1.u(r5, r6)
                vf.f0 r6 = vf.f0.f40194a
                java.lang.CharSequence r3 = r6.s(r3, r15, r5)
                goto L_0x014e
            L_0x00f3:
                com.google.gson.JsonObject r4 = r26.o()
                java.lang.String r5 = "buyin"
                com.google.gson.JsonObject r21 = com.pokerstars.mf.w1.u(r4, r5)
                vf.f0 r4 = vf.f0.f40194a
                r5 = r4
                com.pokerstars.mppoker.PKRGameItemType r6 = r3.getType()
                long r7 = r3.getMinBuyIn()
                long r9 = r3.getMaxBuyIn()
                long r11 = r3.getAmountOnHead()
                long r13 = r3.getRake()
                long r16 = r3.getFppBuyIn()
                com.pokerstars.mppoker.VectorString r18 = r3.getTicketNames()
                long r19 = r3.getTournVariantFlags()
                r22 = 0
                r23 = 1024(0x400, float:1.435E-42)
                r24 = 0
                java.lang.CharSequence r11 = vf.f0.f(r5, r6, r7, r9, r11, r13, r15, r16, r18, r19, r21, r22, r23, r24)
                com.pokerstars.mppoker.PKRGameItemType r5 = r3.getType()
                boolean r5 = vf.e0.F(r5)
                if (r5 == 0) goto L_0x014c
                com.google.gson.JsonObject r5 = r26.o()
                java.lang.String r6 = "players"
                com.google.gson.JsonObject r10 = com.pokerstars.mf.w1.u(r5, r6)
                long r5 = r3.getMinPlayers()
                long r7 = r3.getMaxPlayers()
                r9 = 0
                java.lang.CharSequence r3 = r4.h(r5, r7, r9, r10)
                goto L_0x014d
            L_0x014c:
                r3 = r2
            L_0x014d:
                r4 = r11
            L_0x014e:
                r25 = r2
                r2 = r1
                r1 = r25
                goto L_0x0156
            L_0x0154:
                r3 = r2
                r4 = r3
            L_0x0156:
                we.i2 r5 = we.i2.f28687a
                android.widget.TextView r6 = r0.f27688i
                r5.r(r6, r1)
                android.widget.TextView r1 = r0.f27689j
                r5.r(r1, r2)
                android.widget.TextView r1 = r0.f27690k
                r5.r(r1, r4)
                android.widget.TextView r1 = r0.f27691l
                r5.r(r1, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: pd.a.d.m(vf.b, int):void");
        }

        @NotNull
        public String p() {
            return "lobby_game_button_style";
        }
    }

    public interface e {
        void a(int i10);
    }

    public a(@NotNull ArrayList<vf.b> arrayList, @NotNull Enum<C0415a> enumR, @NotNull e eVar) {
        this.f27673f = arrayList;
        this.f27674g = enumR;
        this.f27675h = eVar;
    }

    private final int E(Enum<C0415a> enumR) {
        if (enumR == C0415a.GameButtonTable) {
            return o1.game_button_table;
        }
        if (enumR == C0415a.GameButtonLobby) {
            return o1.game_button_lobby;
        }
        return o1.control_center_game_item;
    }

    private final c F(Enum<C0415a> enumR, View view, e eVar) {
        if (enumR == C0415a.GameButtonTable) {
            return new c(view, eVar);
        }
        if (enumR == C0415a.GameButtonLobby) {
            return new d(view, eVar);
        }
        return new b(view, eVar);
    }

    /* renamed from: G */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        cVar.m(this.f27673f.get(i10), this.f27673f.size());
    }

    @NotNull
    /* renamed from: H */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        return F(this.f27674g, LayoutInflater.from(viewGroup.getContext()).inflate(E(this.f27674g), viewGroup, false), this.f27675h);
    }

    public int getItemCount() {
        return this.f27673f.size();
    }
}
