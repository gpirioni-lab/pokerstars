package c4;

import android.net.Uri;
import androidx.core.net.b;
import java.io.File;
import k4.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lc4/a;", "Lc4/b;", "Landroid/net/Uri;", "Ljava/io/File;", "data", "", "c", "d", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class a implements b<Uri, File> {
    /* renamed from: c */
    public boolean a(@NotNull Uri uri) {
        if (!Intrinsics.a(uri.getScheme(), "file")) {
            return false;
        }
        String c10 = e.c(uri);
        return c10 != null && (Intrinsics.a(c10, "android_asset") ^ true);
    }

    @NotNull
    /* renamed from: d */
    public File b(@NotNull Uri uri) {
        return b.a(uri);
    }
}
