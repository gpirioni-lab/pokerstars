package a4;

import a4.g;
import android.webkit.MimeTypeMap;
import g4.g;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.d;
import okio.p;
import org.jetbrains.annotations.NotNull;
import x3.a;
import z3.b;
import z3.j;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"La4/h;", "La4/g;", "Ljava/io/File;", "data", "", "f", "Lx3/a;", "pool", "Lg4/g;", "size", "Lz3/j;", "options", "La4/f;", "d", "(Lx3/a;Ljava/io/File;Lg4/g;Lz3/j;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "a", "Z", "addLastModifiedToFileCacheKey", "<init>", "(Z)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class h implements g<File> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f296a;

    public h(boolean z10) {
        this.f296a = z10;
    }

    /* renamed from: d */
    public Object c(@NotNull a aVar, @NotNull File file, @NotNull g gVar, @NotNull j jVar, @NotNull d<? super f> dVar) {
        return new m(p.d(p.j(file)), MimeTypeMap.getSingleton().getMimeTypeFromExtension(k.i(file)), b.DISK);
    }

    /* renamed from: e */
    public boolean a(@NotNull File file) {
        return g.a.a(this, file);
    }

    @NotNull
    /* renamed from: f */
    public String b(@NotNull File file) {
        if (!this.f296a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
