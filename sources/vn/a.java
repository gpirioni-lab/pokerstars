package vn;

import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

final class a implements Executor {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46683a = new a();

    private a() {
    }

    public void execute(@NotNull Runnable runnable) {
        runnable.run();
    }
}
