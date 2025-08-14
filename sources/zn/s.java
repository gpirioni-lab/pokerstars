package zn;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0007H\u0001R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lzn/s;", "", "", "key", "Lkotlinx/serialization/json/JsonElement;", "element", "b", "Lkotlinx/serialization/json/JsonObject;", "a", "", "Ljava/util/Map;", "content", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, JsonElement> f47184a = new LinkedHashMap();

    @NotNull
    public final JsonObject a() {
        return new JsonObject(this.f47184a);
    }

    public final JsonElement b(@NotNull String str, @NotNull JsonElement jsonElement) {
        return this.f47184a.put(str, jsonElement);
    }
}
