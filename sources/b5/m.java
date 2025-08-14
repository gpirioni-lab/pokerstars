package b5;

import f5.g;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\bJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lb5/m;", "", "D", "Lf5/g;", "writer", "Lb5/i;", "customScalarAdapters", "", "a", "apollo-api"}, k = 1, mv = {1, 5, 1})
public interface m<D> {

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\t\u0010\nR%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lb5/m$a;", "", "", "", "a", "Ljava/util/Map;", "getValueMap", "()Ljava/util/Map;", "valueMap", "<init>", "(Ljava/util/Map;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, Object> f8114a;

        public a(@NotNull Map<String, ? extends Object> map) {
            this.f8114a = map;
        }
    }

    void a(@NotNull g gVar, @NotNull i iVar) throws IOException;
}
