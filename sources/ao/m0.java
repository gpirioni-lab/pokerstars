package ao;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import zn.a;
import zn.i;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006!"}, d2 = {"Lao/m0;", "Lao/i0;", "Lkotlinx/serialization/descriptors/f;", "desc", "", "index", "", "a0", "descriptor", "n", "tag", "Lkotlinx/serialization/json/JsonElement;", "e0", "", "c", "Lkotlinx/serialization/json/JsonObject;", "k", "Lkotlinx/serialization/json/JsonObject;", "w0", "()Lkotlinx/serialization/json/JsonObject;", "value", "", "l", "Ljava/util/List;", "keys", "m", "I", "size", "position", "Lzn/a;", "json", "<init>", "(Lzn/a;Lkotlinx/serialization/json/JsonObject;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
final class m0 extends i0 {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final JsonObject f41212k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final List<String> f41213l;

    /* renamed from: m  reason: collision with root package name */
    private final int f41214m;

    /* renamed from: n  reason: collision with root package name */
    private int f41215n = -1;

    public m0(@NotNull a aVar, @NotNull JsonObject jsonObject) {
        super(aVar, jsonObject, (String) null, (f) null, 12, (DefaultConstructorMarker) null);
        this.f41212k = jsonObject;
        List<String> T0 = z.T0(s0().keySet());
        this.f41213l = T0;
        this.f41214m = T0.size() * 2;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a0(@NotNull f fVar, int i10) {
        return this.f41213l.get(i10 / 2);
    }

    public void c(@NotNull f fVar) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JsonElement e0(@NotNull String str) {
        return this.f41215n % 2 == 0 ? i.c(str) : (JsonElement) n0.j(s0(), str);
    }

    public int n(@NotNull f fVar) {
        int i10 = this.f41215n;
        if (i10 >= this.f41214m - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f41215n = i11;
        return i11;
    }

    @NotNull
    /* renamed from: w0 */
    public JsonObject s0() {
        return this.f41212k;
    }
}
