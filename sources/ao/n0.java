package ao;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import sk.r;
import zn.a;
import zn.c;
import zn.t;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lao/n0;", "Lao/j0;", "", "key", "Lkotlinx/serialization/json/JsonElement;", "element", "", "s0", "r0", "g", "Ljava/lang/String;", "tag", "", "h", "Z", "isKey", "Lzn/a;", "json", "Lkotlin/Function1;", "nodeConsumer", "<init>", "(Lzn/a;Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
final class n0 extends j0 {

    /* renamed from: g  reason: collision with root package name */
    private String f41216g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41217h = true;

    public n0(@NotNull a aVar, @NotNull Function1<? super JsonElement, Unit> function1) {
        super(aVar, function1);
    }

    @NotNull
    public JsonElement r0() {
        return new JsonObject(t0());
    }

    public void s0(@NotNull String str, @NotNull JsonElement jsonElement) {
        if (!this.f41217h) {
            Map<String, JsonElement> t02 = t0();
            String str2 = this.f41216g;
            if (str2 == null) {
                str2 = null;
            }
            t02.put(str2, jsonElement);
            this.f41217h = true;
        } else if (jsonElement instanceof JsonPrimitive) {
            this.f41216g = ((JsonPrimitive) jsonElement).b();
            this.f41217h = false;
        } else if (jsonElement instanceof JsonObject) {
            throw b0.d(t.f47185a.getDescriptor());
        } else if (jsonElement instanceof JsonArray) {
            throw b0.d(c.f47139a.getDescriptor());
        } else {
            throw new r();
        }
    }
}
