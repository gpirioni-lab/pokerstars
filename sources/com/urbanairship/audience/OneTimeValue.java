package com.urbanairship.audience;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/urbanairship/audience/OneTimeValue;", "T", "", "getValue", "()Ljava/lang/Object;", "Lkotlin/Function0;", "a", "Lkotlin/jvm/functions/Function0;", "fetcher", "b", "Ljava/lang/Object;", "lock", "c", "cached", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class OneTimeValue<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Function0<? extends T> f36712a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Object f36713b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private T f36714c;

    public OneTimeValue(@NotNull Function0<? extends T> function0) {
        this.f36712a = function0;
    }

    public final T getValue() {
        T t10;
        synchronized (this.f36713b) {
            t10 = this.f36714c;
            if (t10 == null) {
                t10 = this.f36712a.invoke();
            }
            this.f36714c = t10;
        }
        return t10;
    }
}
