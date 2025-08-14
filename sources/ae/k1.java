package ae;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.EditTextAnimatedHint;
import j3.a;
import ld.o1;

public final class k1 implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f19758a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f19759b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f19760c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f19761d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f19762e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f19763f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EditTextAnimatedHint f19764g;

    private k1(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull View view, @NonNull View view2, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull EditTextAnimatedHint editTextAnimatedHint) {
        this.f19758a = linearLayout;
        this.f19759b = button;
        this.f19760c = view;
        this.f19761d = view2;
        this.f19762e = linearLayout2;
        this.f19763f = textView;
        this.f19764g = editTextAnimatedHint;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = ld.m1.dividerBottom;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        r0 = ld.m1.dividerTop;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ae.k1 a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = ld.m1.actionBtn
            android.view.View r1 = j3.b.a(r10, r0)
            r4 = r1
            android.widget.Button r4 = (android.widget.Button) r4
            if (r4 == 0) goto L_0x003c
            int r0 = ld.m1.dividerBottom
            android.view.View r5 = j3.b.a(r10, r0)
            if (r5 == 0) goto L_0x003c
            int r0 = ld.m1.dividerTop
            android.view.View r6 = j3.b.a(r10, r0)
            if (r6 == 0) goto L_0x003c
            r7 = r10
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            int r0 = ld.m1.mainLbl
            android.view.View r1 = j3.b.a(r10, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x003c
            int r0 = ld.m1.textField
            android.view.View r1 = j3.b.a(r10, r0)
            r9 = r1
            com.pokerstars.casinog.views.EditTextAnimatedHint r9 = (com.pokerstars.casinog.views.EditTextAnimatedHint) r9
            if (r9 == 0) goto L_0x003c
            ae.k1 r10 = new ae.k1
            r2 = r10
            r3 = r7
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r10
        L_0x003c:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.k1.a(android.view.View):ae.k1");
    }

    @NonNull
    public static k1 c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(o1.fragment_mf_revalidation_sms, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public LinearLayout b() {
        return this.f19758a;
    }
}
