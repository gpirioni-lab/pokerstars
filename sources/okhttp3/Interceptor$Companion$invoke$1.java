package okhttp3;

import kotlin.jvm.functions.Function1;
import okhttp3.Interceptor;
import org.jetbrains.annotations.NotNull;

public final class Interceptor$Companion$invoke$1 implements Interceptor {
    final /* synthetic */ Function1<Interceptor.Chain, Response> $block;

    public Interceptor$Companion$invoke$1(Function1<? super Interceptor.Chain, Response> function1) {
        this.$block = function1;
    }

    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        return this.$block.invoke(chain);
    }
}
