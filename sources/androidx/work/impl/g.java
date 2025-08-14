package androidx.work.impl;

import c3.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import z2.b;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Landroidx/work/impl/g;", "Lz2/b;", "Lc3/j;", "db", "", "migrate", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class g extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g f7536a = new g();

    private g() {
        super(12, 13);
    }

    public void migrate(@NotNull j jVar) {
        jVar.q("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        jVar.q("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
