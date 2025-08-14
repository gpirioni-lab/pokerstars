package ao;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import zn.a;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014R\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lao/e0;", "Lao/c;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "n", "", "tag", "Lkotlinx/serialization/json/JsonElement;", "e0", "Lkotlinx/serialization/json/JsonPrimitive;", "f", "Lkotlinx/serialization/json/JsonPrimitive;", "u0", "()Lkotlinx/serialization/json/JsonPrimitive;", "value", "Lzn/a;", "json", "<init>", "(Lzn/a;Lkotlinx/serialization/json/JsonPrimitive;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
final class e0 extends c {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final JsonPrimitive f41189f;

    public e0(@NotNull a aVar, @NotNull JsonPrimitive jsonPrimitive) {
        super(aVar, jsonPrimitive, (DefaultConstructorMarker) null);
        this.f41189f = jsonPrimitive;
        X("primitive");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JsonElement e0(@NotNull String str) {
        boolean z10;
        if (str == "primitive") {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return s0();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag".toString());
    }

    public int n(@NotNull f fVar) {
        return 0;
    }

    @NotNull
    /* renamed from: u0 */
    public JsonPrimitive s0() {
        return this.f41189f;
    }
}
