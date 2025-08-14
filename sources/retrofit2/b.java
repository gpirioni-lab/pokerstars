package retrofit2;

import java.io.IOException;
import okhttp3.Request;
import okio.d0;

public interface b<T> extends Cloneable {
    void cancel();

    b<T> clone();

    void enqueue(d<T> dVar);

    u<T> execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();

    d0 timeout();
}
