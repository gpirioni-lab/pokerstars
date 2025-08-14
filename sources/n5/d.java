package n5;

import kotlin.Metadata;
import okio.h;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H&J\b\u0010\n\u001a\u00020\u0007H&\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Ln5/d;", "", "", "c", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lokio/h;", "data", "", "send", "string", "close", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public interface d {
    Object c(@NotNull kotlin.coroutines.d<? super String> dVar);

    void close();

    void send(@NotNull String str);

    void send(@NotNull h hVar);
}
