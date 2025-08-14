package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pokerstars.casinog.views.ExoPlayerView;
import j3.a;
import ld.o1;

public final class j2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19701a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19702b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f19703c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ExoPlayerView f19704d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f19705e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final View f19706f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ExoPlayerView f19707g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RelativeLayout f19708h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f19709i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f19710j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ProgressBar f19711k;

    private j2(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ExoPlayerView exoPlayerView, @NonNull RelativeLayout relativeLayout, @NonNull View view, @NonNull ExoPlayerView exoPlayerView2, @NonNull RelativeLayout relativeLayout2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2, @NonNull ProgressBar progressBar) {
        this.f19701a = constraintLayout;
        this.f19702b = imageView;
        this.f19703c = textView;
        this.f19704d = exoPlayerView;
        this.f19705e = relativeLayout;
        this.f19706f = view;
        this.f19707g = exoPlayerView2;
        this.f19708h = relativeLayout2;
        this.f19709i = constraintLayout2;
        this.f19710j = textView2;
        this.f19711k = progressBar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = ld.m1.centerVideoShield;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.j2 a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = ld.m1.app_image
            android.view.View r1 = j3.b.a(r14, r0)
            r4 = r1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            if (r4 == 0) goto L_0x0075
            int r0 = ld.m1.appVersion
            android.view.View r1 = j3.b.a(r14, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0075
            int r0 = ld.m1.centerVideo
            android.view.View r1 = j3.b.a(r14, r0)
            r6 = r1
            com.pokerstars.casinog.views.ExoPlayerView r6 = (com.pokerstars.casinog.views.ExoPlayerView) r6
            if (r6 == 0) goto L_0x0075
            int r0 = ld.m1.centerVideoLayout
            android.view.View r1 = j3.b.a(r14, r0)
            r7 = r1
            android.widget.RelativeLayout r7 = (android.widget.RelativeLayout) r7
            if (r7 == 0) goto L_0x0075
            int r0 = ld.m1.centerVideoShield
            android.view.View r8 = j3.b.a(r14, r0)
            if (r8 == 0) goto L_0x0075
            int r0 = ld.m1.fullscreenVideo
            android.view.View r1 = j3.b.a(r14, r0)
            r9 = r1
            com.pokerstars.casinog.views.ExoPlayerView r9 = (com.pokerstars.casinog.views.ExoPlayerView) r9
            if (r9 == 0) goto L_0x0075
            int r0 = ld.m1.fullscreenVideoLayout
            android.view.View r1 = j3.b.a(r14, r0)
            r10 = r1
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            if (r10 == 0) goto L_0x0075
            int r0 = ld.m1.loadingLayout
            android.view.View r1 = j3.b.a(r14, r0)
            r11 = r1
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            if (r11 == 0) goto L_0x0075
            int r0 = ld.m1.main_reconnecting_msg
            android.view.View r1 = j3.b.a(r14, r0)
            r12 = r1
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x0075
            int r0 = ld.m1.progress
            android.view.View r1 = j3.b.a(r14, r0)
            r13 = r1
            android.widget.ProgressBar r13 = (android.widget.ProgressBar) r13
            if (r13 == 0) goto L_0x0075
            ae.j2 r0 = new ae.j2
            r3 = r14
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x0075:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.j2.a(android.view.View):ae.j2");
    }

    @NonNull
    public static j2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_toplevel, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19701a;
    }
}
