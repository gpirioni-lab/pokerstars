package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import j3.a;
import ld.o1;

public final class h2 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f19606a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f19607b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g4 f19608c;

    private h2(@NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull g4 g4Var) {
        this.f19606a = constraintLayout;
        this.f19607b = frameLayout;
        this.f19608c = g4Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = ld.m1.pse_switch;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.h2 a(@androidx.annotation.NonNull android.view.View r3) {
        /*
            int r0 = ld.m1.base_pse_container
            android.view.View r1 = j3.b.a(r3, r0)
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            if (r1 == 0) goto L_0x001e
            int r0 = ld.m1.pse_switch
            android.view.View r2 = j3.b.a(r3, r0)
            if (r2 == 0) goto L_0x001e
            ae.g4 r0 = ae.g4.a(r2)
            ae.h2 r2 = new ae.h2
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2.<init>(r3, r1, r0)
            return r2
        L_0x001e:
            android.content.res.Resources r3 = r3.getResources()
            java.lang.String r3 = r3.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.h2.a(android.view.View):ae.h2");
    }

    @NonNull
    public static h2 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_sports_switch_lobby, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.f19606a;
    }
}
