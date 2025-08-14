package b5;

import b5.s.a;
import f5.g;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000fJ\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0006\u001a\u00020\u0004H'J\b\u0010\u0007\u001a\u00020\u0004H'J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH&J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¨\u0006\u0010"}, d2 = {"Lb5/s;", "Lb5/s$a;", "D", "Lb5/m;", "", "c", "name", "id", "Lb5/b;", "b", "Lf5/g;", "writer", "Lb5/i;", "customScalarAdapters", "", "a", "apollo-api"}, k = 1, mv = {1, 5, 1})
public interface s<D extends a> extends m<D> {

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lb5/s$a;", "", "apollo-api"}, k = 1, mv = {1, 5, 1})
    public interface a {
    }

    void a(@NotNull g gVar, @NotNull i iVar) throws IOException;

    @NotNull
    b<D> b();

    @NotNull
    String c();

    @NotNull
    String id();

    @NotNull
    String name();
}
