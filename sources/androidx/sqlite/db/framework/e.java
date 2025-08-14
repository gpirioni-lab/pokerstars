package androidx.sqlite.db.framework;

import c3.k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Landroidx/sqlite/db/framework/e;", "Lc3/k$c;", "Lc3/k$b;", "configuration", "Lc3/k;", "create", "<init>", "()V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
public final class e implements k.c {
    @NotNull
    public k create(@NotNull k.b bVar) {
        return new FrameworkSQLiteOpenHelper(bVar.f8505a, bVar.f8506b, bVar.f8507c, bVar.f8508d, bVar.f8509e);
    }
}
