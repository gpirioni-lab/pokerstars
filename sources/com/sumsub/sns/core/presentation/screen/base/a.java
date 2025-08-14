package com.sumsub.sns.core.presentation.screen.base;

import androidx.lifecycle.n0;
import kotlin.Metadata;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0006\u001a\u00028\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u0006\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00028\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/presentation/screen/base/a;", "T", "", "thisRef", "Lkotlin/reflect/l;", "property", "a", "(Ljava/lang/Object;Lkotlin/reflect/l;)Ljava/lang/Object;", "value", "", "(Ljava/lang/Object;Lkotlin/reflect/l;Ljava/lang/Object;)V", "Landroidx/lifecycle/n0;", "Landroidx/lifecycle/n0;", "savedStateHandle", "", "b", "Ljava/lang/String;", "key", "c", "Ljava/lang/Object;", "default", "<init>", "(Landroidx/lifecycle/n0;Ljava/lang/String;Ljava/lang/Object;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final n0 f34585a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f34586b;

    /* renamed from: c  reason: collision with root package name */
    private final T f34587c;

    public a(@NotNull n0 n0Var, @NotNull String str, T t10) {
        this.f34585a = n0Var;
        this.f34586b = str;
        this.f34587c = t10;
    }

    public final T a(Object obj, @NotNull l<?> lVar) {
        T e10 = this.f34585a.e(this.f34586b);
        return e10 == null ? this.f34587c : e10;
    }

    public final void a(Object obj, @NotNull l<?> lVar, T t10) {
        this.f34585a.j(this.f34586b, t10);
    }
}
