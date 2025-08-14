package we;

import androidx.recyclerview.widget.h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vf.f;

public final class u extends h.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<le.h> f28789a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<le.h> f28790b;

    public u(@NotNull List<le.h> list, @NotNull List<le.h> list2) {
        this.f28789a = list;
        this.f28790b = list2;
    }

    public boolean areContentsTheSame(int i10, int i11) {
        f a10 = this.f28789a.get(i10).a();
        f a11 = this.f28790b.get(i11).a();
        if (a10.U() == a11.U() && a10.b0() == a11.b0() && a10.d0() == a11.d0() && a10.V() == a11.V() && a10.W() == a11.W() && a10.X() == a11.X() && a10.Y() == a11.Y() && a10.Z() == a11.Z() && a10.a0() == a11.a0() && a10.c0() == a11.c0() && a10.y() == a11.y() && a10.J() == a11.J() && a10.j() == a11.j() && a10.S() == a11.S() && a10.O() == a11.O() && a10.a() == a11.a() && a10.t() == a11.t() && a10.b() == a11.b() && Intrinsics.a(a10.c(), a11.c()) && Intrinsics.a(a10.d(), a11.d()) && a10.e() == a11.e() && a10.v() == a11.v() && a10.x() == a11.x() && a10.B() == a11.B() && a10.g() == a11.g() && Intrinsics.a(a10.h(), a11.h())) {
            return true;
        }
        return false;
    }

    public boolean areItemsTheSame(int i10, int i11) {
        return Intrinsics.a(this.f28789a.get(i10).b(), this.f28790b.get(i11).b());
    }

    public int getNewListSize() {
        return this.f28790b.size();
    }

    public int getOldListSize() {
        return this.f28789a.size();
    }
}
