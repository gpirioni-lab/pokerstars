package s3;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

public class v implements Executor {
    public void execute(@NonNull Runnable runnable) {
        runnable.run();
    }
}
