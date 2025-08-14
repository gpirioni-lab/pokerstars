package com.sumsub.sns.core.common;

import android.content.Context;
import bg.b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0006\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/common/f0;", "", "Lbg/b;", "a", "Lsk/m;", "()Lbg/b;", "beer", "", "b", "Z", "()Z", "isRooted", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class f0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f33460a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f33461b = a().n();

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbg/b;", "a", "()Lbg/b;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f33462a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(0);
            this.f33462a = context;
        }

        @NotNull
        /* renamed from: a */
        public final b invoke() {
            return new b(this.f33462a);
        }
    }

    public f0(@NotNull Context context) {
        this.f33460a = o.a(new a(context));
    }

    private final b a() {
        return (b) this.f33460a.getValue();
    }

    public final boolean b() {
        return this.f33461b;
    }
}
