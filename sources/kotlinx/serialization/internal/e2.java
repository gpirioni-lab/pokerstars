package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\u000f\u001a\u00020\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/internal/e2;", "Lwn/c;", "", "Lyn/f;", "encoder", "value", "", "b", "Lyn/e;", "decoder", "a", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class e2 implements c<String> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e2 f43502a = new e2();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f43503b = new v1("kotlin.String", e.i.f43434a);

    private e2() {
    }

    @NotNull
    /* renamed from: a */
    public String deserialize(@NotNull yn.e eVar) {
        return eVar.A();
    }

    /* renamed from: b */
    public void serialize(@NotNull yn.f fVar, @NotNull String str) {
        fVar.G(str);
    }

    @NotNull
    public f getDescriptor() {
        return f43503b;
    }
}
