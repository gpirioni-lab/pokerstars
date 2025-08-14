package c2;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z1.a;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "", "name", "Ljava/io/File;", "a", "datastore-preferences_release"}, k = 2, mv = {1, 5, 1})
public final class b {
    @NotNull
    public static final File a(@NotNull Context context, @NotNull String str) {
        return a.a(context, Intrinsics.i(str, ".preferences_pb"));
    }
}
