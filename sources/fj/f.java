package fj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

public interface f {

    public interface a extends f {
        @Nullable
        a d();

        @NonNull
        List<a> e();
    }

    public interface b extends f {
    }

    @NonNull
    a a();

    boolean b();

    @NonNull
    Map<String, String> c();

    int end();

    boolean isClosed();

    @NonNull
    String name();

    int start();
}
