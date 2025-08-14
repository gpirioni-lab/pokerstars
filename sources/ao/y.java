package ao;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.c0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0000@BX\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0018"}, d2 = {"Lao/y;", "", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "index", "", "e", "", "c", "(I)V", "d", "()I", "Lkotlinx/serialization/internal/c0;", "a", "Lkotlinx/serialization/internal/c0;", "origin", "<set-?>", "b", "Z", "()Z", "isUnmarkedNull", "<init>", "(Lkotlinx/serialization/descriptors/f;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class y {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c0 f41262a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f41263b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class a extends p implements Function2<f, Integer, Boolean> {
        a(Object obj) {
            super(2, obj, y.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return j((f) obj, ((Number) obj2).intValue());
        }

        @NotNull
        public final Boolean j(@NotNull f fVar, int i10) {
            return Boolean.valueOf(((y) this.receiver).e(fVar, i10));
        }
    }

    public y(@NotNull f fVar) {
        this.f41262a = new c0(fVar, new a(this));
    }

    /* access modifiers changed from: private */
    public final boolean e(f fVar, int i10) {
        boolean z10 = !fVar.i(i10) && fVar.g(i10).b();
        this.f41263b = z10;
        return z10;
    }

    public final boolean b() {
        return this.f41263b;
    }

    public final void c(int i10) {
        this.f41262a.a(i10);
    }

    public final int d() {
        return this.f41262a.d();
    }
}
