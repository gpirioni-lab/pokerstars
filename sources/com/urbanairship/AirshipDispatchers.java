package com.urbanairship;

import kotlin.Metadata;
import ln.j0;
import ln.q1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/AirshipDispatchers;", "", "Lln/j0;", "newSerialDispatcher", "a", "Lln/j0;", "getIO", "()Lln/j0;", "IO", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AirshipDispatchers {
    @NotNull
    public static final AirshipDispatchers INSTANCE = new AirshipDispatchers();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final j0 f36211a = q1.b(AirshipExecutors.threadPoolExecutor());

    private AirshipDispatchers() {
    }

    @NotNull
    public final j0 getIO() {
        return f36211a;
    }

    @NotNull
    public final j0 newSerialDispatcher() {
        return q1.a(AirshipExecutors.newSerialExecutor());
    }
}
