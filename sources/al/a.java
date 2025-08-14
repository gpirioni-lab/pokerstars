package al;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class a extends e {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(File file, File file2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i10 & 2) != 0 ? null : file2, (i10 & 4) != 0 ? null : str);
    }

    public a(@NotNull File file, File file2, String str) {
        super(file, file2, str);
    }
}
