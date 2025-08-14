package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0015\u001a\u00020\u0001\u0012\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0001J\u0011\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0013\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00168\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\b8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00028\u0016X\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\f8VX\u0005¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\f8VX\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010%R\u0014\u0010*\u001a\u00020'8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lkotlinx/serialization/descriptors/c;", "Lkotlinx/serialization/descriptors/f;", "", "index", "", "", "f", "g", "", "name", "c", "e", "", "i", "", "other", "equals", "hashCode", "toString", "a", "Lkotlinx/serialization/descriptors/f;", "original", "Lkotlin/reflect/d;", "b", "Lkotlin/reflect/d;", "kClass", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "getAnnotations", "()Ljava/util/List;", "annotations", "d", "()I", "elementsCount", "isInline", "()Z", "isNullable", "Lkotlinx/serialization/descriptors/i;", "getKind", "()Lkotlinx/serialization/descriptors/i;", "kind", "<init>", "(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/d;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
final class c implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f43421a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final d<?> f43422b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f43423c;

    public c(@NotNull f fVar, @NotNull d<?> dVar) {
        this.f43421a = fVar;
        this.f43422b = dVar;
        this.f43423c = fVar.h() + '<' + dVar.n() + '>';
    }

    public boolean b() {
        return this.f43421a.b();
    }

    public int c(@NotNull String str) {
        return this.f43421a.c(str);
    }

    public int d() {
        return this.f43421a.d();
    }

    @NotNull
    public String e(int i10) {
        return this.f43421a.e(i10);
    }

    public boolean equals(Object obj) {
        c cVar;
        if (obj instanceof c) {
            cVar = (c) obj;
        } else {
            cVar = null;
        }
        if (cVar != null && Intrinsics.a(this.f43421a, cVar.f43421a) && Intrinsics.a(cVar.f43422b, this.f43422b)) {
            return true;
        }
        return false;
    }

    @NotNull
    public List<Annotation> f(int i10) {
        return this.f43421a.f(i10);
    }

    @NotNull
    public f g(int i10) {
        return this.f43421a.g(i10);
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f43421a.getAnnotations();
    }

    @NotNull
    public i getKind() {
        return this.f43421a.getKind();
    }

    @NotNull
    public String h() {
        return this.f43423c;
    }

    public int hashCode() {
        return (this.f43422b.hashCode() * 31) + h().hashCode();
    }

    public boolean i(int i10) {
        return this.f43421a.i(i10);
    }

    public boolean isInline() {
        return this.f43421a.isInline();
    }

    @NotNull
    public String toString() {
        return "ContextDescriptor(kClass: " + this.f43422b + ", original: " + this.f43421a + ')';
    }
}
