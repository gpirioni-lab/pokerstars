package c4;

import android.net.Uri;
import c4.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lc4/e;", "Lc4/b;", "", "Landroid/net/Uri;", "data", "d", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class e implements b<String, Uri> {
    /* renamed from: c */
    public boolean a(@NotNull String str) {
        return b.a.a(this, str);
    }

    @NotNull
    /* renamed from: d */
    public Uri b(@NotNull String str) {
        return Uri.parse(str);
    }
}
