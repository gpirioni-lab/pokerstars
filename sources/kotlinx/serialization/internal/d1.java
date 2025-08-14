package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B!\b\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u0001\u0012\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\"\u001a\u00020\u00028\u0016XD¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0014\u0010&\u001a\u00020#8VX\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\u0001\u0002)*¨\u0006+"}, d2 = {"Lkotlinx/serialization/internal/d1;", "Lkotlinx/serialization/descriptors/f;", "", "index", "", "e", "name", "c", "", "i", "", "", "f", "g", "", "other", "equals", "hashCode", "toString", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "b", "Lkotlinx/serialization/descriptors/f;", "getKeyDescriptor", "()Lkotlinx/serialization/descriptors/f;", "keyDescriptor", "getValueDescriptor", "valueDescriptor", "d", "I", "()I", "elementsCount", "Lkotlinx/serialization/descriptors/i;", "getKind", "()Lkotlinx/serialization/descriptors/i;", "kind", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/f;Lkotlinx/serialization/descriptors/f;)V", "Lkotlinx/serialization/internal/j0;", "Lkotlinx/serialization/internal/u0;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class d1 implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f43489a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f43490b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f43491c;

    /* renamed from: d  reason: collision with root package name */
    private final int f43492d;

    private d1(String str, f fVar, f fVar2) {
        this.f43489a = str;
        this.f43490b = fVar;
        this.f43491c = fVar2;
        this.f43492d = 2;
    }

    public /* synthetic */ d1(String str, f fVar, f fVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fVar, fVar2);
    }

    public boolean b() {
        return f.a.c(this);
    }

    public int c(@NotNull String str) {
        Integer q10 = q.q(str);
        if (q10 != null) {
            return q10.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    public int d() {
        return this.f43492d;
    }

    @NotNull
    public String e(int i10) {
        return String.valueOf(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        if (Intrinsics.a(h(), d1Var.h()) && Intrinsics.a(this.f43490b, d1Var.f43490b) && Intrinsics.a(this.f43491c, d1Var.f43491c)) {
            return true;
        }
        return false;
    }

    @NotNull
    public List<Annotation> f(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return r.j();
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + h() + " expects only non-negative indices").toString());
    }

    @NotNull
    public f g(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i11 = i10 % 2;
            if (i11 == 0) {
                return this.f43490b;
            }
            if (i11 == 1) {
                return this.f43491c;
            }
            throw new IllegalStateException("Unreached".toString());
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + h() + " expects only non-negative indices").toString());
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        return f.a.a(this);
    }

    @NotNull
    public i getKind() {
        return j.c.f43446a;
    }

    @NotNull
    public String h() {
        return this.f43489a;
    }

    public int hashCode() {
        return (((h().hashCode() * 31) + this.f43490b.hashCode()) * 31) + this.f43491c.hashCode();
    }

    public boolean i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + h() + " expects only non-negative indices").toString());
    }

    public boolean isInline() {
        return f.a.b(this);
    }

    @NotNull
    public String toString() {
        return h() + '(' + this.f43490b + ", " + this.f43491c + ')';
    }
}
