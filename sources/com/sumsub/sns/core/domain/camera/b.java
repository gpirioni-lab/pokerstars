package com.sumsub.sns.core.domain.camera;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0014\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/domain/camera/b;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "F", "d", "()F", "current", "b", "f", "min", "c", "e", "max", "<init>", "(FFF)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final float f34516a;

    /* renamed from: b  reason: collision with root package name */
    private final float f34517b;

    /* renamed from: c  reason: collision with root package name */
    private final float f34518c;

    public b() {
        this(0.0f, 0.0f, 0.0f, 7, (DefaultConstructorMarker) null);
    }

    public b(float f10, float f11, float f12) {
        this.f34516a = f10;
        this.f34517b = f11;
        this.f34518c = f12;
    }

    public final float d() {
        return this.f34516a;
    }

    public final float e() {
        return this.f34518c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(Float.valueOf(this.f34516a), Float.valueOf(bVar.f34516a)) && Intrinsics.a(Float.valueOf(this.f34517b), Float.valueOf(bVar.f34517b)) && Intrinsics.a(Float.valueOf(this.f34518c), Float.valueOf(bVar.f34518c));
    }

    public final float f() {
        return this.f34517b;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f34516a) * 31) + Float.floatToIntBits(this.f34517b)) * 31) + Float.floatToIntBits(this.f34518c);
    }

    @NotNull
    public String toString() {
        return "Exposure(current=" + this.f34516a + ", min=" + this.f34517b + ", max=" + this.f34518c + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(float f10, float f11, float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11, (i10 & 4) != 0 ? 0.0f : f12);
    }
}
