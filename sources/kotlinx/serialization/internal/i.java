package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lkotlinx/serialization/internal/i;", "Lwn/c;", "", "Lyn/f;", "encoder", "value", "", "b", "Lyn/e;", "decoder", "a", "(Lyn/e;)Ljava/lang/Boolean;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class i implements c<Boolean> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i f43529a = new i();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f43530b = new v1("kotlin.Boolean", e.a.f43426a);

    private i() {
    }

    @NotNull
    /* renamed from: a */
    public Boolean deserialize(@NotNull yn.e eVar) {
        return Boolean.valueOf(eVar.x());
    }

    public void b(@NotNull yn.f fVar, boolean z10) {
        fVar.r(z10);
    }

    @NotNull
    public f getDescriptor() {
        return f43530b;
    }

    public /* bridge */ /* synthetic */ void serialize(yn.f fVar, Object obj) {
        b(fVar, ((Boolean) obj).booleanValue());
    }
}
