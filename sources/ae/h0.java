package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import ld.o1;

public final class h0 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19592a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f19593b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f19594c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f19595d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final FrameLayout f19596e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final View f19597f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f19598g;

    private h0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView2, @NonNull FrameLayout frameLayout, @NonNull View view, @NonNull TextView textView) {
        this.f19592a = constraintLayout;
        this.f19593b = imageView;
        this.f19594c = constraintLayout2;
        this.f19595d = imageView2;
        this.f19596e = frameLayout;
        this.f19597f = view;
        this.f19598g = textView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        r0 = ld.m1.logoContainer;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.h0 a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = ld.m1.appLogo
            android.view.View r1 = j3.b.a(r10, r0)
            r4 = r1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            if (r4 == 0) goto L_0x003f
            r5 = r10
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            int r0 = ld.m1.f26676y2
            android.view.View r1 = j3.b.a(r10, r0)
            r6 = r1
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L_0x003f
            int r0 = ld.m1.elementContainer
            android.view.View r1 = j3.b.a(r10, r0)
            r7 = r1
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            if (r7 == 0) goto L_0x003f
            int r0 = ld.m1.logoContainer
            android.view.View r8 = j3.b.a(r10, r0)
            if (r8 == 0) goto L_0x003f
            int r0 = ld.m1.textVersion
            android.view.View r1 = j3.b.a(r10, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x003f
            ae.h0 r10 = new ae.h0
            r2 = r10
            r3 = r5
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r10
        L_0x003f:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.h0.a(android.view.View):ae.h0");
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_authentication, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19592a;
    }
}
