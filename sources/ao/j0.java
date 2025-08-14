package ao;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import wn.l;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016JA\u0010\u0011\u001a\u00020\u0006\"\b\b\u0000\u0010\t*\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0004H\u0016R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00148\u0004X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006 "}, d2 = {"Lao/j0;", "Lao/d;", "", "key", "Lkotlinx/serialization/json/JsonElement;", "element", "", "s0", "", "T", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "index", "Lwn/l;", "serializer", "value", "i", "(Lkotlinx/serialization/descriptors/f;ILwn/l;Ljava/lang/Object;)V", "r0", "", "f", "Ljava/util/Map;", "t0", "()Ljava/util/Map;", "content", "Lzn/a;", "json", "Lkotlin/Function1;", "nodeConsumer", "<init>", "(Lzn/a;Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
class j0 extends d {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, JsonElement> f41205f = new LinkedHashMap();

    public j0(@NotNull a aVar, @NotNull Function1<? super JsonElement, Unit> function1) {
        super(aVar, function1, (DefaultConstructorMarker) null);
    }

    public <T> void i(@NotNull f fVar, int i10, @NotNull l<? super T> lVar, T t10) {
        if (t10 != null || this.f41179d.f()) {
            super.i(fVar, i10, lVar, t10);
        }
    }

    @NotNull
    public JsonElement r0() {
        return new JsonObject(this.f41205f);
    }

    public void s0(@NotNull String str, @NotNull JsonElement jsonElement) {
        this.f41205f.put(str, jsonElement);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Map<String, JsonElement> t0() {
        return this.f41205f;
    }
}
