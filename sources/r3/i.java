package r3;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH'J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH'J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H'¨\u0006\u0013"}, d2 = {"Lr3/i;", "", "Lr3/h;", "systemIdInfo", "", "b", "", "workSpecId", "", "generation", "c", "Lr3/l;", "id", "a", "e", "f", "g", "", "d", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public interface i {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static h a(@NotNull i iVar, @NotNull l lVar) {
            return iVar.c(lVar.b(), lVar.a());
        }

        public static void b(@NotNull i iVar, @NotNull l lVar) {
            iVar.e(lVar.b(), lVar.a());
        }
    }

    h a(@NotNull l lVar);

    void b(@NotNull h hVar);

    h c(@NotNull String str, int i10);

    @NotNull
    List<String> d();

    void e(@NotNull String str, int i10);

    void f(@NotNull String str);

    void g(@NotNull l lVar);
}
