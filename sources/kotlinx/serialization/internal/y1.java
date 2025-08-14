package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b/\u00100J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J\u0011\u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J\u0011\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0001J\u0011\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J\u0011\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J\u0013\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u001a\u0010\u0018\u001a\u00020\u00018\u0000X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b\u0014\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058VX\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00038\u0016X\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\r8VX\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\r8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010)¨\u00061"}, d2 = {"Lkotlinx/serialization/internal/y1;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/internal/n;", "", "index", "", "", "f", "g", "", "name", "c", "e", "", "i", "", "other", "equals", "toString", "hashCode", "a", "Lkotlinx/serialization/descriptors/f;", "j", "()Lkotlinx/serialization/descriptors/f;", "original", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "", "Ljava/util/Set;", "()Ljava/util/Set;", "serialNames", "getAnnotations", "()Ljava/util/List;", "annotations", "d", "()I", "elementsCount", "isInline", "()Z", "Lkotlinx/serialization/descriptors/i;", "getKind", "()Lkotlinx/serialization/descriptors/i;", "kind", "isNullable", "<init>", "(Lkotlinx/serialization/descriptors/f;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class y1 implements f, n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f43614a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f43615b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f43616c;

    public y1(@NotNull f fVar) {
        this.f43614a = fVar;
        this.f43615b = fVar.h() + '?';
        this.f43616c = o1.a(fVar);
    }

    @NotNull
    public Set<String> a() {
        return this.f43616c;
    }

    public boolean b() {
        return true;
    }

    public int c(@NotNull String str) {
        return this.f43614a.c(str);
    }

    public int d() {
        return this.f43614a.d();
    }

    @NotNull
    public String e(int i10) {
        return this.f43614a.e(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y1) && Intrinsics.a(this.f43614a, ((y1) obj).f43614a)) {
            return true;
        }
        return false;
    }

    @NotNull
    public List<Annotation> f(int i10) {
        return this.f43614a.f(i10);
    }

    @NotNull
    public f g(int i10) {
        return this.f43614a.g(i10);
    }

    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f43614a.getAnnotations();
    }

    @NotNull
    public i getKind() {
        return this.f43614a.getKind();
    }

    @NotNull
    public String h() {
        return this.f43615b;
    }

    public int hashCode() {
        return this.f43614a.hashCode() * 31;
    }

    public boolean i(int i10) {
        return this.f43614a.i(i10);
    }

    public boolean isInline() {
        return this.f43614a.isInline();
    }

    @NotNull
    public final f j() {
        return this.f43614a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43614a);
        sb2.append('?');
        return sb2.toString();
    }
}
