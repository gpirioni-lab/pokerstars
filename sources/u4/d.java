package u4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public interface d extends Closeable {
    @Nullable
    String A0();

    @Nullable
    String N();

    @NonNull
    InputStream R() throws IOException;

    boolean isSuccessful();
}
