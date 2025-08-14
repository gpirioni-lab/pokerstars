package ao;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import zn.a;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0014J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u001c"}, d2 = {"Lao/k0;", "Lao/c;", "Lkotlinx/serialization/descriptors/f;", "desc", "", "index", "", "a0", "tag", "Lkotlinx/serialization/json/JsonElement;", "e0", "descriptor", "n", "Lkotlinx/serialization/json/JsonArray;", "f", "Lkotlinx/serialization/json/JsonArray;", "u0", "()Lkotlinx/serialization/json/JsonArray;", "value", "g", "I", "size", "h", "currentIndex", "Lzn/a;", "json", "<init>", "(Lzn/a;Lkotlinx/serialization/json/JsonArray;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
final class k0 extends c {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final JsonArray f41208f;

    /* renamed from: g  reason: collision with root package name */
    private final int f41209g = s0().size();

    /* renamed from: h  reason: collision with root package name */
    private int f41210h = -1;

    public k0(@NotNull a aVar, @NotNull JsonArray jsonArray) {
        super(aVar, jsonArray, (DefaultConstructorMarker) null);
        this.f41208f = jsonArray;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a0(@NotNull f fVar, int i10) {
        return String.valueOf(i10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JsonElement e0(@NotNull String str) {
        return s0().get(Integer.parseInt(str));
    }

    public int n(@NotNull f fVar) {
        int i10 = this.f41210h;
        if (i10 >= this.f41209g - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f41210h = i11;
        return i11;
    }

    @NotNull
    /* renamed from: u0 */
    public JsonArray s0() {
        return this.f41208f;
    }
}
