package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.TableIconView;
import j3.a;
import ld.o1;

public final class z implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f20360a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f20361b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f20362c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f20363d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f20364e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f20365f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f20366g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f20367h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f20368i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f20369j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final FrameLayout f20370k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final RelativeLayout f20371l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RelativeLayout f20372m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TableIconView f20373n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f20374o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final View f20375p;

    private z(@NonNull RelativeLayout relativeLayout, @NonNull Button button, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull FrameLayout frameLayout, @NonNull RelativeLayout relativeLayout2, @NonNull RelativeLayout relativeLayout3, @NonNull TableIconView tableIconView, @NonNull TextView textView5, @NonNull View view) {
        this.f20360a = relativeLayout;
        this.f20361b = button;
        this.f20362c = linearLayout;
        this.f20363d = imageView;
        this.f20364e = textView;
        this.f20365f = textView2;
        this.f20366g = textView3;
        this.f20367h = textView4;
        this.f20368i = imageView2;
        this.f20369j = imageView3;
        this.f20370k = frameLayout;
        this.f20371l = relativeLayout2;
        this.f20372m = relativeLayout3;
        this.f20373n = tableIconView;
        this.f20374o = textView5;
        this.f20375p = view;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009f, code lost:
        r1 = ld.m1.vIndentDivider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.z a(@androidx.annotation.NonNull android.view.View r20) {
        /*
            r0 = r20
            int r1 = ld.m1.btnAction
            android.view.View r2 = j3.b.a(r0, r1)
            r5 = r2
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x00b1
            int r1 = ld.m1.F2
            android.view.View r2 = j3.b.a(r0, r1)
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            if (r6 == 0) goto L_0x00b1
            int r1 = ld.m1.gameBadge
            android.view.View r2 = j3.b.a(r0, r1)
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x00b1
            int r1 = ld.m1.gameInfo
            android.view.View r2 = j3.b.a(r0, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x00b1
            int r1 = ld.m1.gameName
            android.view.View r2 = j3.b.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x00b1
            int r1 = ld.m1.gameTitle
            android.view.View r2 = j3.b.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00b1
            int r1 = ld.m1.gameType
            android.view.View r2 = j3.b.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x00b1
            int r1 = ld.m1.ivAsset
            android.view.View r2 = j3.b.a(r0, r1)
            r12 = r2
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            if (r12 == 0) goto L_0x00b1
            int r1 = ld.m1.ivGameImage
            android.view.View r2 = j3.b.a(r0, r1)
            r13 = r2
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            if (r13 == 0) goto L_0x00b1
            int r1 = ld.m1.mainLayout
            android.view.View r2 = j3.b.a(r0, r1)
            r14 = r2
            android.widget.FrameLayout r14 = (android.widget.FrameLayout) r14
            if (r14 == 0) goto L_0x00b1
            int r1 = ld.m1.rlCardContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r15 = r2
            android.widget.RelativeLayout r15 = (android.widget.RelativeLayout) r15
            if (r15 == 0) goto L_0x00b1
            int r1 = ld.m1.rlImageTextContainer
            android.view.View r2 = j3.b.a(r0, r1)
            r16 = r2
            android.widget.RelativeLayout r16 = (android.widget.RelativeLayout) r16
            if (r16 == 0) goto L_0x00b1
            int r1 = ld.m1.tableIconView
            android.view.View r2 = j3.b.a(r0, r1)
            r17 = r2
            com.pokerstars.casinog.views.TableIconView r17 = (com.pokerstars.casinog.views.TableIconView) r17
            if (r17 == 0) goto L_0x00b1
            int r1 = ld.m1.tvTime
            android.view.View r2 = j3.b.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00b1
            int r1 = ld.m1.vIndentDivider
            android.view.View r19 = j3.b.a(r0, r1)
            if (r19 == 0) goto L_0x00b1
            ae.z r1 = new ae.z
            r3 = r1
            r4 = r0
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        L_0x00b1:
            android.content.res.Resources r0 = r20.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.z.a(android.view.View):ae.z");
    }

    @NonNull
    public static z c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.control_center_game_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public RelativeLayout b() {
        return this.f20360a;
    }
}
