package ao;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lao/f0;", "Lao/d;", "", "key", "Lkotlinx/serialization/json/JsonElement;", "element", "", "s0", "r0", "f", "Lkotlinx/serialization/json/JsonElement;", "content", "Lzn/a;", "json", "Lkotlin/Function1;", "nodeConsumer", "<init>", "(Lzn/a;Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
final class f0 extends d {

    /* renamed from: f  reason: collision with root package name */
    private JsonElement f41190f;

    public f0(@NotNull a aVar, @NotNull Function1<? super JsonElement, Unit> function1) {
        super(aVar, function1, (DefaultConstructorMarker) null);
        Z("primitive");
    }

    @NotNull
    public JsonElement r0() {
        JsonElement jsonElement = this.f41190f;
        if (jsonElement != null) {
            return jsonElement;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?".toString());
    }

    public void s0(@NotNull String str, @NotNull JsonElement jsonElement) {
        boolean z10;
        boolean z11 = true;
        if (str == "primitive") {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f41190f != null) {
                z11 = false;
            }
            if (z11) {
                this.f41190f = jsonElement;
                return;
            }
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?".toString());
        }
        throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag".toString());
    }
}
