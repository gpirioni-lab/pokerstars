package r3;

import android.annotation.SuppressLint;
import androidx.work.e;
import androidx.work.impl.model.a;
import androidx.work.y;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\u0006H'J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H'J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H'J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H'J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u001d\u001a\u00020\u0006H'J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\n\u001a\u00020\u0006H'J\b\u0010!\u001a\u00020 H'J\u0018\u0010#\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0016H'J\b\u0010$\u001a\u00020\u0010H'J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010%\u001a\u00020\u0010H'J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010'\u001a\u00020\u0010H'J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH'J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH'J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010+\u001a\u00020\u0016H'¨\u0006-"}, d2 = {"Lr3/t;", "", "Landroidx/work/impl/model/a;", "workSpec", "", "e", "", "id", "b", "h", "name", "", "Landroidx/work/impl/model/a$b;", "o", "Landroidx/work/y$a;", "state", "", "q", "c", "Landroidx/work/e;", "output", "r", "", "enqueueTime", "i", "v", "u", "a", "k", "tag", "j", "g", "", "t", "startTime", "n", "m", "schedulerLimit", "p", "maxLimit", "l", "f", "s", "startingAt", "d", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"UnknownNullness"})
public interface t {
    y.a a(@NotNull String str);

    void b(@NotNull String str);

    void c(@NotNull String str);

    @NotNull
    List<a> d(long j10);

    void e(@NotNull a aVar);

    @NotNull
    List<a> f();

    @NotNull
    List<String> g(@NotNull String str);

    a h(@NotNull String str);

    void i(@NotNull String str, long j10);

    @NotNull
    List<String> j(@NotNull String str);

    @NotNull
    List<e> k(@NotNull String str);

    @NotNull
    List<a> l(int i10);

    int m();

    int n(@NotNull String str, long j10);

    @NotNull
    List<a.b> o(@NotNull String str);

    @NotNull
    List<a> p(int i10);

    int q(@NotNull y.a aVar, @NotNull String str);

    void r(@NotNull String str, @NotNull e eVar);

    @NotNull
    List<a> s();

    boolean t();

    int u(@NotNull String str);

    int v(@NotNull String str);
}
