package al;

import java.io.File;
import kotlin.io.FileWalkDirection;
import org.jetbrains.annotations.NotNull;

class j extends i {
    @NotNull
    public static final f f(@NotNull File file, @NotNull FileWalkDirection fileWalkDirection) {
        return new f(file, fileWalkDirection);
    }

    @NotNull
    public static final f g(@NotNull File file) {
        return f(file, FileWalkDirection.BOTTOM_UP);
    }
}
