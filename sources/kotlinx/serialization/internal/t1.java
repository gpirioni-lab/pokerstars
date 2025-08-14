package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lkotlinx/serialization/internal/t1;", "Lkotlinx/serialization/internal/y0;", "", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "serialName", "Lkotlinx/serialization/descriptors/f;", "primitive", "<init>", "(Lkotlinx/serialization/descriptors/f;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class t1 extends y0 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f43591c;

    public t1(@NotNull f fVar) {
        super(fVar, (DefaultConstructorMarker) null);
        this.f43591c = fVar.h() + "Array";
    }

    @NotNull
    public String h() {
        return this.f43591c;
    }
}
