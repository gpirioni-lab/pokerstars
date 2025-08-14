package ze;

import android.view.View;
import androidx.fragment.app.Fragment;
import cf.s;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.u7;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.i;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.s0;
import ld.f0;
import le.a0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.h;

public final class m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m f40873a = new m();

    private m() {
    }

    /* access modifiers changed from: private */
    public static final void e(a0 a0Var, String str, Fragment fragment, View view) {
        String d10 = a0Var.d();
        if (d10 != null) {
            boolean z10 = false;
            if (r.B(d10, z2.r("TXTCLI_Remove_from_All", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true)) {
                String r10 = z2.r("TXTCLI_By_removing_your_player_accoun_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                String r11 = z2.r("TXTCLI_You_will_not_be_eligible_for_p_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                String r12 = z2.r("TXTCLI_Are_you_sure_you_want_to_be_re_ELL_3", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                s0 s0Var = s0.f39155a;
                String format = String.format("%s %s%n%n%s", Arrays.copyOf(new Object[]{r10, r11, r12}, 3));
                ArrayList arrayList = new ArrayList();
                z2 z2Var = z2.f31909a;
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2Var.b(), mpsrvConstants.PYRBEButtonNameCancel, (Runnable) null));
                arrayList.add(new MessageBoxFragment.AlertScreenButton(z2Var.k(), mpsrvConstants.PYRBEButtonNameOk, new k(a0Var, fragment)));
                h.j(format, (Fragment) null, true, (Runnable) null, arrayList, 0, (String) null, 104, (Object) null);
                return;
            }
            c.f28159a.q(str);
            if (k1.DYNAMIC_TAB_BAR.on() && (fragment instanceof u7)) {
                z10 = u7.s2((u7) fragment, (Integer) null, a0Var, false, 5, (Object) null);
            }
            if (!z10) {
                f40873a.h(a0Var, fragment);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f(a0 a0Var, Fragment fragment) {
        f40873a.h(a0Var, fragment);
    }

    private final void h(a0 a0Var, Fragment fragment) {
        if (!a0Var.w()) {
            a0Var.y(true);
            f0.A0().r0();
            JsonObject n10 = a0Var.n();
            if (n10 != null) {
                n10.addProperty("title", a0Var.d());
            }
            if (n10 != null) {
                i.j().g(fragment, n10);
            }
            f0.M.postDelayed(new l(a0Var), 625);
        }
    }

    /* access modifiers changed from: private */
    public static final void i(a0 a0Var) {
        a0Var.y(false);
    }

    public final void d(@NotNull s sVar, @NotNull a0 a0Var, Fragment fragment) {
        sVar.itemView.setOnClickListener((View.OnClickListener) null);
        sVar.o(a0Var, fragment);
        sVar.n(fragment);
        JsonObject n10 = a0Var.n();
        if (n10 != null) {
            String z10 = w1.z(n10, "d");
            if (z10 == null && (z10 = w1.z(n10, "uuid")) == null) {
                z10 = "";
            }
            if (!sVar.itemView.hasOnClickListeners()) {
                sVar.itemView.setOnClickListener(new j(a0Var, z10, fragment));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0048, code lost:
        if (r5.equals("widget-cell-divider-line") == false) goto L_0x0226;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0138, code lost:
        if (r5.equals("section-separator") == false) goto L_0x0226;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        return new cf.s1(r0.inflate(ld.o1.divider_line_cell_item, r6, false));
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final cf.s g(java.lang.String r5, @org.jetbrains.annotations.NotNull android.view.ViewGroup r6) {
        /*
            r4 = this;
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 0
            if (r5 == 0) goto L_0x0226
            int r2 = r5.hashCode()
            switch(r2) {
                case -2132603792: goto L_0x0211;
                case -1639555002: goto L_0x01fc;
                case -1557037635: goto L_0x01e7;
                case -1332425738: goto L_0x01d2;
                case -1279051670: goto L_0x01bc;
                case -1273859436: goto L_0x01a5;
                case -1232569566: goto L_0x018e;
                case -1221859192: goto L_0x0177;
                case -1221587876: goto L_0x0160;
                case -1221483921: goto L_0x0149;
                case -814765571: goto L_0x0132;
                case -388228180: goto L_0x011b;
                case -285237399: goto L_0x0104;
                case -104312027: goto L_0x00ed;
                case -37253594: goto L_0x00d6;
                case 8934546: goto L_0x00bf;
                case 470239525: goto L_0x00a8;
                case 816404083: goto L_0x0091;
                case 1132765414: goto L_0x007a;
                case 1230036139: goto L_0x0063;
                case 1286013047: goto L_0x004c;
                case 1460715882: goto L_0x0042;
                case 2019371492: goto L_0x002b;
                case 2074540771: goto L_0x0014;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0226
        L_0x0014:
            java.lang.String r2 = "widget-mystars-cell"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x001e
            goto L_0x0226
        L_0x001e:
            cf.v3 r5 = new cf.v3
            int r2 = ld.o1.cell_my_stars
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x002b:
            java.lang.String r2 = "switch-centered-widget"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0035
            goto L_0x0226
        L_0x0035:
            cf.f2 r5 = new cf.f2
            int r2 = ld.o1.switch_left_right_with_icons_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0042:
            java.lang.String r2 = "widget-cell-divider-line"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x013c
            goto L_0x0226
        L_0x004c:
            java.lang.String r2 = "widget-account-balances-cell-top"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0056
            goto L_0x0226
        L_0x0056:
            cf.q1 r5 = new cf.q1
            int r2 = ld.o1.account_balances_top_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0063:
            java.lang.String r2 = "widget-cell-multiline"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x006d
            goto L_0x0226
        L_0x006d:
            cf.q3 r5 = new cf.q3
            int r2 = ld.o1.multiline_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x007a:
            java.lang.String r2 = "wizard-widget"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0084
            goto L_0x0226
        L_0x0084:
            cf.e8 r5 = new cf.e8
            int r2 = ld.o1.search_wizard_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0091:
            java.lang.String r2 = "widget-account-cell-top"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x009b
            goto L_0x0226
        L_0x009b:
            cf.j1 r5 = new cf.j1
            int r2 = ld.o1.account_top_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x00a8:
            java.lang.String r2 = "widget-cell-personal-cta-multiline"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x00b2
            goto L_0x0226
        L_0x00b2:
            cf.p3 r5 = new cf.p3
            int r2 = ld.o1.personal_multiline_cta_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x00bf:
            java.lang.String r2 = "widget-image"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x00c9
            goto L_0x0226
        L_0x00c9:
            cf.o2 r5 = new cf.o2
            int r2 = ld.o1.image_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x00d6:
            java.lang.String r2 = "widget-badge-item"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x00e0
            goto L_0x0226
        L_0x00e0:
            cf.l1 r5 = new cf.l1
            int r2 = ld.o1.cell_badge_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x00ed:
            java.lang.String r2 = "widget-cell-checked"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x00f7
            goto L_0x0226
        L_0x00f7:
            cf.r1 r5 = new cf.r1
            int r2 = ld.o1.checked_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0104:
            java.lang.String r2 = "pkr-wizard-label-widget"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x010e
            goto L_0x0226
        L_0x010e:
            cf.f8 r5 = new cf.f8
            int r2 = ld.o1.search_wizard_title_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x011b:
            java.lang.String r2 = "widget-mystars"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0125
            goto L_0x0226
        L_0x0125:
            cf.x3 r5 = new cf.x3
            int r2 = ld.o1.mystars_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0132:
            java.lang.String r2 = "section-separator"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x013c
            goto L_0x0226
        L_0x013c:
            cf.s1 r5 = new cf.s1
            int r2 = ld.o1.divider_line_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0149:
            java.lang.String r2 = "widget-cell-text"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0153
            goto L_0x0226
        L_0x0153:
            cf.g2 r5 = new cf.g2
            int r2 = ld.o1.text_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0160:
            java.lang.String r2 = "widget-cell-push"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x016a
            goto L_0x0226
        L_0x016a:
            cf.x1 r5 = new cf.x1
            int r2 = ld.o1.push_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0177:
            java.lang.String r2 = "widget-cell-grid"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0181
            goto L_0x0226
        L_0x0181:
            cf.u1 r5 = new cf.u1
            int r2 = ld.o1.cell_grid
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x018e:
            java.lang.String r2 = "widget-cell-personal-multiline"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0198
            goto L_0x0226
        L_0x0198:
            cf.w4 r5 = new cf.w4
            int r2 = ld.o1.personal_multiline_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x01a5:
            java.lang.String r2 = "widget-cell-push-timer"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x01af
            goto L_0x0226
        L_0x01af:
            cf.z1 r5 = new cf.z1
            int r2 = ld.o1.push_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x01bc:
            java.lang.String r2 = "widget-cell-push-nudge"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x01c5
            goto L_0x0226
        L_0x01c5:
            cf.y1 r5 = new cf.y1
            int r2 = ld.o1.push_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x01d2:
            java.lang.String r2 = "widget-cell-switch"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x01db
            goto L_0x0226
        L_0x01db:
            cf.c2 r5 = new cf.c2
            int r2 = ld.o1.switch_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x01e7:
            java.lang.String r2 = "widget-loyalty"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x01f0
            goto L_0x0226
        L_0x01f0:
            cf.o3 r5 = new cf.o3
            int r2 = ld.o1.loyalty_lobby_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x01fc:
            java.lang.String r2 = "widget-cell-partner"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x0205
            goto L_0x0226
        L_0x0205:
            cf.w1 r5 = new cf.w1
            int r2 = ld.o1.cell_partner
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0211:
            java.lang.String r2 = "widget-mystars-category-cell"
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L_0x021a
            goto L_0x0226
        L_0x021a:
            cf.u3 r5 = new cf.u3
            int r2 = ld.o1.cell_my_stars_category
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
            goto L_0x0245
        L_0x0226:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Mf - missing uuid: "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            we.j.g(r1, r5)
            cf.x1 r5 = new cf.x1
            int r2 = ld.o1.push_cell_item
            android.view.View r6 = r0.inflate(r2, r6, r1)
            r5.<init>(r6)
        L_0x0245:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.m.g(java.lang.String, android.view.ViewGroup):cf.s");
    }
}
