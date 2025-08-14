package we;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.z2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wf.j;
import ze.a0;

public final class k0 implements j {

    /* renamed from: a  reason: collision with root package name */
    private final View f28704a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ConstraintLayout f28705b;

    /* renamed from: c  reason: collision with root package name */
    private int f28706c;

    /* renamed from: d  reason: collision with root package name */
    private long f28707d;

    /* renamed from: e  reason: collision with root package name */
    private long f28708e;

    public k0(View view, @NotNull ConstraintLayout constraintLayout) {
        this.f28704a = view;
        this.f28705b = constraintLayout;
    }

    private final void c() {
        this.f28706c = 0;
        this.f28707d = 0;
        this.f28708e = 0;
    }

    private final void d() {
        a0 a0Var = new a0(this.f28705b.getContext(), (AttributeSet) null);
        a0Var.setId(View.generateViewId());
        a0Var.setLayoutParams(new ViewGroup.LayoutParams(0, -2));
        a0Var.a(z2.r("TXTMOB_The_character_you_entered_is_n_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        a0Var.setVisibility(8);
        this.f28705b.addView(a0Var);
        d dVar = new d();
        if (this.f28704a != null) {
            dVar.n(this.f28705b);
            dVar.r(a0Var.getId(), 3, this.f28704a.getId(), 3, 0);
            dVar.r(a0Var.getId(), 7, this.f28704a.getId(), 7, 0);
            dVar.r(a0Var.getId(), 4, this.f28704a.getId(), 4, 0);
            dVar.r(a0Var.getId(), 6, this.f28704a.getId(), 6, 0);
            dVar.i(this.f28705b);
        }
        i.f28681a.b(a0Var);
        a0Var.postDelayed(new j0(a0Var, this), j4.f31247a.s());
    }

    /* access modifiers changed from: private */
    public static final void e(a0 a0Var, k0 k0Var) {
        i.f28681a.c(a0Var);
        k0Var.f28705b.removeView(a0Var);
    }

    public void a(@NotNull String str, @NotNull String str2) {
        boolean z10;
        j4 j4Var = j4.f31247a;
        if (j4Var.R()) {
            boolean a10 = Intrinsics.a(str, str2);
            boolean z11 = true;
            if (!(!a10)) {
                c();
                return;
            }
            this.f28706c++;
            if (this.f28708e == 0) {
                this.f28708e = System.currentTimeMillis();
            }
            this.f28707d = this.f28708e;
            long currentTimeMillis = System.currentTimeMillis();
            this.f28708e = currentTimeMillis;
            if (currentTimeMillis - this.f28707d < j4Var.v()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (((long) this.f28706c) < j4Var.w()) {
                z11 = false;
            }
            if (z10 && z11) {
                d();
                c();
            }
            if (!z10) {
                c();
            }
        }
    }
}
