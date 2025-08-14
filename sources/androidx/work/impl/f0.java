package androidx.work.impl;

import android.content.Context;
import c3.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s3.q;
import z2.b;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/work/impl/f0;", "Lz2/b;", "Lc3/j;", "db", "", "migrate", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class f0 extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f7507a;

    public f0(@NotNull Context context) {
        super(9, 10);
        this.f7507a = context;
    }

    public void migrate(@NotNull j jVar) {
        jVar.q("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        q.c(this.f7507a, jVar);
        s3.j.c(this.f7507a, jVar);
    }
}
