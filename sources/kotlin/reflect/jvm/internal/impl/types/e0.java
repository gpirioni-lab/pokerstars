package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.h;

public final class e0 extends m1 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f1[] f42983c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final j1[] f42984d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f42985e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(f1[] f1VarArr, j1[] j1VarArr, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f1VarArr, j1VarArr, (i10 & 4) != 0 ? false : z10);
    }

    public boolean b() {
        return this.f42985e;
    }

    public j1 e(@NotNull g0 g0Var) {
        f1 f1Var;
        h n10 = g0Var.K0().n();
        if (n10 instanceof f1) {
            f1Var = (f1) n10;
        } else {
            f1Var = null;
        }
        if (f1Var == null) {
            return null;
        }
        int index = f1Var.getIndex();
        f1[] f1VarArr = this.f42983c;
        if (index >= f1VarArr.length || !Intrinsics.a(f1VarArr[index].i(), f1Var.i())) {
            return null;
        }
        return this.f42984d[index];
    }

    public boolean f() {
        return this.f42984d.length == 0;
    }

    @NotNull
    public final j1[] i() {
        return this.f42984d;
    }

    @NotNull
    public final f1[] j() {
        return this.f42983c;
    }

    public e0(@NotNull f1[] f1VarArr, @NotNull j1[] j1VarArr, boolean z10) {
        this.f42983c = f1VarArr;
        this.f42984d = j1VarArr;
        this.f42985e = z10;
        int length = f1VarArr.length;
        int length2 = j1VarArr.length;
    }

    public e0(@NotNull List<? extends f1> list, @NotNull List<? extends j1> list2) {
        this((f1[]) list.toArray(new f1[0]), (j1[]) list2.toArray(new j1[0]), false, 4, (DefaultConstructorMarker) null);
    }
}
