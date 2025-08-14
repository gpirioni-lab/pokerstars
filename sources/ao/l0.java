package ao;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\t0\u000ej\b\u0012\u0004\u0012\u00020\t`\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lao/l0;", "Lao/d;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "index", "", "b0", "key", "Lkotlinx/serialization/json/JsonElement;", "element", "", "s0", "r0", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "array", "Lzn/a;", "json", "Lkotlin/Function1;", "nodeConsumer", "<init>", "(Lzn/a;Lkotlin/jvm/functions/Function1;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
final class l0 extends d {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<JsonElement> f41211f = new ArrayList<>();

    public l0(@NotNull a aVar, @NotNull Function1<? super JsonElement, Unit> function1) {
        super(aVar, function1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String b0(@NotNull f fVar, int i10) {
        return String.valueOf(i10);
    }

    @NotNull
    public JsonElement r0() {
        return new JsonArray(this.f41211f);
    }

    public void s0(@NotNull String str, @NotNull JsonElement jsonElement) {
        this.f41211f.add(Integer.parseInt(str), jsonElement);
    }
}
