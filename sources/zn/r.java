package zn;

import ao.x;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.json.JsonNull;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\u000f\u001a\u00020\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lzn/r;", "Lwn/c;", "Lkotlinx/serialization/json/JsonNull;", "Lyn/f;", "encoder", "value", "", "b", "Lyn/e;", "decoder", "a", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class r implements c<JsonNull> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final r f47182a = new r();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f47183b = h.d("kotlinx.serialization.json.JsonNull", i.b.f43443a, new f[0], (Function1) null, 8, (Object) null);

    private r() {
    }

    @NotNull
    /* renamed from: a */
    public JsonNull deserialize(@NotNull e eVar) {
        k.g(eVar);
        if (!eVar.E()) {
            eVar.j();
            return JsonNull.INSTANCE;
        }
        throw new x("Expected 'null' literal");
    }

    /* renamed from: b */
    public void serialize(@NotNull yn.f fVar, @NotNull JsonNull jsonNull) {
        k.h(fVar);
        fVar.o();
    }

    @NotNull
    public f getDescriptor() {
        return f47183b;
    }
}
