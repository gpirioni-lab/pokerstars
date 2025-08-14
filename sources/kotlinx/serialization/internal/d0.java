package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.g;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016R\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lkotlinx/serialization/internal/d0;", "Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "", "index", "Lkotlinx/serialization/descriptors/f;", "g", "", "other", "", "equals", "", "toString", "hashCode", "Lkotlinx/serialization/descriptors/i;", "m", "Lkotlinx/serialization/descriptors/i;", "getKind", "()Lkotlinx/serialization/descriptors/i;", "kind", "", "n", "Lsk/m;", "q", "()[Lkotlinx/serialization/descriptors/f;", "elementDescriptors", "name", "elementsCount", "<init>", "(Ljava/lang/String;I)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class d0 extends PluginGeneratedSerialDescriptor {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final i f43484m = i.b.f43443a;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final m f43485n;

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lkotlinx/serialization/descriptors/f;", "b", "()[Lkotlinx/serialization/descriptors/f;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<f[]> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ int f43486l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f43487m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ d0 f43488n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(int i10, String str, d0 d0Var) {
            super(0);
            this.f43486l = i10;
            this.f43487m = str;
            this.f43488n = d0Var;
        }

        @NotNull
        /* renamed from: b */
        public final f[] invoke() {
            int i10 = this.f43486l;
            f[] fVarArr = new f[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fVarArr[i11] = h.d(this.f43487m + '.' + this.f43488n.e(i11), j.d.f43447a, new f[0], (Function1) null, 8, (Object) null);
            }
            return fVarArr;
        }
    }

    public d0(@NotNull String str, int i10) {
        super(str, (i0) null, i10, 2, (DefaultConstructorMarker) null);
        this.f43485n = o.a(new a(i10, str, this));
    }

    private final f[] q() {
        return (f[]) this.f43485n.getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (fVar.getKind() == i.b.f43443a && Intrinsics.a(h(), fVar.h()) && Intrinsics.a(o1.a(this), o1.a(fVar))) {
            return true;
        }
        return false;
    }

    @NotNull
    public f g(int i10) {
        return q()[i10];
    }

    @NotNull
    public i getKind() {
        return this.f43484m;
    }

    public int hashCode() {
        int i10;
        int hashCode = h().hashCode();
        int i11 = 1;
        for (String next : g.b(this)) {
            int i12 = i11 * 31;
            if (next != null) {
                i10 = next.hashCode();
            } else {
                i10 = 0;
            }
            i11 = i12 + i10;
        }
        return (hashCode * 31) + i11;
    }

    @NotNull
    public String toString() {
        Iterable<String> b10 = g.b(this);
        return z.r0(b10, ", ", h() + '(', ")", 0, (CharSequence) null, (Function1) null, 56, (Object) null);
    }
}
