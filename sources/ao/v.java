package ao;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ;\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R<\u0010\u0014\u001a*\u0012\u0004\u0012\u00020\u0003\u0012 \u0012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0004\u0012\u00020\u00010\u0011j\b\u0012\u0004\u0012\u00020\u0001`\u00120\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0017"}, d2 = {"Lao/v;", "", "T", "Lkotlinx/serialization/descriptors/f;", "descriptor", "Lao/v$a;", "key", "value", "", "c", "(Lkotlinx/serialization/descriptors/f;Lao/v$a;Ljava/lang/Object;)V", "Lkotlin/Function0;", "defaultValue", "b", "(Lkotlinx/serialization/descriptors/f;Lao/v$a;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "a", "(Lkotlinx/serialization/descriptors/f;Lao/v$a;)Ljava/lang/Object;", "", "Lkotlinx/serialization/json/internal/DescriptorData;", "Ljava/util/Map;", "map", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<f, Map<a<Object>, Object>> f41256a = u.a(1);

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lao/v$a;", "", "T", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
    public static final class a<T> {
    }

    public final <T> T a(@NotNull f fVar, @NotNull a<T> aVar) {
        Map map = this.f41256a.get(fVar);
        T t10 = map != null ? map.get(aVar) : null;
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    @NotNull
    public final <T> T b(@NotNull f fVar, @NotNull a<T> aVar, @NotNull Function0<? extends T> function0) {
        T a10 = a(fVar, aVar);
        if (a10 != null) {
            return a10;
        }
        T invoke = function0.invoke();
        c(fVar, aVar, invoke);
        return invoke;
    }

    public final <T> void c(@NotNull f fVar, @NotNull a<T> aVar, @NotNull T t10) {
        Map<f, Map<a<Object>, Object>> map = this.f41256a;
        Map<a<Object>, Object> map2 = map.get(fVar);
        if (map2 == null) {
            map2 = u.a(1);
            map.put(fVar, map2);
        }
        map2.put(aVar, t10);
    }
}
