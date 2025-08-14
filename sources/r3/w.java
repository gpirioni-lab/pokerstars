package r3;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H'J\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0016¨\u0006\r"}, d2 = {"Lr3/w;", "", "Lr3/v;", "workTag", "", "b", "", "id", "", "a", "", "tags", "c", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public interface w {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static void a(@NotNull w wVar, @NotNull String str, @NotNull Set<String> set) {
            for (String vVar : set) {
                wVar.b(new v(vVar, str));
            }
        }
    }

    @NotNull
    List<String> a(@NotNull String str);

    void b(@NotNull v vVar);

    void c(@NotNull String str, @NotNull Set<String> set);
}
