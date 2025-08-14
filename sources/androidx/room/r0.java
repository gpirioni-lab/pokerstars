package androidx.room;

import c3.k;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B3\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/room/r0;", "Lc3/k$c;", "Lc3/k$b;", "configuration", "Lc3/k;", "create", "", "a", "Ljava/lang/String;", "mCopyFromAssetPath", "Ljava/io/File;", "b", "Ljava/io/File;", "mCopyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "c", "Ljava/util/concurrent/Callable;", "mCopyFromInputStream", "d", "Lc3/k$c;", "mDelegate", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Lc3/k$c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class r0 implements k.c {

    /* renamed from: a  reason: collision with root package name */
    private final String f6736a;

    /* renamed from: b  reason: collision with root package name */
    private final File f6737b;

    /* renamed from: c  reason: collision with root package name */
    private final Callable<InputStream> f6738c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final k.c f6739d;

    public r0(String str, File file, Callable<InputStream> callable, @NotNull k.c cVar) {
        this.f6736a = str;
        this.f6737b = file;
        this.f6738c = callable;
        this.f6739d = cVar;
    }

    @NotNull
    public k create(@NotNull k.b bVar) {
        return new q0(bVar.f8505a, this.f6736a, this.f6737b, this.f6738c, bVar.f8507c.f8503a, this.f6739d.create(bVar));
    }
}
