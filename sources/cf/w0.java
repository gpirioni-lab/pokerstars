package cf;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import org.jetbrains.annotations.NotNull;

public final class w0 extends RecyclerView.f0 {

    /* renamed from: d  reason: collision with root package name */
    public CardView f30157d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f30158e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f30159f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f30160g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f30161h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f30162i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public TextView[] f30163j;

    /* renamed from: k  reason: collision with root package name */
    public TextView f30164k;

    /* renamed from: l  reason: collision with root package name */
    public TextView f30165l;

    /* renamed from: m  reason: collision with root package name */
    public TextView f30166m;

    /* renamed from: n  reason: collision with root package name */
    public TextView f30167n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f30168o;

    /* renamed from: p  reason: collision with root package name */
    public TextView f30169p;

    /* renamed from: q  reason: collision with root package name */
    public TextView f30170q;

    /* renamed from: r  reason: collision with root package name */
    public TextView f30171r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f30172s;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: android.widget.TextView[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public w0(@org.jetbrains.annotations.NotNull android.view.View r12) {
        /*
            r11 = this;
            r11.<init>(r12)
            int r0 = ld.m1.search_result_main
            android.view.View r0 = r12.findViewById(r0)
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            r11.f30157d = r0
            int r0 = ld.m1.search_result_image
            android.view.View r0 = r12.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r11.f30158e = r0
            int r0 = ld.m1.search_result_multiplayer_icon
            android.view.View r0 = r12.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r11.f30159f = r0
            int r0 = ld.m1.freeSpinsIcon
            android.view.View r0 = r12.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r11.f30160g = r0
            int r0 = ld.m1.marketingIcon
            android.view.View r0 = r12.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r11.f30161h = r0
            int r0 = ld.m1.search_result_name
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30162i = r0
            r0 = 2
            android.widget.TextView[] r0 = new android.widget.TextView[r0]
            int r1 = ld.m1.search_result_tag_1
            android.view.View r1 = r12.findViewById(r1)
            r2 = 0
            r0[r2] = r1
            int r1 = ld.m1.search_result_tag_2
            android.view.View r1 = r12.findViewById(r1)
            r2 = 1
            r0[r2] = r1
            r11.f30163j = r0
            int r0 = ld.m1.search_result_jackpot
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30164k = r0
            int r0 = ld.m1.search_result_min_bet_label
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30165l = r0
            int r0 = ld.m1.search_result_min_bet_value
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30166m = r0
            int r0 = ld.m1.search_result_max_bet_label
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30167n = r0
            int r0 = ld.m1.search_result_max_bet_value
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30168o = r0
            int r0 = ld.m1.search_result_lines_label
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30169p = r0
            int r0 = ld.m1.search_result_lines_value
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30170q = r0
            int r0 = ld.m1.search_result_description
            android.view.View r0 = r12.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r11.f30171r = r0
            java.lang.String r1 = "TXTCLI_Min"
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 62
            r8 = 0
            java.lang.String r0 = com.pokerstars.mf.z2.r(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " "
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "TXTCLI_Max"
            r7 = 0
            r8 = 62
            r9 = 0
            java.lang.String r2 = com.pokerstars.mf.z2.r(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r0)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "TXTMOB_Lines"
            r8 = 0
            r9 = 62
            r10 = 0
            java.lang.String r3 = com.pokerstars.mf.z2.r(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            android.widget.TextView r3 = r11.f30165l
            if (r3 != 0) goto L_0x00fc
            goto L_0x00ff
        L_0x00fc:
            r3.setText(r1)
        L_0x00ff:
            android.widget.TextView r1 = r11.f30167n
            if (r1 != 0) goto L_0x0104
            goto L_0x0107
        L_0x0104:
            r1.setText(r2)
        L_0x0107:
            android.widget.TextView r1 = r11.f30169p
            if (r1 != 0) goto L_0x010c
            goto L_0x010f
        L_0x010c:
            r1.setText(r0)
        L_0x010f:
            com.pokerstars.mf.y7 r0 = com.pokerstars.mf.y7.e()
            java.lang.String r1 = "search-result-item-style"
            com.google.gson.JsonElement r0 = r0.h(r1)
            com.google.gson.JsonObject r0 = com.pokerstars.mf.w1.L(r0)
            com.pokerstars.casinog.views.d.K(r12, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.w0.<init>(android.view.View):void");
    }

    public final void m(boolean z10) {
        String str;
        if (this.f30172s != z10) {
            this.f30172s = z10;
            y7 e10 = y7.e();
            if (z10) {
                str = "search-result-item-freespins-style";
            } else {
                str = "search-result-item-style";
            }
            d.K(this.itemView, w1.L(e10.h(str)));
        }
    }
}
