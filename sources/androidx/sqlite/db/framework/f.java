package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;
import c3.l;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\tH\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000bH\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/sqlite/db/framework/f;", "Lc3/l;", "", "index", "", "H0", "", "value", "w0", "", "x", "", "o0", "", "y0", "close", "Landroid/database/sqlite/SQLiteProgram;", "a", "Landroid/database/sqlite/SQLiteProgram;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteProgram;)V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
public class f implements l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteProgram f6816a;

    public f(@NotNull SQLiteProgram sQLiteProgram) {
        this.f6816a = sQLiteProgram;
    }

    public void H0(int i10) {
        this.f6816a.bindNull(i10);
    }

    public void close() {
        this.f6816a.close();
    }

    public void o0(int i10, @NotNull String str) {
        this.f6816a.bindString(i10, str);
    }

    public void w0(int i10, long j10) {
        this.f6816a.bindLong(i10, j10);
    }

    public void x(int i10, double d10) {
        this.f6816a.bindDouble(i10, d10);
    }

    public void y0(int i10, @NotNull byte[] bArr) {
        this.f6816a.bindBlob(i10, bArr);
    }
}
