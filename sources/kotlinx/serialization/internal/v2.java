package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.e;
import yn.f;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J \u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lkotlinx/serialization/internal/v2;", "Lwn/c;", "", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "b", "(Lyn/f;Lkotlin/Unit;)V", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class v2 implements c<Unit> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final v2 f43600b = new v2();

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ j1<Unit> f43601a = new j1<>("kotlin.Unit", Unit.f39065a);

    private v2() {
    }

    public void a(@NotNull e eVar) {
        this.f43601a.deserialize(eVar);
    }

    /* renamed from: b */
    public void serialize(@NotNull f fVar, @NotNull Unit unit) {
        this.f43601a.serialize(fVar, unit);
    }

    public /* bridge */ /* synthetic */ Object deserialize(e eVar) {
        a(eVar);
        return Unit.f39065a;
    }

    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.f43601a.getDescriptor();
    }
}
