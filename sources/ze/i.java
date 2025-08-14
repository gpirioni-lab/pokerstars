package ze;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import cf.o;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.a0;
import org.jetbrains.annotations.NotNull;

public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f40865a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull o oVar, @NotNull JsonObject jsonObject, int i10) {
            oVar.m(jsonObject, i10);
        }

        public final void b(@NotNull o oVar, @NotNull a0 a0Var) {
            oVar.n(a0Var);
        }

        public final void c(@NotNull o oVar, @NotNull me.a aVar, int i10) {
            oVar.o(aVar, i10);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:119:0x037f, code lost:
            if (r9.equals("widget-navbar-challenges-button") == false) goto L_0x07be;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:259:0x07be, code lost:
            we.j.g(false, "Mf - missing uuid: " + r9);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:260:?, code lost:
            return new cf.v1(e(ld.o1.divider_line_cell_item, r11), r10);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:282:?, code lost:
            return new cf.v1(e(ld.o1.divider_line_cell_item, r11), r10);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:297:?, code lost:
            return new cf.f4(e(ld.o1.lobby_button_badge_cell_item, r11), r10, r12);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x0176, code lost:
            if (r9.equals("widget-navbar-sports-menu-button") == false) goto L_0x07be;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x0197, code lost:
            if (r9.equals("widget-lobby-cell-divider") == false) goto L_0x07be;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x0214, code lost:
            if (r9.equals("common-divider-widget") == false) goto L_0x07be;
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final cf.o d(@org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull android.view.ViewGroup r11, @org.jetbrains.annotations.NotNull androidx.fragment.app.Fragment r12) {
            /*
                r8 = this;
                int r0 = r9.hashCode()
                switch(r0) {
                    case -2126826238: goto L_0x07a9;
                    case -2016895564: goto L_0x0794;
                    case -1992383082: goto L_0x077f;
                    case -1972592828: goto L_0x076a;
                    case -1906470878: goto L_0x0754;
                    case -1836894246: goto L_0x073d;
                    case -1819330274: goto L_0x0726;
                    case -1814143800: goto L_0x070f;
                    case -1720409918: goto L_0x06f8;
                    case -1525069882: goto L_0x06da;
                    case -1517436115: goto L_0x06c3;
                    case -1514738006: goto L_0x06ac;
                    case -1508630014: goto L_0x0695;
                    case -1404260720: goto L_0x067e;
                    case -1383636464: goto L_0x0667;
                    case -1368428764: goto L_0x0650;
                    case -1220684497: goto L_0x0639;
                    case -1186308981: goto L_0x0622;
                    case -962496651: goto L_0x060b;
                    case -909505368: goto L_0x05f4;
                    case -829849038: goto L_0x05dd;
                    case -743062765: goto L_0x05c6;
                    case -731233761: goto L_0x05af;
                    case -730080151: goto L_0x0598;
                    case -718131874: goto L_0x0581;
                    case -717730827: goto L_0x056a;
                    case -707695048: goto L_0x0553;
                    case -701352127: goto L_0x053c;
                    case -685826858: goto L_0x0525;
                    case -685682638: goto L_0x050e;
                    case -634911077: goto L_0x04f7;
                    case -520032718: goto L_0x04e0;
                    case -480820864: goto L_0x04c9;
                    case -377798217: goto L_0x04b2;
                    case -364035206: goto L_0x049b;
                    case -297275252: goto L_0x0484;
                    case -228083789: goto L_0x046d;
                    case -215287414: goto L_0x0456;
                    case -176340808: goto L_0x043f;
                    case -166851989: goto L_0x0421;
                    case -151773913: goto L_0x040a;
                    case -47726698: goto L_0x03f3;
                    case 2115290: goto L_0x03d5;
                    case 40265729: goto L_0x03be;
                    case 205340599: goto L_0x03a7;
                    case 211358758: goto L_0x0390;
                    case 304061979: goto L_0x0379;
                    case 338014579: goto L_0x0362;
                    case 341041961: goto L_0x034b;
                    case 417117394: goto L_0x0334;
                    case 418916119: goto L_0x031d;
                    case 433714337: goto L_0x0306;
                    case 480468697: goto L_0x02ef;
                    case 501392387: goto L_0x02d8;
                    case 608274014: goto L_0x02c1;
                    case 634675976: goto L_0x02aa;
                    case 715749838: goto L_0x0293;
                    case 779005440: goto L_0x027c;
                    case 821015426: goto L_0x0265;
                    case 845491615: goto L_0x023c;
                    case 891146449: goto L_0x0225;
                    case 996656026: goto L_0x020e;
                    case 1080685297: goto L_0x01f7;
                    case 1157326475: goto L_0x01e0;
                    case 1235051461: goto L_0x01c9;
                    case 1308568367: goto L_0x01b2;
                    case 1310837167: goto L_0x019b;
                    case 1324628078: goto L_0x0191;
                    case 1336225292: goto L_0x017a;
                    case 1387264166: goto L_0x0170;
                    case 1397656490: goto L_0x0159;
                    case 1403581945: goto L_0x013b;
                    case 1657852095: goto L_0x0124;
                    case 1678932367: goto L_0x010d;
                    case 1736908074: goto L_0x00f6;
                    case 1741794344: goto L_0x00df;
                    case 1787931177: goto L_0x00c8;
                    case 1972316593: goto L_0x00b1;
                    case 1981963742: goto L_0x009a;
                    case 1982042985: goto L_0x0083;
                    case 2007003697: goto L_0x0065;
                    case 2087041959: goto L_0x004e;
                    case 2117375181: goto L_0x0037;
                    case 2119016672: goto L_0x0020;
                    case 2141815832: goto L_0x0009;
                    default: goto L_0x0007;
                }
            L_0x0007:
                goto L_0x07be
            L_0x0009:
                java.lang.String r12 = "widget-legal-footer"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0013
                goto L_0x07be
            L_0x0013:
                cf.w2 r9 = new cf.w2
                int r12 = ld.o1.legal_footer_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x0020:
                java.lang.String r12 = "lobby-push-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x002a
                goto L_0x07be
            L_0x002a:
                cf.x4 r9 = new cf.x4
                int r12 = ld.o1.lobby_push_cell_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x0037:
                java.lang.String r0 = "widget-r2d-password"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0041
                goto L_0x07be
            L_0x0041:
                cf.a7 r9 = new cf.a7
                int r0 = ld.o1.r2d_password_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x004e:
                java.lang.String r0 = "widget-navbar-cashier-text-view"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0058
                goto L_0x07be
            L_0x0058:
                cf.c4 r9 = new cf.c4
                int r0 = ld.o1.lobby_textview_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0065:
                java.lang.String r0 = "widget-navbar-text-view"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x006f
                goto L_0x07be
            L_0x006f:
                cf.u4 r9 = new cf.u4
                int r0 = ld.o1.lobby_textview_cell_item
                android.view.View r2 = r8.e(r0, r11)
                r5 = 0
                r6 = 8
                r7 = 0
                r1 = r9
                r3 = r10
                r4 = r12
                r1.<init>(r2, r3, r4, r5, r6, r7)
                goto L_0x07de
            L_0x0083:
                java.lang.String r0 = "widget-lobby-cell-list"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x008d
                goto L_0x07be
            L_0x008d:
                cf.h3 r9 = new cf.h3
                int r0 = ld.o1.lobby_icons_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x009a:
                java.lang.String r0 = "widget-lobby-cell-item"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x00a4
                goto L_0x07be
            L_0x00a4:
                cf.g3 r9 = new cf.g3
                int r0 = ld.o1.lobby_icons_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x00b1:
                java.lang.String r12 = "widget-lobby-outage"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x00bb
                goto L_0x07be
            L_0x00bb:
                cf.j3 r9 = new cf.j3
                int r12 = ld.o1.fragment_banner
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x00c8:
                java.lang.String r12 = "tournament-blinds-structure-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x00d2
                goto L_0x07be
            L_0x00d2:
                cf.a1 r9 = new cf.a1
                int r12 = ld.o1.poker_blinds_structure_widget
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x00df:
                java.lang.String r12 = "tournament-koprizes-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x00e9
                goto L_0x07be
            L_0x00e9:
                cf.c1 r9 = new cf.c1
                int r12 = ld.o1.poker_ko_prizes_widget
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x00f6:
                java.lang.String r0 = "widget-r2d-fiscal-code"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0100
                goto L_0x07be
            L_0x0100:
                cf.m6 r9 = new cf.m6
                int r0 = ld.o1.r2d_fiscal_code_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x010d:
                java.lang.String r0 = "widget-vertical-multi-swim-lane"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0117
                goto L_0x07be
            L_0x0117:
                cf.g0 r9 = new cf.g0
                int r0 = ld.o1.lobby_multi_swim_lane_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0124:
                java.lang.String r0 = "widget-r2d-postcode"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x012e
                goto L_0x07be
            L_0x012e:
                cf.g7 r9 = new cf.g7
                int r0 = ld.o1.r2d_address_postcode_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x013b:
                java.lang.String r0 = "widget-navbar-textview-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0145
                goto L_0x07be
            L_0x0145:
                cf.k4 r9 = new cf.k4
                int r0 = ld.o1.lobby_image_text_item
                android.view.View r2 = r8.e(r0, r11)
                r5 = 0
                r6 = 8
                r7 = 0
                r1 = r9
                r3 = r10
                r4 = r12
                r1.<init>(r2, r3, r4, r5, r6, r7)
                goto L_0x07de
            L_0x0159:
                java.lang.String r0 = "widget-navbar-login-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0163
                goto L_0x07be
            L_0x0163:
                cf.n4 r9 = new cf.n4
                int r0 = ld.o1.lobby_button_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0170:
                java.lang.String r0 = "widget-navbar-sports-menu-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0383
                goto L_0x07be
            L_0x017a:
                java.lang.String r12 = "tournament-prizes-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0184
                goto L_0x07be
            L_0x0184:
                cf.f1 r9 = new cf.f1
                int r12 = ld.o1.cell_prizes_grid
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x0191:
                java.lang.String r12 = "widget-lobby-cell-divider"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0218
                goto L_0x07be
            L_0x019b:
                java.lang.String r0 = "widget-lobby-cell-icons"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x01a5
                goto L_0x07be
            L_0x01a5:
                cf.z2 r9 = new cf.z2
                int r0 = ld.o1.lobby_icons_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x01b2:
                java.lang.String r0 = "stack-buttons-widget-mini"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x01bc
                goto L_0x07be
            L_0x01bc:
                cf.d8 r9 = new cf.d8
                int r0 = ld.o1.lobby_stack_buttons_mini_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x01c9:
                java.lang.String r12 = "blind-line-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x01d3
                goto L_0x07be
            L_0x01d3:
                cf.z0 r9 = new cf.z0
                int r12 = ld.o1.poker_blind_line_widget
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x01e0:
                java.lang.String r0 = "widget-lobby-image-call-to-action"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x01ea
                goto L_0x07be
            L_0x01ea:
                cf.q2 r9 = new cf.q2
                int r0 = ld.o1.lobby_image_call_to_action
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x01f7:
                java.lang.String r0 = "widget-r2d-challenge-questions"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0201
                goto L_0x07be
            L_0x0201:
                cf.r5 r9 = new cf.r5
                int r0 = ld.o1.r2d_challenge_questions_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x020e:
                java.lang.String r12 = "common-divider-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0218
                goto L_0x07be
            L_0x0218:
                cf.v1 r9 = new cf.v1
                int r12 = ld.o1.divider_line_cell_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x0225:
                java.lang.String r0 = "widget-r2d-sports-betting-limit"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x022f
                goto L_0x07be
            L_0x022f:
                cf.x7 r9 = new cf.x7
                int r0 = ld.o1.r2d_limit_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x023c:
                java.lang.String r0 = "widget-r2d-manual-address"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0246
                goto L_0x07be
            L_0x0246:
                tf.q$a r9 = tf.q.f39874p0
                tf.q r9 = r9.c()
                tf.m r0 = tf.m.f39858v0
                boolean r9 = kotlin.jvm.internal.Intrinsics.a(r9, r0)
                if (r9 == 0) goto L_0x0257
                int r9 = ld.o1.r2d_address_manual_item_fr
                goto L_0x0259
            L_0x0257:
                int r9 = ld.o1.r2d_address_manual_item
            L_0x0259:
                cf.x6 r0 = new cf.x6
                android.view.View r9 = r8.e(r9, r11)
                r0.<init>(r9, r10, r12)
                r9 = r0
                goto L_0x07de
            L_0x0265:
                java.lang.String r0 = "widget-r2d-address"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x026f
                goto L_0x07be
            L_0x026f:
                cf.d5 r9 = new cf.d5
                int r0 = ld.o1.r2d_address_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x027c:
                java.lang.String r12 = "widget-navbar-title-image-view"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0286
                goto L_0x07be
            L_0x0286:
                cf.q4 r9 = new cf.q4
                int r12 = ld.o1.lobby_title_image_cell_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x0293:
                java.lang.String r12 = "poker-attributed-label-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x029d
                goto L_0x07be
            L_0x029d:
                cf.k1 r9 = new cf.k1
                int r12 = ld.o1.text_cell_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x02aa:
                java.lang.String r0 = "widget-r2d-username"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x02b4
                goto L_0x07be
            L_0x02b4:
                cf.a8 r9 = new cf.a8
                int r0 = ld.o1.r2d_username_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x02c1:
                java.lang.String r0 = "widget-navbar-mystars-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x02cb
                goto L_0x07be
            L_0x02cb:
                cf.o4 r9 = new cf.o4
                int r0 = ld.o1.lobby_button_badge_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x02d8:
                java.lang.String r0 = "widget-navbar-tourn-tickets-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x02e2
                goto L_0x07be
            L_0x02e2:
                cf.r4 r9 = new cf.r4
                int r0 = ld.o1.lobby_button_badge_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x02ef:
                java.lang.String r0 = "widget-r2d-deposit-limits"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x02f9
                goto L_0x07be
            L_0x02f9:
                cf.i6 r9 = new cf.i6
                int r0 = ld.o1.r2d_deposit_limits_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0306:
                java.lang.String r0 = "widget-lobby-top-cell-web"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0310
                goto L_0x07be
            L_0x0310:
                cf.x2 r9 = new cf.x2
                int r0 = ld.o1.lobby_top_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x031d:
                java.lang.String r0 = "widget-r2d-full-name"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0327
                goto L_0x07be
            L_0x0327:
                cf.n6 r9 = new cf.n6
                int r0 = ld.o1.r2d_full_name_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0334:
                java.lang.String r12 = "widget-lobby-app-strategy-items"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x033e
                goto L_0x07be
            L_0x033e:
                cf.k r9 = new cf.k
                int r12 = ld.o1.lobby_push_cell_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x034b:
                java.lang.String r0 = "widget-lobby-cell-web"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0355
                goto L_0x07be
            L_0x0355:
                com.pokerstars.casinog.views.viewholders.WidgetLobbyWebHolder r9 = new com.pokerstars.casinog.views.viewholders.WidgetLobbyWebHolder
                int r0 = ld.o1.lobby_top_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0362:
                java.lang.String r0 = "widget-r2d-gender"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x036c
                goto L_0x07be
            L_0x036c:
                cf.q6 r9 = new cf.q6
                int r0 = ld.o1.r2d_gender_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0379:
                java.lang.String r0 = "widget-navbar-challenges-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0383
                goto L_0x07be
            L_0x0383:
                cf.f4 r9 = new cf.f4
                int r0 = ld.o1.lobby_button_badge_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0390:
                java.lang.String r0 = "widget-navbar-account-menu-button-view"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x039a
                goto L_0x07be
            L_0x039a:
                cf.b4 r9 = new cf.b4
                int r0 = ld.o1.lobby_button_badge_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x03a7:
                java.lang.String r0 = "widget-r2d-email-switch"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x03b1
                goto L_0x07be
            L_0x03b1:
                cf.k6 r9 = new cf.k6
                int r0 = ld.o1.r2d_email_switch_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x03be:
                java.lang.String r0 = "widget-r2d-place-of-birth"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x03c8
                goto L_0x07be
            L_0x03c8:
                cf.c7 r9 = new cf.c7
                int r0 = ld.o1.r2d_place_of_birth_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x03d5:
                java.lang.String r0 = "widget-badge"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x03df
                goto L_0x07be
            L_0x03df:
                cf.u4 r9 = new cf.u4
                int r0 = ld.o1.lobby_badge
                android.view.View r2 = r8.e(r0, r11)
                r5 = 0
                r6 = 8
                r7 = 0
                r1 = r9
                r3 = r10
                r4 = r12
                r1.<init>(r2, r3, r4, r5, r6, r7)
                goto L_0x07de
            L_0x03f3:
                java.lang.String r0 = "widget-r2d-proof-of-id"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x03fd
                goto L_0x07be
            L_0x03fd:
                cf.j7 r9 = new cf.j7
                int r0 = ld.o1.r2d_proof_of_id_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x040a:
                java.lang.String r0 = "tournament-prizepool-widget"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0414
                goto L_0x07be
            L_0x0414:
                cf.e1 r9 = new cf.e1
                int r0 = ld.o1.poker_prize_pool_widget
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0421:
                java.lang.String r0 = "widget-navbar-image-view"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x042b
                goto L_0x07be
            L_0x042b:
                cf.u4 r9 = new cf.u4
                int r0 = ld.o1.lobby_image_view_cell_item
                android.view.View r2 = r8.e(r0, r11)
                r5 = 0
                r6 = 8
                r7 = 0
                r1 = r9
                r3 = r10
                r4 = r12
                r1.<init>(r2, r3, r4, r5, r6, r7)
                goto L_0x07de
            L_0x043f:
                java.lang.String r0 = "widget-lobby-sotd-multi"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0449
                goto L_0x07be
            L_0x0449:
                cf.m3 r9 = new cf.m3
                int r0 = ld.o1.lobby_icons_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0456:
                java.lang.String r0 = "tournament-buyin-widget"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0460
                goto L_0x07be
            L_0x0460:
                cf.b1 r9 = new cf.b1
                int r0 = ld.o1.poker_buyin_widget
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x046d:
                java.lang.String r0 = "widget-lobby-cell-big-background-icons"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0477
                goto L_0x07be
            L_0x0477:
                cf.v r9 = new cf.v
                int r0 = ld.o1.lobby_icons_cell_big_background_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0484:
                java.lang.String r0 = "widget-lobby-sotd"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x048e
                goto L_0x07be
            L_0x048e:
                cf.l3 r9 = new cf.l3
                int r0 = ld.o1.lobby_spin_of_the_day_label_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x049b:
                java.lang.String r0 = "widget-navbar-live-chat-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x04a5
                goto L_0x07be
            L_0x04a5:
                cf.l4 r9 = new cf.l4
                int r0 = ld.o1.lobby_button_badge_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x04b2:
                java.lang.String r0 = "widget-r2d-automatic-withdrawal-limit"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x04bc
                goto L_0x07be
            L_0x04bc:
                cf.e5 r9 = new cf.e5
                int r0 = ld.o1.r2d_limit_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x04c9:
                java.lang.String r0 = "widget-r2d-poker-buy-in-limit"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x04d3
                goto L_0x07be
            L_0x04d3:
                cf.d7 r9 = new cf.d7
                int r0 = ld.o1.r2d_limit_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x04e0:
                java.lang.String r0 = "widget-r2d-legal-documents"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x04ea
                goto L_0x07be
            L_0x04ea:
                cf.s6 r9 = new cf.s6
                int r0 = ld.o1.text_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x04f7:
                java.lang.String r12 = "widget-lobby-image"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0501
                goto L_0x07be
            L_0x0501:
                cf.d3 r9 = new cf.d3
                int r12 = ld.o1.lobby_image_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x050e:
                java.lang.String r0 = "widget-custom-menu"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0518
                goto L_0x07be
            L_0x0518:
                cf.m2 r9 = new cf.m2
                int r0 = ld.o1.lobby_custom_menu_cell
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0525:
                java.lang.String r0 = "widget-r2d-responsible-gaming-rmf"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x052f
                goto L_0x07be
            L_0x052f:
                cf.r7 r9 = new cf.r7
                int r0 = ld.o1.r2d_responsible_gaming_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x053c:
                java.lang.String r0 = "widget-r2d-poker-time-limit"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0546
                goto L_0x07be
            L_0x0546:
                cf.e7 r9 = new cf.e7
                int r0 = ld.o1.r2d_limit_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0553:
                java.lang.String r0 = "widget-launcher-element"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x055d
                goto L_0x07be
            L_0x055d:
                cf.s2 r9 = new cf.s2
                int r0 = ld.o1.cell_launcher
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x056a:
                java.lang.String r0 = "stack-buttons-widget"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0574
                goto L_0x07be
            L_0x0574:
                cf.d8 r9 = new cf.d8
                int r0 = ld.o1.lobby_stack_buttons_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0581:
                java.lang.String r0 = "widget-lobby-must-go-jackpots"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x058b
                goto L_0x07be
            L_0x058b:
                cf.i3 r9 = new cf.i3
                int r0 = ld.o1.lobby_must_go_jackpot
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0598:
                java.lang.String r0 = "widget-r2d-responsible-gaming-deposit"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x05a2
                goto L_0x07be
            L_0x05a2:
                cf.n7 r9 = new cf.n7
                int r0 = ld.o1.r2d_responsible_gaming_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x05af:
                java.lang.String r0 = "widget-r2d-sms-validation"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x05b9
                goto L_0x07be
            L_0x05b9:
                cf.v7 r9 = new cf.v7
                int r0 = ld.o1.r2d_sms_validation_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x05c6:
                java.lang.String r0 = "widget-lobby-home-games"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x05d0
                goto L_0x07be
            L_0x05d0:
                cf.z2 r9 = new cf.z2
                int r0 = ld.o1.lobby_icons_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x05dd:
                java.lang.String r0 = "widget-r2d-citizenship"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x05e7
                goto L_0x07be
            L_0x05e7:
                cf.w5 r9 = new cf.w5
                int r0 = ld.o1.r2d_citizenship_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x05f4:
                java.lang.String r0 = "widget-r2d-deposit-limits-switch"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x05fe
                goto L_0x07be
            L_0x05fe:
                cf.d6 r9 = new cf.d6
                int r0 = ld.o1.r2d_deposit_limits_switch_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x060b:
                java.lang.String r0 = "common-push-widget"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0615
                goto L_0x07be
            L_0x0615:
                cf.j2 r9 = new cf.j2
                int r0 = ld.o1.push_cell_custom_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0622:
                java.lang.String r0 = "widget-r2d-birth-name"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x062c
                goto L_0x07be
            L_0x062c:
                cf.f5 r9 = new cf.f5
                int r0 = ld.o1.r2d_birth_name_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0639:
                java.lang.String r0 = "common-launcher-widget"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0643
                goto L_0x07be
            L_0x0643:
                cf.t2 r9 = new cf.t2
                int r0 = ld.o1.lobby_launcher_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0650:
                java.lang.String r0 = "widget-r2d-country"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x065a
                goto L_0x07be
            L_0x065a:
                cf.y5 r9 = new cf.y5
                int r0 = ld.o1.r2d_country_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0667:
                java.lang.String r0 = "widget-navbar-cashier-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0671
                goto L_0x07be
            L_0x0671:
                cf.c4 r9 = new cf.c4
                int r0 = ld.o1.lobby_button_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x067e:
                java.lang.String r0 = "widget-native-rsa-action"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0688
                goto L_0x07be
            L_0x0688:
                cf.a4 r9 = new cf.a4
                int r0 = ld.o1.fragment_native_action_rsa
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0695:
                java.lang.String r0 = "widget-r2d-label"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x069f
                goto L_0x07be
            L_0x069f:
                cf.r6 r9 = new cf.r6
                int r0 = ld.o1.text_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x06ac:
                java.lang.String r0 = "widget-r2d-email"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x06b6
                goto L_0x07be
            L_0x06b6:
                cf.l6 r9 = new cf.l6
                int r0 = ld.o1.r2d_email_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x06c3:
                java.lang.String r0 = "widget-r2d-bonus"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x06cd
                goto L_0x07be
            L_0x06cd:
                cf.m5 r9 = new cf.m5
                int r0 = ld.o1.r2d_bonus_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x06da:
                java.lang.String r0 = "widget-navbar-button"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x06e4
                goto L_0x07be
            L_0x06e4:
                cf.u4 r9 = new cf.u4
                int r0 = ld.o1.lobby_button_cell_item
                android.view.View r2 = r8.e(r0, r11)
                r5 = 0
                r6 = 8
                r7 = 0
                r1 = r9
                r3 = r10
                r4 = r12
                r1.<init>(r2, r3, r4, r5, r6, r7)
                goto L_0x07de
            L_0x06f8:
                java.lang.String r12 = "widget-left-right-switch"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0702
                goto L_0x07be
            L_0x0702:
                cf.v2 r9 = new cf.v2
                int r12 = ld.o1.switch_left_right_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x070f:
                java.lang.String r12 = "widget-poker-lobby-warning"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x0719
                goto L_0x07be
            L_0x0719:
                cf.e3 r9 = new cf.e3
                int r12 = ld.o1.info_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x0726:
                java.lang.String r0 = "casino-races-lobby-widget"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0730
                goto L_0x07be
            L_0x0730:
                cf.y2 r9 = new cf.y2
                int r0 = ld.o1.lobby_casino_races_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x073d:
                java.lang.String r0 = "widget-r2d-place-of-birth-picker"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0747
                goto L_0x07be
            L_0x0747:
                cf.b7 r9 = new cf.b7
                int r0 = ld.o1.r2d_birth_place_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0754:
                java.lang.String r0 = "widget-r2d-deposit-cashier"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x075d
                goto L_0x07be
            L_0x075d:
                cf.b6 r9 = new cf.b6
                int r0 = ld.o1.r2d_deposit_cashier_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x076a:
                java.lang.String r0 = "widget-navbar-title"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0773
                goto L_0x07be
            L_0x0773:
                cf.p4 r9 = new cf.p4
                int r0 = ld.o1.lobby_textview_cell_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x077f:
                java.lang.String r0 = "widget-r2d-date-of-birth"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x0788
                goto L_0x07be
            L_0x0788:
                cf.z5 r9 = new cf.z5
                int r0 = ld.o1.r2d_date_of_birth_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x0794:
                java.lang.String r0 = "widget-r2d-accept-terms"
                boolean r0 = r9.equals(r0)
                if (r0 != 0) goto L_0x079d
                goto L_0x07be
            L_0x079d:
                cf.b5 r9 = new cf.b5
                int r0 = ld.o1.r2d_accept_terms_item
                android.view.View r11 = r8.e(r0, r11)
                r9.<init>(r11, r10, r12)
                goto L_0x07de
            L_0x07a9:
                java.lang.String r12 = "prize-line-widget"
                boolean r12 = r9.equals(r12)
                if (r12 != 0) goto L_0x07b2
                goto L_0x07be
            L_0x07b2:
                cf.d1 r9 = new cf.d1
                int r12 = ld.o1.poker_prize_line_widget
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
                goto L_0x07de
            L_0x07be:
                r12 = 0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Mf - missing uuid: "
                r0.append(r1)
                r0.append(r9)
                java.lang.String r9 = r0.toString()
                we.j.g(r12, r9)
                cf.v1 r9 = new cf.v1
                int r12 = ld.o1.divider_line_cell_item
                android.view.View r11 = r8.e(r12, r11)
                r9.<init>(r11, r10)
            L_0x07de:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: ze.i.a.d(java.lang.String, java.lang.String, android.view.ViewGroup, androidx.fragment.app.Fragment):cf.o");
        }

        @NotNull
        public final View e(int i10, @NotNull ViewGroup viewGroup) {
            return LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false);
        }
    }

    public static final void a(@NotNull o oVar, @NotNull JsonObject jsonObject, int i10) {
        f40865a.a(oVar, jsonObject, i10);
    }

    public static final void b(@NotNull o oVar, @NotNull a0 a0Var) {
        f40865a.b(oVar, a0Var);
    }

    @NotNull
    public static final o c(@NotNull String str, @NotNull String str2, @NotNull ViewGroup viewGroup, @NotNull Fragment fragment) {
        return f40865a.d(str, str2, viewGroup, fragment);
    }
}
